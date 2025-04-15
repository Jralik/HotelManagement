package overlayUI;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class GiaHanPhong extends JFrame {

    private JTable thongTinPhongTable;
    private JLabel lichDatGanLabel, tienCocCuLabel, tienMoiLabel, cocMoiLabel;
    private JDateChooser ngayBatDauChooser, ngayKetThucChooser;
    private DefaultTableModel tableModel;
    private JButton capNhatBtn, huyBtn;

    // Giả sử thông tin phòng hiện tại
    private String tenPhong = "P101";
    private String loaiPhong = "Deluxe";
    private int soNguoi = 2;
    private Date ngayDenHienTai;
    private Date ngayDiHienTai;
    private double tienPhong = 1500000;
    private double tienCoc = 500000;

    public GiaHanPhong() {
        setTitle("Gia hạn phòng");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(new Color(240, 240, 240)); // Màu nền chính
        setLayout(null);
        setVisible(true);

        // Khởi tạo ngày hiện tại
        Calendar cal = Calendar.getInstance();
        ngayDenHienTai = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 7); // Giả sử đặt phòng 7 ngày
        ngayDiHienTai = cal.getTime();

        // Tiêu đề
        JLabel titleLabel = new JLabel("GIA HẠN PHÒNG", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 0, 0));
        titleLabel.setBounds(0, 20, 950, 40);
        add(titleLabel);

        // Panel chính
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(50, 80, 850, 500);
        mainPanel.setBackground(Color.LIGHT_GRAY);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        add(mainPanel);

        // Panel thông tin phòng
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBounds(30, 20, 790, 120);
        infoPanel.setBackground(Color.LIGHT_GRAY); // nền xám nhạt

        // Border có tiêu đề màu xanh và chữ to
        infoPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)), 
            "Thông tin phòng hiện tại", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),  // Font lớn
            new Color(0, 102, 204)             // Màu xanh dương
        ));
        mainPanel.add(infoPanel);

        // Bảng thông tin phòng
        String[] columnNames = {"Tên phòng", "Loại phòng", "Số người", "Ngày đến", "Ngày đi", "Tiền phòng"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho phép chỉnh sửa bảng
            }
        };

        thongTinPhongTable = new JTable(tableModel);
        thongTinPhongTable.setRowHeight(25);
        thongTinPhongTable.setFont(new Font("Arial", Font.PLAIN, 12));
        thongTinPhongTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        thongTinPhongTable.getTableHeader().setBackground(new Color(245, 245, 245)); // nền header nhạt
        thongTinPhongTable.getTableHeader().setForeground(Color.BLACK);              // chữ đen
        thongTinPhongTable.setGridColor(new Color(220, 220, 220));                   // đường kẻ nhạt
        thongTinPhongTable.setShowGrid(true);
        thongTinPhongTable.setBackground(Color.WHITE); // nền trắng

        // ScrollPane chứa bảng
        JScrollPane scrollPane = new JScrollPane(thongTinPhongTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // không viền scrollpane
        infoPanel.add(scrollPane, BorderLayout.CENTER);

        // Thêm dữ liệu mẫu vào bảng
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Object[] rowData = {
                tenPhong,
                loaiPhong,
                soNguoi,
                sdf.format(ngayDenHienTai),
                sdf.format(ngayDiHienTai),
                String.format("%,.0f VND", tienPhong)
        };
        tableModel.addRow(rowData);

        // Panel thông tin cũ
        JPanel oldInfoPanel = new JPanel();
        oldInfoPanel.setLayout(null);
        oldInfoPanel.setBounds(30, 150, 790, 60);
        oldInfoPanel.setBackground(new Color(245, 245, 245));
        oldInfoPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)), 
            "Thông tin hiện tại", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),
            new Color(0, 102, 204)
        ));
        mainPanel.add(oldInfoPanel);

        lichDatGanLabel = new JLabel("Lịch đặt phòng gần đây: " + sdf.format(ngayDenHienTai) + " - " + sdf.format(ngayDiHienTai));
        lichDatGanLabel.setBounds(20, 20, 500, 25);
        lichDatGanLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        oldInfoPanel.add(lichDatGanLabel);

        tienCocCuLabel = new JLabel("Tiền đặt cọc: " + String.format("%,.0f VND", tienCoc));
        tienCocCuLabel.setBounds(550, 20, 220, 25);
        tienCocCuLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        oldInfoPanel.add(tienCocCuLabel);

        // Panel chọn ngày mới
        JPanel datePanel = new JPanel();
        datePanel.setLayout(null);
        datePanel.setBounds(30, 220, 790, 80);
        datePanel.setBackground(new Color(245, 245, 245));
        datePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)), 
            "Chọn ngày gia hạn mới", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),
            new Color(0, 102, 204)
        ));
        mainPanel.add(datePanel);

        JLabel ngayBatDauLabel = new JLabel("Ngày bắt đầu:");
        ngayBatDauLabel.setBounds(20, 25, 100, 25);
        ngayBatDauLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        datePanel.add(ngayBatDauLabel);

        ngayBatDauChooser = new JDateChooser();
        ngayBatDauChooser.setDate(ngayDiHienTai); // Mặc định ngày bắt đầu là ngày kết thúc hiện tại
        ngayBatDauChooser.setBounds(120, 25, 150, 25);
        ngayBatDauChooser.setFont(new Font("Arial", Font.PLAIN, 14));
        datePanel.add(ngayBatDauChooser);

        JLabel ngayKetThucLabel = new JLabel("Ngày kết thúc:");
        ngayKetThucLabel.setBounds(300, 25, 100, 25);
        ngayKetThucLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        datePanel.add(ngayKetThucLabel);

        ngayKetThucChooser = new JDateChooser();
        ngayKetThucChooser.setBounds(400, 25, 150, 25);
        ngayKetThucChooser.setMinSelectableDate(ngayBatDauChooser.getDate());
        ngayKetThucChooser.setFont(new Font("Arial", Font.PLAIN, 14));
        datePanel.add(ngayKetThucChooser);

        // Khi ngày bắt đầu thay đổi, cập nhật ngày tối thiểu cho ngày kết thúc
        ngayBatDauChooser.addPropertyChangeListener("date", evt -> {
            Date newStartDate = ngayBatDauChooser.getDate();
            ngayKetThucChooser.setMinSelectableDate(newStartDate);
            if (ngayKetThucChooser.getDate() != null && ngayKetThucChooser.getDate().before(newStartDate)) {
                ngayKetThucChooser.setDate(newStartDate);
            }
            calculateNewPayment();
        });

        ngayKetThucChooser.getDateEditor().addPropertyChangeListener(e -> {
            if ("date".equals(e.getPropertyName())) {
                calculateNewPayment();
            }
        });

        // Panel thông tin mới
        JPanel newInfoPanel = new JPanel();
        newInfoPanel.setLayout(null);
        newInfoPanel.setBounds(30, 310, 790, 80);
        newInfoPanel.setBackground(new Color(245, 245, 245));
        newInfoPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)), 
            "Thông tin gia hạn mới", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),
            new Color(0, 102, 204)
        ));
        mainPanel.add(newInfoPanel);

        tienMoiLabel = new JLabel("Tiền đặt phòng mới: ...");
        tienMoiLabel.setBounds(20, 25, 350, 25);
        tienMoiLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        newInfoPanel.add(tienMoiLabel);

        cocMoiLabel = new JLabel("Tiền đặt cọc mới: ...");
        cocMoiLabel.setBounds(20, 50, 350, 25);
        cocMoiLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        newInfoPanel.add(cocMoiLabel);

        // Panel nút bấm
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBounds(30, 400, 790, 60);
        mainPanel.add(buttonPanel);

     // Nút hủy
        huyBtn = new JButton("HỦY");
        huyBtn.setPreferredSize(new Dimension(150, 40));
        huyBtn.setFont(new Font("Arial", Font.BOLD, 14));
        huyBtn.setBackground(new Color(220, 53, 69));  // Màu đỏ hiện đại
        huyBtn.setForeground(Color.BLACK);             // Màu chữ trắng

        // Hiệu ứng hover
        huyBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                huyBtn.setBackground(new Color(200, 35, 51)); // Màu đỏ đậm hơn khi hover
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                huyBtn.setBackground(new Color(220, 53, 69)); // Trở lại màu ban đầu
            }
        });

        buttonPanel.add(huyBtn);

        // Nút cập nhật
        capNhatBtn = new JButton("CẬP NHẬT");
        capNhatBtn.setPreferredSize(new Dimension(150, 40));
        capNhatBtn.setFont(new Font("Arial", Font.BOLD, 14));
        capNhatBtn.setBackground(new Color(70, 160, 70));
        capNhatBtn.setForeground(new Color(0, 0, 0));
        capNhatBtn.setFocusPainted(false);
        capNhatBtn.setEnabled(false);
        capNhatBtn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        buttonPanel.add(capNhatBtn);
        
     // Hiệu ứng hover
        capNhatBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
            	capNhatBtn.setBackground(new Color(70, 140, 70)); // Màu đỏ đậm hơn khi hover
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
            	capNhatBtn.setBackground(new Color(70, 160, 70)); // Trở lại màu ban đầu
            }
        });

        // Sự kiện cho nút cập nhật
        capNhatBtn.addActionListener(e -> {
            if (validateDates()) {
                SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
                String start = sdf2.format(ngayBatDauChooser.getDate());
                String end = sdf2.format(ngayKetThucChooser.getDate());

                int option = JOptionPane.showConfirmDialog(this,
                        "<html><b>Xác nhận gia hạn phòng</b><br><br>" +
                        "Từ ngày: " + start + "<br>" +
                        "Đến ngày: " + end + "<br><br>" +
                        "Tổng tiền phòng mới: " + tienMoiLabel.getText() + "<br>" +
                        "Tiền cọc mới: " + cocMoiLabel.getText() + "</html>",
                        "Xác nhận gia hạn", 
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);

                if (option == JOptionPane.YES_OPTION) {
                    // Cập nhật thông tin phòng
                    ngayDiHienTai = ngayKetThucChooser.getDate();
                    tienPhong = calculateRoomPrice(ngayBatDauChooser.getDate(), ngayKetThucChooser.getDate());
                    tienCoc = tienPhong * 0.3; // Cọc 30% giá phòng

                    // Cập nhật bảng
                    tableModel.setValueAt(sdf.format(ngayDenHienTai), 0, 3);
                    tableModel.setValueAt(sdf.format(ngayDiHienTai), 0, 4);
                    tableModel.setValueAt(String.format("%,.0f VND", tienPhong), 0, 5);

                    // Cập nhật label
                    lichDatGanLabel.setText("Lịch đặt phòng gần đây: " + sdf.format(ngayDenHienTai) + " - " + sdf.format(ngayDiHienTai));
                    tienCocCuLabel.setText("Tiền đặt cọc: " + String.format("%,.0f VND", tienCoc));

                    // Reset thông tin mới
                    tienMoiLabel.setText("Tiền đặt phòng mới: ...");
                    cocMoiLabel.setText("Tiền đặt cọc mới: ...");
                    capNhatBtn.setEnabled(false);

                    JOptionPane.showMessageDialog(this, 
                            "Gia hạn phòng thành công!", 
                            "Thành công", 
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // Sự kiện cho nút hủy
        huyBtn.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(this,
                    "Bạn có chắc muốn hủy thao tác gia hạn?",
                    "Xác nhận hủy",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (option == JOptionPane.YES_OPTION) {
                dispose();
                // Hoặc có thể chuyển về màn hình chính
                // new MainScreen().setVisible(true);
            }
        });
    }

    private void calculateNewPayment() {
        if (ngayBatDauChooser.getDate() != null && ngayKetThucChooser.getDate() != null) {
            if (validateDates()) {
                Date startDate = ngayBatDauChooser.getDate();
                Date endDate = ngayKetThucChooser.getDate();

                double newRoomPrice = calculateRoomPrice(startDate, endDate);
                double newDeposit = newRoomPrice * 0.5; // Cọc 50% giá phòng

                tienMoiLabel.setText("Tiền đặt phòng mới: " + String.format("%,.0f VND", newRoomPrice));
                cocMoiLabel.setText("Tiền đặt cọc mới: " + String.format("%,.0f VND", newDeposit));

                capNhatBtn.setEnabled(true);
            }
        } else {
            tienMoiLabel.setText("Tiền đặt phòng mới: ...");
            cocMoiLabel.setText("Tiền đặt cọc mới: ...");
            capNhatBtn.setEnabled(false);
        }
    }

    private double calculateRoomPrice(Date startDate, Date endDate) {
        long diffInMillies = Math.abs(endDate.getTime() - startDate.getTime());
        long diff = diffInMillies / (24 * 60 * 60 * 1000); // Số ngày

        // Giả sử giá phòng 1.5 triệu/ngày
        double pricePerDay = 1500000;
        
        // Nếu thuê dài hạn (trên 7 ngày) có giảm giá 10%
        if (diff > 7) {
            return pricePerDay * diff * 0.9;
        }
        return pricePerDay * diff;
    }

    private boolean validateDates() {
        if (ngayBatDauChooser.getDate() == null || ngayKetThucChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, 
                    "Vui lòng chọn đầy đủ ngày bắt đầu và ngày kết thúc", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (ngayBatDauChooser.getDate().before(ngayDiHienTai)) {
            JOptionPane.showMessageDialog(this, 
                    "Ngày bắt đầu gia hạn phải sau ngày kết thúc hiện tại (" + 
                    new SimpleDateFormat("dd/MM/yyyy").format(ngayDiHienTai) + ")", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            ngayBatDauChooser.setDate(ngayDiHienTai);
            return false;
        }

        if (ngayKetThucChooser.getDate().before(ngayBatDauChooser.getDate())) {
            JOptionPane.showMessageDialog(this, 
                    "Ngày kết thúc phải sau ngày bắt đầu", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new GiaHanPhong();
        });
    }
}