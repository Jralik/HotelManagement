package gui;

import com.toedter.calendar.JDateChooser;

import overlayUI.ChinhSuaDatPhong;
import overlayUI.DangKyDichVu;
import overlayUI.DatPhong;
import overlayUI.HoaDonHoanTien;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Calendar;
import java.util.Date;

public class QuanLyDatPhong extends JPanel {

    private JDateChooser dateChooser1;
	private JDateChooser dateChooser2;
	private JPanel selectedRoomPanel = null;
	private JButton btnLoc;
	
	public QuanLyDatPhong() {
        setLayout(new BorderLayout());

        // Panel chọn ngày và bộ lọc
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Date pickers
        	//Tạo date
        Calendar cal = Calendar.getInstance();
        Date today = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 1);
        Date tomorrow = cal.getTime();
        
        gbc.gridx = 0;
        topPanel.add(new JLabel("Ngày đến:"), gbc);
        gbc.gridx = 1;
        topPanel.add(dateChooser1 = new JDateChooser(today), gbc);
        dateChooser1.setPreferredSize(new Dimension(150, 25));

        gbc.gridx = 2;
        topPanel.add(new JLabel("Ngày Đi:"), gbc);
        gbc.gridx = 3;
        topPanel.add(dateChooser2 = new JDateChooser(tomorrow), gbc);
        dateChooser2.setPreferredSize(new Dimension(150, 25));

        gbc.gridx = 4;
        topPanel.add(new JButton("🔍"), gbc); // nút lọc

        gbc.gridx = 5;
        topPanel.add(new JButton("⟳"), gbc); // nút refresh
        // Loại phòng
        gbc.gridx = 0;
        gbc.gridy = 1;
        topPanel.add(new JLabel("Loại phòng:"), gbc);
        gbc.gridx = 1;
        topPanel.add(new JComboBox<>(new String[]{"Tất cả","Phòng tiêu chuẩn",  "Phòng cao cấp", "Phòng hạng sang", "Phòng thượng hạng"}), gbc);

        // Số người
        gbc.gridx = 2;
        topPanel.add(new JLabel("Số người:"), gbc);
        gbc.gridx = 3;
        topPanel.add(new JComboBox<>(new String[]{"Tất cả","1", "2", "3", "4", "5"}), gbc);
        
        gbc.gridx = 4;
        ImageIcon iconLoc = new ImageIcon("img//filter den.png");
        Image scaledImage = iconLoc.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
        btnLoc = new JButton(new ImageIcon(scaledImage));
        btnLoc.setPreferredSize(new Dimension(40, 25));
        btnLoc.setToolTipText("Lọc");
        topPanel.add(btnLoc, gbc);


        add(topPanel, BorderLayout.NORTH);

