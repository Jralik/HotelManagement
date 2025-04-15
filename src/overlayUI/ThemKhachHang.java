package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ThemKhachHang extends JFrame {

    private JTextField tenKhachHangTextField, soDienThoaiTextField, cccdTextField;
    private JComboBox<String> diaChiComboBox;
    private JButton capNhatButton, dongButton;
    private JLabel imageLabel;

    public ThemKhachHang() {
        setTitle("Thêm Khách Hàng");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 500);
        setLayout(null);
        setResizable(false);
        setUndecorated(true);

        // Màu nền
        Color backgroundColor = new Color(240, 240, 240);
        getContentPane().setBackground(backgroundColor);

        // Thêm hình ảnh logo
        try {
            File imageFile = new File("img/logodau.jpg");
            Image image = ImageIO.read(imageFile).getScaledInstance(400, 120, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(image);
            imageLabel = new JLabel(imageIcon);
            imageLabel.setBounds(0, 0, 400, 120);
            add(imageLabel);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        // Label tiêu đề
        JLabel titleLabel = new JLabel("THÊM KHÁCH HÀNG");
        titleLabel.setBounds(120, 130, 250, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Load icon images
        ImageIcon tenKhachHangIcon = new ImageIcon("img\\account2-icon.png");
        ImageIcon soDienThoaiIcon = new ImageIcon("img\\DienThoai.png");
        ImageIcon diaChiIcon = new ImageIcon("img\\DiaChi.png");
        ImageIcon cccdIcon = new ImageIcon("img\\CMND.png");

        // Scale the icons
        int iconWidth = 20;
        int iconHeight = 20;
        Image tenKhachHangImage = tenKhachHangIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image soDienThoaiImage = soDienThoaiIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image diaChiImage = diaChiIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);
        Image cccdImage = cccdIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);

        tenKhachHangIcon = new ImageIcon(tenKhachHangImage);
        soDienThoaiIcon = new ImageIcon(soDienThoaiImage);
        diaChiIcon = new ImageIcon(diaChiImage);
        cccdIcon = new ImageIcon(cccdImage);

        // Tên Khách Hàng Label with icon
        JLabel tenKhachHangLabel = new JLabel("Nhập tên khách hàng", tenKhachHangIcon, SwingConstants.LEFT);
        tenKhachHangLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tenKhachHangLabel.setBounds(20, 160, 350, 20);
        tenKhachHangLabel.setIconTextGap(8);
        add(tenKhachHangLabel);

        // Tên Khách Hàng TextField
        tenKhachHangTextField = new JTextField();
        tenKhachHangTextField.setBounds(20, 180, 350, 35);
        add(tenKhachHangTextField);

        // Số Điện Thoại Label with icon
        JLabel soDienThoaiLabel = new JLabel("Số điện thoại", soDienThoaiIcon, SwingConstants.LEFT);
        soDienThoaiLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        soDienThoaiLabel.setBounds(20, 225, 350, 20);
        soDienThoaiLabel.setIconTextGap(8);
        add(soDienThoaiLabel);

        // Số Điện Thoại TextField
        soDienThoaiTextField = new JTextField();
        soDienThoaiTextField.setBounds(20, 245, 350, 35);
        add(soDienThoaiTextField);

        // Địa Chỉ Label with icon
        JLabel diaChiLabel = new JLabel("Chọn tỉnh/thành phố", diaChiIcon, SwingConstants.LEFT);
        diaChiLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        diaChiLabel.setBounds(20, 290, 350, 20);
        diaChiLabel.setIconTextGap(8);
        add(diaChiLabel);

        // Danh sách tỉnh/thành phố Việt Nam
        String[] tinhThanhPho = {
            "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", 
            "Bắc Ninh", "Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", 
            "Bình Thuận", "Cà Mau", "Cần Thơ", "Cao Bằng", "Đà Nẵng", 
            "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai", "Đồng Tháp", 
            "Gia Lai", "Hà Giang", "Hà Nam", "Hà Nội", "Hà Tĩnh", 
            "Hải Dương", "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", 
            "Khánh Hòa", "Kiên Giang", "Kon Tum", "Lai Châu", "Lâm Đồng", 
            "Lạng Sơn", "Lào Cai", "Long An", "Nam Định", "Nghệ An", 
            "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình", 
            "Quảng Nam", "Quảng Ngãi", "Quảng Ninh", "Quảng Trị", "Sóc Trăng", 
            "Sơn La", "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa", 
            "Thừa Thiên Huế", "Tiền Giang", "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", 
            "Vĩnh Long", "Vĩnh Phúc", "Yên Bái"
        };

        // Địa Chỉ ComboBox
        diaChiComboBox = new JComboBox<>(tinhThanhPho);
        diaChiComboBox.setBounds(20, 310, 350, 35);
        add(diaChiComboBox);

        // Số CCCD Label with icon
        JLabel cccdLabel = new JLabel("Số CCCD/CMND", cccdIcon, SwingConstants.LEFT);
        cccdLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        cccdLabel.setBounds(20, 355, 350, 20);
        cccdLabel.setIconTextGap(8);
        add(cccdLabel);

        // Số CCCD TextField
        cccdTextField = new JTextField();
        cccdTextField.setBounds(20, 375, 350, 35);
        add(cccdTextField);

        // Button Cập Nhật
        capNhatButton = new JButton("Cập nhật");
        capNhatButton.setBackground(new Color(50, 205, 50));
        capNhatButton.setBounds(50, 430, 120, 40);
        capNhatButton.setForeground(Color.WHITE);
        capNhatButton.setFont(new Font("Arial", Font.BOLD, 14));
        capNhatButton.setFocusPainted(false);
        add(capNhatButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBackground(new Color(255, 0, 0));
        dongButton.setBounds(200, 430, 120, 40);
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 14));
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện
        dongButton.addActionListener(e -> dispose());

        capNhatButton.addActionListener(e -> {
            String tenKH = tenKhachHangTextField.getText().trim();
            String sdt = soDienThoaiTextField.getText().trim();
            String diaChi = (String) diaChiComboBox.getSelectedItem();
            String cccd = cccdTextField.getText().trim();

            try {
                // Validate tên khách hàng
                if (tenKH.isEmpty()) {
                    throw new Exception("Tên khách hàng không được để trống");
                }

                // Validate số điện thoại
                if (sdt.isEmpty()) {
                    throw new Exception("Số điện thoại không được để trống");
                }
                
                if (!sdt.matches("^(03|05|07|08|09)\\d{8}$")) {
                    throw new Exception("Số điện thoại phải bắt đầu bằng 03, 05, 07, 08 hoặc 09 và có 10 chữ số");
                }

                // Validate CCCD/CMND
                if (cccd.isEmpty()) {
                    throw new Exception("Số CCCD/CMND không được để trống");
                }
                
                if (!cccd.matches("^\\d{9,12}$")) {
                    throw new Exception("Số CCCD/CMND phải có từ 9 đến 12 chữ số");
                }

                // Nếu tất cả validation pass
                JOptionPane.showMessageDialog(this, 
                    "Thêm khách hàng thành công!\n" +
                    "Mã KH: KH" + String.format("%06d", (int)(Math.random() * 1000000)) + "\n" +
                    "Tên KH: " + tenKH + "\n" +
                    "SĐT: " + sdt + "\n" +
                    "Địa chỉ: " + diaChi + "\n" +
                    "CCCD/CMND: " + cccd, 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Reset form
                tenKhachHangTextField.setText("");
                soDienThoaiTextField.setText("");
                cccdTextField.setText("");
                diaChiComboBox.setSelectedIndex(0);
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ThemKhachHang());
    }
}