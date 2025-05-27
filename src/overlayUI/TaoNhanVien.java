package overlayUI;

import javax.swing.*;
import javax.swing.text.JTextComponent;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import javax.imageio.ImageIO;

import com.toedter.calendar.JDateChooser;

import dao.DAO_NhanVien;
import dao.DAO_TaiKhoan;
import entity.TaiKhoan;
import gui.QuanLyNhanVien;

public class TaoNhanVien extends JDialog {

    private JTextField tenNhanVienTextField, soDienThoaiTextField, emailTextField, taiKhoanTextField;
	public static JTextField maNhanVienTextField;
    private JPasswordField matKhauTextField;
    public static JComboBox<String> loaiNhanVienComboBox;
    private JCheckBox hienThiMatKhauCheckBox;
    private JButton taoNhanVienButton, dongButton;
    private JLabel imageLabel;
    private JDateChooser ngayVaoLamDateChooser;
    public static  String khoiTaoMaNhanVien;
    private QuanLyNhanVien parentFrame;

    private boolean success;

    public TaoNhanVien(JFrame parentFrame) {
        super(parentFrame, "", true); // Modal dialog

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(400, 650);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(parentFrame);
        setResizable(false);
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

        // Label tiêu đề
        JLabel titleLabel = new JLabel("THÊM NHÂN VIÊN");
        titleLabel.setBounds(130, 130, 150, 20);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel);

        // Mã Nhân Viên
        JLabel maNhanVienLabel = new JLabel("Mã Nhân Viên:");
        maNhanVienLabel.setBounds(20, 160, 350, 20);
        add(maNhanVienLabel);

        maNhanVienTextField = new JTextField();
        maNhanVienTextField.setBounds(20, 180, 350, 25);
        maNhanVienTextField.setFocusable(false);
        maNhanVienTextField.setEditable(false);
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

        // Ngày vào làm
        JLabel ngayVaoLamLabel = new JLabel("Ngày vào làm:");
        ngayVaoLamLabel.setBounds(20, 310, 350, 20);
        add(ngayVaoLamLabel);

        ngayVaoLamDateChooser = new JDateChooser();
        ngayVaoLamDateChooser.setBounds(20, 330, 350, 25);
        ngayVaoLamDateChooser.setDateFormatString("dd/MM/yyyy");
        ngayVaoLamDateChooser.setDate(new Date());
        ngayVaoLamDateChooser.setMaxSelectableDate(new Date());
        add(ngayVaoLamDateChooser);