        // Panel trung tâm
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);

        JLabel danhSachLabel = new JLabel("Danh sách phòng");
        danhSachLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        danhSachLabel.setFont(new Font("Arial", Font.BOLD, 16));
        centerPanel.add(danhSachLabel);

        // Legend
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.LEFT));
        legend.add(createLegend(Color.GREEN, "Đang trống"));
        legend.add(createLegend(Color.GRAY, "Đã đặt"));
        legend.add(createLegend(Color.RED, "Đang ở"));
        legend.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        legend.setBackground(Color.WHITE);
        centerPanel.add(legend);
        
        //Tạo các box phòng
        JPanel grid = new JPanel(new GridLayout(6, 11, 2, 2));
        grid.setBackground(Color.WHITE);

        int[][] tangVaSoHang = {
            {1, 2}, // Tầng 1 có 2 hàng
            {2, 2}, // Tầng 2 có 2 hàng
            {3, 1}, // Tầng 3 có 1 hàng
            {4, 1}  // Tầng 4 có 1 hàng
        };

        int soPhongDem = 1;

        for (int[] tangConfig : tangVaSoHang) {
            int tang = tangConfig[0];
            int soHang = tangConfig[1];

            for (int h = 0; h < soHang; h++) {
                if (h == 0) {
                    // Chỉ hàng đầu tiên của tầng có label tầng
                    JPanel tangLabelPanel = new JPanel();
                    tangLabelPanel.setBackground(Color.WHITE);
                    tangLabelPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                    tangLabelPanel.setPreferredSize(new Dimension(80, 50));
                    JLabel tangLabel = new JLabel("Tầng " + tang);
                    tangLabel.setFont(new Font("Arial", Font.BOLD, 15));
                    tangLabelPanel.add(tangLabel);
                    grid.add(tangLabelPanel);
                } else {
                    // Các hàng còn lại của tầng có panel rỗng ở cột đầu
                    JPanel empty = new JPanel();
                    empty.setBackground(Color.WHITE);
                    empty.setPreferredSize(new Dimension(80, 50));
                    grid.add(empty);
                }

                // Thêm 10 phòng
                for (int p = 1; p <= 10; p++) {
                    JPanel room = new JPanel();
                    room.setBackground(Color.GREEN);
                    room.setPreferredSize(new Dimension(80, 50));
                    room.setBorder(BorderFactory.createLineBorder(Color.WHITE));

                    Color defaultColor = room.getBackground();
                    Color hoverColor = new Color(173, 216, 230); // Light blue

                    String thongTin = "<html>Phòng số: " + String.format("%02d", soPhongDem) +
                                      "<br>Loại: Tiêu chuẩn<br>Số người: 02</html>";

                    JLabel label = new JLabel(thongTin);
                    label.setForeground(Color.BLACK);
                    label.setFont(new Font("Serif", Font.PLAIN, 13));
                    room.add(label);

                    room.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseEntered(MouseEvent e) {
                            if (room != selectedRoomPanel) {
                                room.setBackground(hoverColor);
                            }
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                            if (room != selectedRoomPanel) {
                                room.setBackground(defaultColor);
                            }
                        }

                        @Override
                        public void mouseClicked(MouseEvent e) {
                            // Bỏ hiệu ứng click cũ
                            if (selectedRoomPanel != null && selectedRoomPanel != room) {
                                selectedRoomPanel.setBackground(defaultColor);
                                selectedRoomPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE));
                            }

                            // Cập nhật hiệu ứng click mới
                            selectedRoomPanel = room;
                            room.setBackground(hoverColor);
                            room.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                        }
                    });

                    soPhongDem++;
                    grid.add(room);
                }

            }
        }

        centerPanel.add(grid);
        add(centerPanel, BorderLayout.CENTER);

        // Nút chức năng
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton btnDatPhong = new JButton("Đặt phòng");
        JButton btnHuyPhong = new JButton("Hủy Đặt Phòng");
        JButton btnChinhSua = new JButton("Chỉnh sửa đặt phòng");
        JButton btnDangKyDichVu = new JButton("Đăng ký dịch vụ");

        JButton[] buttons = {btnDatPhong, btnHuyPhong, btnChinhSua, btnDangKyDichVu};
        for (JButton btn : buttons) {
            Dimension size = btn.getPreferredSize();
            btn.setPreferredSize(new Dimension(size.width + 20, 40));
            btn.setBackground(new Color(40, 60, 80));
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.SOUTH);

        
        // Thêm sự kiện nút
        btnDatPhong.addActionListener(e -> {
            // Giao diện Đặt phòng (nếu có)
            DatPhong datPhongUI = new DatPhong();
            datPhongUI.setVisible(true);
            datPhongUI.setLocationRelativeTo(null);
        });

        btnHuyPhong.addActionListener(e -> {
            // Giao diện Hoàn tiền
        	String maHoaDon = "HDHT001";
            String ngayLap = "12/04/2023";
            String nhanVien = "Nguyễn Văn A";
            String khachHang = "Trần Thị B";
            String tienDatCoc = "5.000.000 VND";
            String tienHoanTra = "3.500.000 VND";
            
            Object[][] dichVuData = {
                    {"1", "Phòng tiêu chuẩn", "1.500.000", "3", "4.500.000"},
                    {"2", "Phòng hạng sang", "3.000.000", "3", "9.000.000"},
                    {"3", "Ăn sáng", "900.000", "6", "600.000"}
                };
            
            HoaDonHoanTien hoanTienUI = new HoaDonHoanTien(maHoaDon, ngayLap, nhanVien, khachHang, tienDatCoc, tienHoanTra, dichVuData);
            hoanTienUI.setVisible(true);
            hoanTienUI.setLocationRelativeTo(null);
        });

        btnChinhSua.addActionListener(e -> {
            // Giao diện Chỉnh sửa đặt phòng
            ChinhSuaDatPhong chinhSuaUI = new ChinhSuaDatPhong();
            chinhSuaUI.setVisible(true);
            chinhSuaUI.setLocationRelativeTo(null);
        });

        btnDangKyDichVu.addActionListener(e -> {
            // Giao diện Đăng ký dịch vụ
            DangKyDichVu dangKyDichVuUI = new DangKyDichVu();
            dangKyDichVuUI.setVisible(true);
            dangKyDichVuUI.setLocationRelativeTo(null);
        });
        
        
        //listener DateChooser
        dateChooser1.setMinSelectableDate(today);
        dateChooser2.setMinSelectableDate(tomorrow);

        dateChooser1.addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                Date selectedDate = dateChooser1.getDate();
                if (selectedDate != null) {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(selectedDate);
                    cal.add(Calendar.DAY_OF_MONTH, 1); // ngày mai sau selectedDate
                    dateChooser2.setMinSelectableDate(cal.getTime());
                }
            }
        });
    }

    private JPanel createLegend(Color color, String label) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panel.setBackground(Color.WHITE);
        JPanel colorBox = new JPanel();
        colorBox.setBackground(color);
        colorBox.setPreferredSize(new Dimension(150, 50));
        panel.add(colorBox);
        panel.add(new JLabel(label));
        return panel;
    }
} 