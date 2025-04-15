package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class HoaDonHoanTien extends JFrame {

    private JTable dichVuTable;
    private JButton inButton, dongButton;
    private JLabel imageLabel;

    public HoaDonHoanTien(String maHoaDon, String ngayLap, String nhanVien, 
                               String khachHang, String tienDatCoc, String tienHoanTra,
                               Object[][] dichVuData) {
        setTitle("Hóa Đơn Hoàn Tiền");
        // Bỏ nút đóng, phóng to, thu nhỏ trên thanh tiêu đề
        setUndecorated(true); // Tắt toàn bộ thanh tiêu đề hệ thống
        getRootPane().setWindowDecorationStyle(JRootPane.PLAIN_DIALOG); // Chỉ hiển thị tiêu đề
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 700);
        setLayout(null);
        setResizable(false); // Ngăn không cho phóng to/thu nhỏ cửa sổ

        // Màu nền
        Color backgroundColor = new Color(240, 240, 240);
        getContentPane().setBackground(backgroundColor);

        // Thêm hình ảnh từ thư mục "img"
        try {
            File imageFile = new File("img/logodau.jpg");
            Image image = ImageIO.read(imageFile).getScaledInstance(600, 120, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(image);
            imageLabel = new JLabel(imageIcon);
            imageLabel.setBounds(0, 0, 600, 120);
            add(imageLabel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh từ thư mục img", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("HÓA ĐƠN HOÀN TIỀN");
        titleLabel.setBounds(200, 130, 200, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel);

        // Thông tin cơ bản
        int yPos = 170;
        int labelWidth = 150;
        int valueWidth = 200;

        // Mã hóa đơn hoàn tiền
        JLabel maHoaDonLabel = new JLabel("Mã hóa đơn hoàn tiền:");
        maHoaDonLabel.setBounds(50, yPos, labelWidth, 20);
        add(maHoaDonLabel);
        
        JLabel maHoaDonValue = new JLabel(maHoaDon);
        maHoaDonValue.setBounds(200, yPos, valueWidth, 20);
        maHoaDonValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(maHoaDonValue);

        // Ngày lập
        yPos += 30;
        JLabel ngayLapLabel = new JLabel("Ngày lập:");
        ngayLapLabel.setBounds(50, yPos, labelWidth, 20);
        add(ngayLapLabel);
        
        JLabel ngayLapValue = new JLabel(ngayLap);
        ngayLapValue.setBounds(200, yPos, valueWidth, 20);
        ngayLapValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(ngayLapValue);

        // Nhân viên
        yPos += 30;
        JLabel nhanVienLabel = new JLabel("Nhân viên:");
        nhanVienLabel.setBounds(50, yPos, labelWidth, 20);
        add(nhanVienLabel);
        
        JLabel nhanVienValue = new JLabel(nhanVien);
        nhanVienValue.setBounds(200, yPos, valueWidth, 20);
        nhanVienValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(nhanVienValue);

        // Khách hàng
        yPos += 30;
        JLabel khachHangLabel = new JLabel("Khách hàng:");
        khachHangLabel.setBounds(50, yPos, labelWidth, 20);
        add(khachHangLabel);
        
        JLabel khachHangValue = new JLabel(khachHang);
        khachHangValue.setBounds(200, yPos, valueWidth, 20);
        khachHangValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(khachHangValue);

        // Bảng dịch vụ - Thiết lập màu đen
        yPos += 40;
        String[] columnNames = {"STT", "Dịch vụ", "Đơn giá", "Số lượng", "Thành tiền"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Object[] row : dichVuData) {
            model.addRow(row);
        }

        dichVuTable = new JTable(model);
        dichVuTable.setRowHeight(25);
        
        // Thiết lập màu đen cho bảng
        dichVuTable.setBackground(Color.BLACK);
        dichVuTable.setForeground(Color.WHITE);
        dichVuTable.setGridColor(Color.DARK_GRAY);
        dichVuTable.setSelectionBackground(Color.DARK_GRAY);
        dichVuTable.setSelectionForeground(Color.WHITE);
        
        // Thiết lập màu cho header
        JTableHeader header = dichVuTable.getTableHeader();
        header.setBackground(Color.BLACK);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane tableScrollPane = new JScrollPane(dichVuTable);
        tableScrollPane.setBounds(50, yPos, 500, 150);
        add(tableScrollPane);

        // Số tiền đặt cọc
        yPos += 180;
        JLabel tienDatCocLabel = new JLabel("Số tiền đặt cọc:");
        tienDatCocLabel.setBounds(50, yPos, labelWidth, 20);
        add(tienDatCocLabel);
        
        JLabel tienDatCocValue = new JLabel(tienDatCoc);
        tienDatCocValue.setBounds(200, yPos, valueWidth, 20);
        tienDatCocValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(tienDatCocValue);

        // Số tiền hoàn trả
        yPos += 30;
        JLabel tienHoanTraLabel = new JLabel("Số tiền hoàn trả:");
        tienHoanTraLabel.setBounds(50, yPos, labelWidth, 20);
        add(tienHoanTraLabel);
        
        JLabel tienHoanTraValue = new JLabel(tienHoanTra);
        tienHoanTraValue.setBounds(200, yPos, valueWidth, 20);
        tienHoanTraValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(tienHoanTraValue);

        // Dòng kẻ ngang
        yPos += 40;
        JSeparator separator = new JSeparator();
        separator.setBounds(50, yPos, 500, 5);
        add(separator);

        // Thông điệp cảm ơn
        yPos += 20;
        JLabel thankYouLabel = new JLabel("Cảm ơn quý khách, hẹn gặp lại!");
        thankYouLabel.setBounds(200, yPos, 250, 20);
        thankYouLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        add(thankYouLabel);

        // Button In
        inButton = new JButton("In hóa đơn");
        inButton.setBounds(150, yPos + 40, 120, 30);
        inButton.setBackground(new Color(153, 51, 255));
        inButton.setForeground(Color.WHITE);
        inButton.setFocusPainted(false);
        add(inButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(300, yPos + 40, 120, 30);
        dongButton.setBackground(new Color(153, 51, 255));
        dongButton.setForeground(Color.WHITE);
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện cho nút Đóng
        dongButton.addActionListener(e -> dispose());

        // Xử lý sự kiện cho nút In
        inButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(HoaDonHoanTien.this, 
                "Đã gửi yêu cầu in hóa đơn thành công!", 
                "Thông báo", 
                JOptionPane.INFORMATION_MESSAGE);
        });

        // Cấu hình hiển thị
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Dữ liệu mẫu để test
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

        SwingUtilities.invokeLater(() -> 
            new HoaDonHoanTien(maHoaDon, ngayLap, nhanVien, khachHang, 
                                     tienDatCoc, tienHoanTra, dichVuData));
    }
}