        // Số Điện Thoại
        JLabel soDienThoaiLabel = new JLabel("Số Điện Thoại:");
        soDienThoaiLabel.setBounds(20, 360, 350, 20);
        add(soDienThoaiLabel);
        soDienThoaiTextField = new JTextField();
        soDienThoaiTextField.setBounds(20, 380, 350, 25);
        add(soDienThoaiTextField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(20, 410, 350, 20);
        add(emailLabel);
        emailTextField = new JTextField();
        emailTextField.setBounds(20, 430, 350, 25);
        add(emailTextField);

        // Tài Khoản
        JLabel taiKhoanLabel = new JLabel("Tài Khoản:");
        taiKhoanLabel.setBounds(20, 460, 150, 20);
        add(taiKhoanLabel);
        taiKhoanTextField = new JTextField();
        taiKhoanTextField.setBounds(20, 480, 150, 25);
        add(taiKhoanTextField);

        // Mật Khẩu
        JLabel matKhauLabel = new JLabel("Mật Khẩu:");
        matKhauLabel.setBounds(220, 460, 150, 20);
        add(matKhauLabel);
        matKhauTextField = new JPasswordField();
        matKhauTextField.setBounds(220, 480, 150, 25);
        add(matKhauTextField);

        // Checkbox Hiển Thị Mật Khẩu
        hienThiMatKhauCheckBox = new JCheckBox("Hiện Thị Mật Khẩu");
        hienThiMatKhauCheckBox.setBounds(220, 510, 150, 20);
        hienThiMatKhauCheckBox.setBackground(backgroundColor);
        hienThiMatKhauCheckBox.addActionListener(e -> {
            matKhauTextField.setEchoChar(hienThiMatKhauCheckBox.isSelected() ? (char) 0 : '•');
        });
        add(hienThiMatKhauCheckBox);

        // Button Tạo Nhân Viên
        taoNhanVienButton = new JButton("Tạo Nhân Viên");
        taoNhanVienButton.setBounds(50, 550, 140, 40);
        taoNhanVienButton.setBackground(new Color(50, 205, 50));
        taoNhanVienButton.setForeground(Color.WHITE);
        taoNhanVienButton.setFont(new Font("Arial", Font.BOLD, 14));
        taoNhanVienButton.setFocusPainted(false);
        add(taoNhanVienButton);

        // Button Đóng
        dongButton = new JButton("Đóng");
        dongButton.setBounds(210, 550, 140, 40);
        dongButton.setBackground(new Color(255, 0, 0));
        dongButton.setForeground(Color.WHITE);
        dongButton.setFont(new Font("Arial", Font.BOLD, 14));
        dongButton.setFocusPainted(false);
        add(dongButton);

        dongButton.addActionListener(e -> dispose());

        DAO_NhanVien dao_NhanVien = new DAO_NhanVien();
		// Gán mã ban đầu
        dao_NhanVien.capNhatMaNhanVien();

        // Khi thay đổi loại nhân viên, cập nhật lại mã
        loaiNhanVienComboBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
            	dao_NhanVien.capNhatMaNhanVien();
            }
        });

        taoNhanVienButton.addActionListener(e -> {
            try {
                String loaiNV = (String) loaiNhanVienComboBox.getSelectedItem();
                String tenNV = tenNhanVienTextField.getText().trim();
                String sdt = soDienThoaiTextField.getText().trim();
                String email = emailTextField.getText().trim();
                String tenDangNhap = taiKhoanTextField.getText().trim();
                String matKhau = new String(matKhauTextField.getPassword()).trim();
                Date ngayVaoLamDate = ngayVaoLamDateChooser.getDate();

                if (tenNV.isEmpty()) throw new Exception("Tên nhân viên không được để trống");
                if (!tenNV.matches("([A-ZÀ-ỸĐ][a-zà-ỹđ]+)(\\s[A-ZÀ-ỸĐ][a-zà-ỹđ]+)*"))
                    throw new Exception("Tên nhân viên phải viết hoa chữ cái đầu mỗi từ");

                if (sdt.isEmpty()) throw new Exception("Số điện thoại không được để trống");
                if (!sdt.matches("^(03|05|07|08|09)\\d{8}$"))
                    throw new Exception("Số điện thoại phải bắt đầu bằng 03,05,07,08,09 và có 10 chữ số");

                if (email.isEmpty()) throw new Exception("Email không được để trống");
                if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                    throw new Exception("Email không hợp lệ (vd: example@domain.com)");

                if (tenDangNhap.isEmpty()) throw new Exception("Tài khoản không được để trống");
                if (matKhau.isEmpty()) throw new Exception("Mật khẩu không được để trống");
                if (ngayVaoLamDate == null) throw new Exception("Ngày vào làm không được để trống");

                DAO_TaiKhoan daoTaiKhoan = new DAO_TaiKhoan();

                // Kiểm tra trùng tên đăng nhập
                if (daoTaiKhoan.kiemTraTenDangNhapTonTai(tenDangNhap)) {
                    JOptionPane.showMessageDialog(null, "Tên tài khoản đã tồn tại. Vui lòng chọn tên khác.", 
                                                  "", JOptionPane.ERROR_MESSAGE);
                    return;
                }



                Instant instant = ngayVaoLamDate.toInstant();
                ZoneId zoneId = ZoneId.systemDefault();
                LocalDateTime ngayVaoLam = instant.atZone(zoneId).toLocalDateTime();

                boolean taoTK = daoTaiKhoan.themTaiKhoan(tenDangNhap, matKhau, LocalDateTime.now(), loaiNV);
                if (!taoTK) throw new Exception("Tạo tài khoản thất bại");

                TaiKhoan taiKhoanVuaTao = daoTaiKhoan.kiemTraDangNhap(tenDangNhap, matKhau);

                DAO_NhanVien daoNhanVien = new DAO_NhanVien();
                boolean taoNV = daoNhanVien.themNhanVien(tenNV, loaiNV, ngayVaoLam, taiKhoanVuaTao, sdt, email, "Đang làm");

                if (taoNV) {
                    JOptionPane.showMessageDialog(this, "Tạo nhân viên thành công!");
                    success = true;
                    tenNhanVienTextField.setText("");
                    soDienThoaiTextField.setText("");
                    emailTextField.setText("");
                    taiKhoanTextField.setText("");
                    matKhauTextField.setText("");
                    hienThiMatKhauCheckBox.setSelected(false);
                    ngayVaoLamDateChooser.setDate(new Date());
                    dao_NhanVien.capNhatMaNhanVien(); 
                } else {
                    throw new Exception("Tạo nhân viên thất bại");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

    }


    public boolean isSuccess() {
        return success;
    }

    public static boolean showDialog(JFrame parent) {
        TaoNhanVien dialog = new TaoNhanVien(parent);
        dialog.setVisible(true);
        return dialog.isSuccess();
    }
}
