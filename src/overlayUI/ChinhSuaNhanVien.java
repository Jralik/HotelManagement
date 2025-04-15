package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ChinhSuaNhanVien extends JFrame {

    private JTextField maNhanVienTextField, tenNhanVienTextField, soDienThoaiTextField, emailTextField, taiKhoanTextField;
    private JPasswordField matKhauTextField;
    private JComboBox<String> loaiNhanVienComboBox;
    private JCheckBox hienThiMatKhauCheckBox;
    private JButton thayDoiButton, dongButton;
    private JLabel imageLabel;

    public ChinhSuaNhanVien() {
        setTitle("Chỉnh Sửa Nhân Viên");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 600);
        setLayout(null);
        setResizable(false);
        setUndecorated(true); // Loại bỏ thanh tiêu đề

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
        JLabel titleLabel = new JLabel("CHỈNH SỬA NHÂN VIÊN");
        titleLabel.setBounds(100, 130, 200, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Mã Nhân Viên
        JLabel maNhanVienLabel = new JLabel("Mã Nhân Viên:");
        maNhanVienLabel.setBounds(20, 160, 350, 20);
        add(maNhanVienLabel);
        maNhanVienTextField = new JTextField();
        maNhanVienTextField.setBounds(20, 180, 350, 25);
        maNhanVienTextField.setEditable(false); // Không cho chỉnh sửa mã NV
        maNhanVienTextField.setBackground(Color.WHITE);
        add(maNhanVienTextField);

        // Tên Nhân Viên
        JLabel tenNhanVienLabel = new JLabel("Tên Nhân Viên:");
        tenNhanVienLabel.setBounds(20, 210, 350, 20);
        add(tenNhanVienLabel);
        tenNhanVienTextField = new JTextField();
        tenNhanVienTextField.setBounds(20, 230, 350, 25);
        add(tenNhanVienTextField);

        // Loại Nhân Viên
        JLabel loaiNhanVienLabel = new JLabel("Loại Nhân Viên:");
        loaiNhanVienLabel.setBounds(20, 260, 350, 20);
        add(loaiNhanVienLabel);
        String[] loaiNhanVienOptions = {"QL", "LT"};
        loaiNhanVienComboBox = new JComboBox<>(loaiNhanVienOptions);
        loaiNhanVienComboBox.setBounds(20, 280, 350, 25);
        add(loaiNhanVienComboBox);

        // Số Điện Thoại
        JLabel soDienThoaiLabel = new JLabel("Số Điện Thoại:");
        soDienThoaiLabel.setBounds(20, 310, 350, 20);
        add(soDienThoaiLabel);
        soDienThoaiTextField = new JTextField();
        soDienThoaiTextField.setBounds(20, 330, 350, 25);
        add(soDienThoaiTextField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(20, 360, 350, 20);
        add(emailLabel);
        emailTextField = new JTextField();
        emailTextField.setBounds(20, 380, 350, 25);
        add(emailTextField);

        // Tài Khoản
        JLabel taiKhoanLabel = new JLabel("Tài Khoản:");
        taiKhoanLabel.setBounds(20, 410, 150, 20);
        add(taiKhoanLabel);
        taiKhoanTextField = new JTextField();
        taiKhoanTextField.setBounds(20, 430, 150, 25);
        add(taiKhoanTextField);

        // Mật Khẩu
        JLabel matKhauLabel = new JLabel("Mật Khẩu:");
        matKhauLabel.setBounds(220, 410, 150, 20);
        add(matKhauLabel);
        matKhauTextField = new JPasswordField();
        matKhauTextField.setBounds(220, 430, 150, 25);
        add(matKhauTextField);

        // Checkbox Hiển Thị Mật Khẩu
        hienThiMatKhauCheckBox = new JCheckBox("Hiện Thị Mật Khẩu");
        hienThiMatKhauCheckBox.setBounds(220, 460, 150, 20);
        hienThiMatKhauCheckBox.setBackground(backgroundColor);
        hienThiMatKhauCheckBox.addActionListener(e -> {
            if (hienThiMatKhauCheckBox.isSelected()) {
                matKhauTextField.setEchoChar((char) 0);
            } else {
                matKhauTextField.setEchoChar('•');
            }
        });
        add(hienThiMatKhauCheckBox);

        // Button Thay Đổi
        thayDoiButton = new JButton("Lưu Thay Đổi");
        thayDoiButton.setBounds(50, 500, 140, 40);
        thayDoiButton.setBackground(new Color(50, 205, 50)); // Màu xanh lá
        thayDoiButton.setForeground(Color.WHITE);
        thayDoiButton.setFont(new Font("Arial", Font.BOLD, 14));
        thayDoiButton.setFocusPainted(false);
        add(thayDoiButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(210, 500, 140, 40);
        dongButton.setBackground(new Color(255, 0, 0)); // Màu đỏ
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 14));
        dongButton.setFocusPainted(false);
        add(dongButton);

        // Xử lý sự kiện
        dongButton.addActionListener(e -> dispose());

        thayDoiButton.addActionListener(e -> {
            try {
                // Lấy thông tin từ form
                String maNV = maNhanVienTextField.getText();
                String tenNV = tenNhanVienTextField.getText().trim();
                String loaiNV = (String) loaiNhanVienComboBox.getSelectedItem();
                String sdt = soDienThoaiTextField.getText().trim();
                String email = emailTextField.getText().trim();
                String taiKhoan = taiKhoanTextField.getText().trim();
                String matKhau = new String(matKhauTextField.getPassword());

                // Validate dữ liệu
                if (maNV.isEmpty()) {
                    throw new Exception("Mã nhân viên không hợp lệ");
                }
                
                if (tenNV.isEmpty()) {
                    throw new Exception("Tên nhân viên không được để trống");
                }
                
                if (!tenNV.matches("^[A-ZÀÁẠẢÃÂẦẤẬẨẪĂẰẮẶẲẴÈÉẸẺẼÊỀẾỆỂỄÌÍỊỈĨÒÓỌỎÕÔỒỐỘỔỖƠỜỚỢỞỠÙÚỤỦŨƯỪỨỰỬỮỲÝỴỶỸĐ][a-zàáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]*(\\s[A-ZÀÁẠẢÃÂẦẤẬẨẪĂẰẮẶẲẴÈÉẸẺẼÊỀẾỆỂỄÌÍỊỈĨÒÓỌỎÕÔỒỐỘỔỖƠỜỚỢỞỠÙÚỤỦŨƯỪỨỰỬỮỲÝỴỶỸĐ][a-zàáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]*)*$")) {
                    throw new Exception("Tên nhân viên phải viết hoa chữ cái đầu mỗi từ");
                }
                
                if (sdt.isEmpty()) {
                    throw new Exception("Số điện thoại không được để trống");
                }
                
                if (!sdt.matches("^(03|05|07|08|09)\\d{8}$")) {
                    throw new Exception("Số điện thoại phải bắt đầu bằng 03,05,07,08,09 và có 10 chữ số");
                }
                
                if (email.isEmpty()) {
                    throw new Exception("Email không được để trống");
                }
                
                if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                    throw new Exception("Email không hợp lệ (vd: example@domain.com)");
                }
                
                if (taiKhoan.isEmpty()) {
                    throw new Exception("Tài khoản không được để trống");
                }
                
                if (matKhau.isEmpty()) {
                    throw new Exception("Mật khẩu không được để trống");
                }

                // Hiển thị thông báo thành công
                JOptionPane.showMessageDialog(this, 
                    "Cập nhật nhân viên thành công!\n" +
                    "Mã NV: " + maNV + "\n" +
                    "Tên NV: " + tenNV + "\n" +
                    "Loại NV: " + loaiNV + "\n" +
                    "SĐT: " + sdt + "\n" +
                    "Email: " + email + "\n" +
                    "Tài khoản: " + taiKhoan, 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Giả lập dữ liệu nhân viên cần chỉnh sửa (trong thực tế sẽ load từ DB)
        loadNhanVienData();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Phương thức giả lập load dữ liệu nhân viên
    private void loadNhanVienData() {
        // Giả sử đây là dữ liệu nhân viên được load từ database
        maNhanVienTextField.setText("QL2201");
        tenNhanVienTextField.setText("Nguyễn Văn A");
        loaiNhanVienComboBox.setSelectedItem("QL");
        soDienThoaiTextField.setText("0387654321");
        emailTextField.setText("nva@company.com");
        taiKhoanTextField.setText("nva");
        matKhauTextField.setText("password123");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChinhSuaNhanVien());
    }
}