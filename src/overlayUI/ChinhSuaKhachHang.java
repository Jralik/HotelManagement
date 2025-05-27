package overlayUI;

import javax.swing.*;
import dao.DAO_KhachHang;
import entity.KhachHang;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import javax.imageio.ImageIO;

public class ChinhSuaKhachHang extends JDialog {

    private JTextField tenKhachHangTextField, soDienThoaiTextField, cccdTextField;
    private JComboBox<String> diaChiComboBox;
    private JButton capNhatButton, dongButton;
    private JLabel imageLabel;
    private boolean success = false;

    public ChinhSuaKhachHang(Frame parent, String maKhachHang) {
        super(parent, "", true); // modal dialog
        setSize(400, 550);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(parent);
        try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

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
            JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "", JOptionPane.ERROR_MESSAGE);
        }

        JLabel titleLabel = new JLabel("CHỈNH SỬA KHÁCH HÀNG");
        titleLabel.setBounds(80, 130, 250, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Load icon images
        ImageIcon tenKhachHangIcon = new ImageIcon("img/account2-icon.png");
        ImageIcon soDienThoaiIcon = new ImageIcon("img/DienThoai.png");
        ImageIcon diaChiIcon = new ImageIcon("img/DiaChi.png");
        ImageIcon cccdIcon = new ImageIcon("img/CMND.png");

        int iconWidth = 20;
        int iconHeight = 20;
        tenKhachHangIcon = new ImageIcon(tenKhachHangIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH));
        soDienThoaiIcon = new ImageIcon(soDienThoaiIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH));
        diaChiIcon = new ImageIcon(diaChiIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH));
        cccdIcon = new ImageIcon(cccdIcon.getImage().getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH));

        JLabel tenKhachHangLabel = new JLabel("Nhập tên khách hàng:", tenKhachHangIcon, SwingConstants.LEFT);
        tenKhachHangLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        tenKhachHangLabel.setBounds(20, 160, 350, 20);
        tenKhachHangLabel.setIconTextGap(8);
        add(tenKhachHangLabel);

        tenKhachHangTextField = new JTextField();
        tenKhachHangTextField.setBounds(20, 180, 350, 35);
        add(tenKhachHangTextField);

        JLabel soDienThoaiLabel = new JLabel("Số điện thoại (03,05,07,08,09):", soDienThoaiIcon, SwingConstants.LEFT);
        soDienThoaiLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        soDienThoaiLabel.setBounds(20, 225, 350, 20);
        soDienThoaiLabel.setIconTextGap(8);
        add(soDienThoaiLabel);

        soDienThoaiTextField = new JTextField();
        soDienThoaiTextField.setBounds(20, 245, 350, 35);
        add(soDienThoaiTextField);

        JLabel diaChiLabel = new JLabel("Chọn tỉnh/thành phố:", diaChiIcon, SwingConstants.LEFT);
        diaChiLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        diaChiLabel.setBounds(20, 290, 350, 20);
        diaChiLabel.setIconTextGap(8);
        add(diaChiLabel);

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
            "Vĩnh Long", "Vĩnh Phúc", "Yên Bái", "Khác"
        };

        diaChiComboBox = new JComboBox<>(tinhThanhPho);
        diaChiComboBox.setBounds(20, 310, 350, 35);
        add(diaChiComboBox);

        JLabel cccdLabel = new JLabel("Số CCCD/CMND (9-12 ký tự):", cccdIcon, SwingConstants.LEFT);
        cccdLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        cccdLabel.setBounds(20, 355, 350, 20);
        cccdLabel.setIconTextGap(8);
        add(cccdLabel);

        cccdTextField = new JTextField();
        cccdTextField.setBounds(20, 375, 350, 35);
        add(cccdTextField);

        capNhatButton = new JButton("Cập nhật");
        capNhatButton.setBounds(50, 430, 120, 40);
        capNhatButton.setBackground(new Color(50, 205, 50));
        capNhatButton.setForeground(Color.WHITE);
        capNhatButton.setFont(new Font("Arial", Font.BOLD, 14));
        capNhatButton.setFocusPainted(false);
        add(capNhatButton);

        dongButton = new JButton("Đóng");
        dongButton.setBounds(200, 430, 120, 40);
        dongButton.setBackground(new Color(255, 0, 0));
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 14));
        dongButton.setFocusPainted(false);
        add(dongButton);

        try {
            KhachHang khachHang = DAO_KhachHang.getKhachHangTheoMaKhachHang(maKhachHang);
            tenKhachHangTextField.setText(khachHang.getTenKhachHang());
            soDienThoaiTextField.setText(khachHang.getSoDienThoai());
            diaChiComboBox.setSelectedItem(khachHang.getDiaChi());
            cccdTextField.setText(khachHang.getSoCMND_Visa());
        } catch (SQLException e) {
            e.printStackTrace();
        }

        dongButton.addActionListener(e -> dispose());
        capNhatButton.addActionListener(e -> chinhSuaKhachHang(maKhachHang));
    }

    private void chinhSuaKhachHang(String maKhachHang) {
        String tenKH = tenKhachHangTextField.getText().trim();
        String sdt = soDienThoaiTextField.getText().trim();
        String diaChi = (String) diaChiComboBox.getSelectedItem();
        String cccd = cccdTextField.getText().trim();

        try {
            if (tenKH.isEmpty()) throw new Exception("Tên khách hàng không được để trống");
            if (sdt.isEmpty()) throw new Exception("Số điện thoại không được để trống");
            if (!sdt.matches("^(03|05|07|08|09)\\d{8}$"))
                throw new Exception("Số điện thoại phải bắt đầu bằng 03, 05, 07, 08 hoặc 09 và có 10 chữ số");
            if (cccd.isEmpty()) throw new Exception("Số CCCD/CMND không được để trống");
            if (!cccd.matches("^\\d{9,12}$")) throw new Exception("Số CCCD/CMND phải có từ 9 đến 12 chữ số");

            KhachHang khachHang = DAO_KhachHang.getKhachHangTheoMaKhachHang(maKhachHang);
            KhachHang updateKH = new KhachHang(khachHang.getMaKhachHang(), tenKH, diaChi, sdt, cccd);

            boolean result = new DAO_KhachHang().updateKhachHang(updateKH);
            if (result) {
                JOptionPane.showMessageDialog(this, "Chỉnh sửa khách hàng thành công!", "",
                        JOptionPane.INFORMATION_MESSAGE);
                success = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Chỉnh sửa khách hàng thất bại!", "", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSuccess() {
        return success;
    }
}
