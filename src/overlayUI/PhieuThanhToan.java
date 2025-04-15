package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class PhieuThanhToan extends JFrame {

    public PhieuThanhToan(String maHoaDon, String ngayLap, String nhanVien, 
                         String khachHang, Object[][] dichVuData, String tongTien) {
        setTitle("PHIẾU THANH TOÁN HÓA ĐƠN");
        setUndecorated(true);
        getRootPane().setWindowDecorationStyle(JRootPane.PLAIN_DIALOG);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 600);
        setLayout(null);
        setResizable(false);

        // Màu nền
        Color backgroundColor = new Color(240, 240, 240);
        getContentPane().setBackground(backgroundColor);

        // Thêm logo
        try {
            File imageFile = new File("img/logodau.jpg");
            Image image = ImageIO.read(imageFile).getScaledInstance(600, 120, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(image);
            JLabel imageLabel = new JLabel(imageIcon);
            imageLabel.setBounds(0, 0, 600, 120);
            add(imageLabel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("PHIẾU THANH TOÁN HÓA ĐƠN");
        titleLabel.setBounds(180, 130, 250, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel);

        // Thông tin cơ bản
        int yPos = 180;
        int labelWidth = 100;
        int valueWidth = 300;

        // Mã hóa đơn
        JLabel maHoaDonLabel = new JLabel("Mã hóa đơn:");
        maHoaDonLabel.setBounds(50, yPos, labelWidth, 20);
        add(maHoaDonLabel);
        
        JLabel maHoaDonValue = new JLabel(maHoaDon);
        maHoaDonValue.setBounds(150, yPos, valueWidth, 20);
        maHoaDonValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(maHoaDonValue);

        // Nhân viên
        yPos += 30;
        JLabel nhanVienLabel = new JLabel("Nhân viên:");
        nhanVienLabel.setBounds(50, yPos, labelWidth, 20);
        add(nhanVienLabel);
        
        JLabel nhanVienValue = new JLabel(nhanVien);
        nhanVienValue.setBounds(150, yPos, valueWidth, 20);
        nhanVienValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(nhanVienValue);

        // Khách hàng
        yPos += 30;
        JLabel khachHangLabel = new JLabel("Khách hàng:");
        khachHangLabel.setBounds(50, yPos, labelWidth, 20);
        add(khachHangLabel);
        
        JLabel khachHangValue = new JLabel(khachHang);
        khachHangValue.setBounds(150, yPos, valueWidth, 20);
        khachHangValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(khachHangValue);

        // Ngày lập
        yPos += 30;
        JLabel ngayLapLabel = new JLabel("Ngày lập:");
        ngayLapLabel.setBounds(50, yPos, labelWidth, 20);
        add(ngayLapLabel);
        
        JLabel ngayLapValue = new JLabel(ngayLap);
        ngayLapValue.setBounds(150, yPos, valueWidth, 20);
        ngayLapValue.setFont(new Font("Arial", Font.PLAIN, 12));
        add(ngayLapValue);

        // Bảng dịch vụ (giống như trong hình)
        yPos += 40;
        String[] columnNames = {"STT", "Tên phòng/Dịch vụ", "Thời gian/Đơn vị", "Tiền", "Vat/Phạt", "Ghi Chú"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Object[] row : dichVuData) {
            model.addRow(row);
        }

        JTable dichVuTable = new JTable(model);
        dichVuTable.setRowHeight(25);
        
        // Thiết lập màu cho bảng
        dichVuTable.setBackground(Color.WHITE);
        dichVuTable.setForeground(Color.BLACK);
        dichVuTable.setGridColor(Color.LIGHT_GRAY);
        
        // Thiết lập màu cho header
        JTableHeader header = dichVuTable.getTableHeader();
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane tableScrollPane = new JScrollPane(dichVuTable);
        tableScrollPane.setBounds(50, yPos, 500, 100);
        add(tableScrollPane);

        // Tổng tiền
        yPos += 120;
        JLabel tongTienLabel = new JLabel("Tổng Tiền:");
        tongTienLabel.setBounds(50, yPos, labelWidth, 20);
        tongTienLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(tongTienLabel);
        
        JLabel tongTienValue = new JLabel(tongTien + " VND");
        tongTienValue.setBounds(150, yPos, valueWidth, 20);
        tongTienValue.setFont(new Font("Arial", Font.BOLD, 14));
        add(tongTienValue);

        // Dòng kẻ ngang
        yPos += 40;
        JSeparator separator = new JSeparator();
        separator.setBounds(50, yPos, 500, 1);
        add(separator);

        // Thông điệp cảm ơn
        yPos += 10;
        JLabel thankYouLabel = new JLabel("Chân thành cảm ơn quý khách");
        thankYouLabel.setBounds(200, yPos, 250, 20);
        thankYouLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        add(thankYouLabel);

        // Nút Xác nhận (thay thế 2 nút In và Đóng)
        JButton xacNhanButton = new JButton("Xác nhận");
        xacNhanButton.setBounds(225, yPos + 40, 150, 30);
        xacNhanButton.setBackground(new Color(70, 130, 180));
        xacNhanButton.setForeground(Color.WHITE);
        xacNhanButton.setFont(new Font("Arial", Font.BOLD, 14));
        xacNhanButton.setFocusPainted(false);
        add(xacNhanButton);

        // Xử lý sự kiện cho nút Xác nhận
        xacNhanButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(PhieuThanhToan.this, 
                "Đã xác nhận thanh toán thành công!", 
                "Thông báo", 
                JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });

        // Cấu hình hiển thị
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Dữ liệu mẫu để test (giống như trong hình)
        String maHoaDon = "HD001";
        String ngayLap = "15/04/2023";
        String nhanVien = "Nguyễn Văn A";
        String khachHang = "Trần Thị B";
        String tongTien = "30.000.000";
        
        Object[][] dichVuData = {
            {"1", "Tổng thống", "12h 30/12/2025 to 12h 3/4/2025", "30.000.000", "10%", "vnd"}
        };

        SwingUtilities.invokeLater(() -> 
            new PhieuThanhToan(maHoaDon, ngayLap, nhanVien, khachHang, 
                              dichVuData, tongTien));
    }
}