package gui;

import javax.swing.*;

import overlayUI.DangKyDichVu;

public class TestUI {
    public static void main(String[] args) {
        // Đảm bảo giao diện chạy trên luồng Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Đăng Ký Dịch Vụ");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(960, 600); // Kích thước phù hợp với setBounds bạn đã dùng
            frame.setLocationRelativeTo(null); // Hiển thị ở giữa màn hình

//            TrangChu dangKyDichVu = new TrangChu(null); // Khởi tạo giao diện của bạn // Gán vào frame

            frame.setVisible(true); // Hiển thị cửa sổ
        });
    }
}
