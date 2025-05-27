package overlayUI;

import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.text.Normalizer;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import javax.imageio.ImageIO;
import dao.DAO_NhanVien;
import dao.DAO_TaiKhoan;
import entity.NhanVien;
import entity.TaiKhoan;

public class ChinhSuaNhanVien extends JDialog {

	private JTextField tenNhanVienTextField, soDienThoaiTextField, emailTextField, taiKhoanTextField;
	private JPasswordField matKhauTextField;
	private JComboBox<String> loaiNhanVienComboBox, trangThaiComboBox;
	private JCheckBox hienThiMatKhauCheckBox;
	private JButton thayDoiButton, dongButton;
	private JLabel imageLabel;
	private JDateChooser ngayVaoLamDateChooser;
	private boolean success;

	public ChinhSuaNhanVien(JFrame parent, String maNhanVien) {
		super(parent, "", true);
		setSize(400, 650); // Increased height to accommodate the new combobox
		setLayout(null);
		setResizable(false);
		setLocationRelativeTo(getParent());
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
			JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}

		// Label tiêu đề
		JLabel titleLabel = new JLabel("CHỈNH SỬA NHÂN VIÊN");
		titleLabel.setBounds(100, 130, 200, 20);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
		add(titleLabel);

		// Tên Nhân Viên
		JLabel tenNhanVienLabel = new JLabel("Tên Nhân Viên:");
		tenNhanVienLabel.setBounds(20, 160, 350, 20);
		add(tenNhanVienLabel);
		tenNhanVienTextField = new JTextField();
		tenNhanVienTextField.setBounds(20, 180, 350, 25);
		add(tenNhanVienTextField);

		// Loại Nhân Viên
		JLabel loaiNhanVienLabel = new JLabel("Loại Nhân Viên:");
		loaiNhanVienLabel.setBounds(20, 210, 350, 20);
		add(loaiNhanVienLabel);
		String[] loaiNhanVienOptions = { "QL", "LT" };
		loaiNhanVienComboBox = new JComboBox<>(loaiNhanVienOptions);
		loaiNhanVienComboBox.setBounds(20, 230, 350, 25);
		add(loaiNhanVienComboBox);

		// Ngày vào làm
		JLabel ngayVaoLamLabel = new JLabel("Ngày vào làm:");
		ngayVaoLamLabel.setBounds(20, 260, 350, 20);
		add(ngayVaoLamLabel);

		ngayVaoLamDateChooser = new JDateChooser();
		ngayVaoLamDateChooser.setBounds(20, 280, 350, 25);
		ngayVaoLamDateChooser.setDateFormatString("dd/MM/yyyy");
		ngayVaoLamDateChooser.setDate(new Date());
		ngayVaoLamDateChooser.setMaxSelectableDate(new Date());
		add(ngayVaoLamDateChooser);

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

		// Trạng thái (NEW)
		JLabel trangThaiLabel = new JLabel("Trạng thái:");
		trangThaiLabel.setBounds(20, 410, 350, 20);
		add(trangThaiLabel);
		String[] trangThaiOptions = { "Đang làm", "Đã nghỉ" };
		trangThaiComboBox = new JComboBox<>(trangThaiOptions);
		trangThaiComboBox.setBounds(20, 430, 350, 25);
		add(trangThaiComboBox);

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
			if (hienThiMatKhauCheckBox.isSelected()) {
				matKhauTextField.setEchoChar((char) 0);
			} else {
				matKhauTextField.setEchoChar('•');
			}
		});
		add(hienThiMatKhauCheckBox);

		// Button Thay Đổi
		thayDoiButton = new JButton("Cập Nhật");
		thayDoiButton.setBounds(50, 550, 140, 40);
		thayDoiButton.setBackground(new Color(50, 205, 50));
		thayDoiButton.setForeground(Color.WHITE);
		thayDoiButton.setFont(new Font("Arial", Font.BOLD, 14));
		thayDoiButton.setFocusPainted(false);
		add(thayDoiButton);

		// Button Đóng
		dongButton = new JButton("Đóng");
		dongButton.setBounds(210, 550, 140, 40);
		dongButton.setBackground(new Color(255, 0, 0));
		dongButton.setForeground(Color.WHITE);
		dongButton.setFont(new Font("Arial", Font.BOLD, 14));
		dongButton.setFocusPainted(false);
		add(dongButton);

		// Xử lý sự kiện
		dongButton.addActionListener(e -> dispose());

		thayDoiButton.addActionListener(e -> {
			try {
				xuLyChinhSuaNhanVien(maNhanVien);
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
			}
		});

		try {
			loadNhanVienData(maNhanVien);
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu nhân viên", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	private boolean validateInputs() throws Exception {
		// Lấy thông tin từ form
		String tenNV = tenNhanVienTextField.getText().trim();
		String loaiNV = (String) loaiNhanVienComboBox.getSelectedItem();
		String sdt = soDienThoaiTextField.getText().trim();
		String email = emailTextField.getText().trim();
		String trangThai = (String) trangThaiComboBox.getSelectedItem();
		String taiKhoan = taiKhoanTextField.getText().trim();
		String matKhau = new String(matKhauTextField.getPassword());
		Date ngayVaoLam = ngayVaoLamDateChooser.getDate();

		// Validate dữ liệu (same as before)
		if (tenNV.isEmpty()) {
			tenNhanVienTextField.requestFocus();
			throw new Exception("Tên nhân viên không được để trống");
		}

		tenNV = Normalizer.normalize(tenNV, Normalizer.Form.NFC);

		// Regex kiểm tra tên, mỗi từ viết hoa chữ cái đầu
		String regex = "^[A-ZÀÁẠẢÃÂẦẤẬẨẪĂẰẮẶẲẴÈÉẸẺẼÊỀẾỆỂỄÌÍỊỈĨÒÓỌỎÕÔỒỐỘỔỖƠỜỚỢỞỠÙÚỤỦŨƯỪỨỰỬỮỲÝỴỶỸĐ]"
				+ "[a-zàáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]*"
				+ "(\\s[A-ZÀÁẠẢÃÂẦẤẬẨẪĂẰẮẶẲẴÈÉẸẺẼÊỀẾỆỂỄÌÍỊỈĨÒÓỌỎÕÔỒỐỘỔỖƠỜỚỢỞỠÙÚỤỦŨƯỪỨỰỬỮỲÝỴỶỸĐ]"
				+ "[a-zàáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]*)*$";

		if (!tenNV.matches(regex)) {
			tenNhanVienTextField.requestFocus();
			throw new Exception("Tên nhân viên phải viết hoa chữ cái đầu mỗi từ");
		}

		if (sdt.isEmpty()) {
			soDienThoaiTextField.requestFocus();
			throw new Exception("Số điện thoại không được để trống");
		}

		if (!sdt.matches("^(03|05|07|08|09)\\d{8}$")) {
			soDienThoaiTextField.requestFocus();
			throw new Exception("Số điện thoại phải bắt đầu bằng 03,05,07,08,09 và có 10 chữ số");
		}

		if (email.isEmpty()) {
			emailTextField.requestFocus();
			throw new Exception("Email không được để trống");
		}

		if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
			emailTextField.requestFocus();
			throw new Exception("Email không hợp lệ (vd: example@domain.com)");
		}

		if (taiKhoan.isEmpty()) {
			taiKhoanTextField.requestFocus();
			throw new Exception("Tài khoản không được để trống");
		}

		if (matKhau.isEmpty()) {
			matKhauTextField.requestFocus();
			throw new Exception("Mật khẩu không được để trống");
		}

		if (ngayVaoLam == null) {
			throw new Exception("Ngày vào làm không hợp lệ");
		}

		return true;
	}

	private void xuLyChinhSuaNhanVien(String maNhanVien) throws Exception {
		validateInputs();

		String tenNV = tenNhanVienTextField.getText().trim();
		String loaiNV = (String) loaiNhanVienComboBox.getSelectedItem();
		String sdt = soDienThoaiTextField.getText().trim();
		String email = emailTextField.getText().trim();
		String trangThai = (String) trangThaiComboBox.getSelectedItem();
		String TentaiKhoan = taiKhoanTextField.getText().trim();
		String matKhau = new String(matKhauTextField.getPassword());
		Date ngayVaoLamDate = ngayVaoLamDateChooser.getDate();

		DAO_NhanVien nhanVienDao = new DAO_NhanVien();
		NhanVien nhanVienCu = nhanVienDao.getNhanVienTheoMa(maNhanVien);

		// cập nhật tài khoản
		DAO_TaiKhoan taiKhoanDao = new DAO_TaiKhoan();
		TaiKhoan taiKhoanMoi = new TaiKhoan(nhanVienCu.getTaiKhoan().getIdTaiKhoan(), TentaiKhoan, matKhau,
				nhanVienCu.getTaiKhoan().getNgayTao());
		boolean UpdateTaiKhoan = taiKhoanDao.updateTaiKhoan(taiKhoanMoi);

		// Chuyển đổi date thành localdatetime
		Instant instant = ngayVaoLamDate.toInstant();
		ZoneId zoneId = ZoneId.systemDefault();
		LocalDateTime ngayVaoLam = instant.atZone(zoneId).toLocalDateTime();

		// cập nhật nhân viên
		NhanVien nhanVienMoi = new NhanVien(nhanVienCu.getMaNhanVien(), tenNV, loaiNV, ngayVaoLam, taiKhoanMoi, sdt,
				email, trangThai);

		boolean UpdateNhanVien = nhanVienDao.updateNhanVien(nhanVienMoi);

		if (UpdateTaiKhoan && UpdateNhanVien) {
			JOptionPane.showMessageDialog(this, "Chỉnh sửa nhân viên thành công!", "Thành công",
					JOptionPane.INFORMATION_MESSAGE);
			success = true;
			dispose();
		} else {
			JOptionPane.showMessageDialog(this, "Chỉnh sửa nhân viên thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void loadNhanVienData(String maNhanVien) throws SQLException {
		NhanVien nhanVien = new DAO_NhanVien().getNhanVienTheoMa(maNhanVien);

		tenNhanVienTextField.setText(nhanVien.getTenNhanVien());
		loaiNhanVienComboBox.setSelectedItem(nhanVien.getLoaiNhanVien());

		Date ngayVaoLam = Date.from(nhanVien.getNgayVaoLam().atZone(ZoneId.systemDefault()).toInstant());
		ngayVaoLamDateChooser.setDate(ngayVaoLam);

		soDienThoaiTextField.setText(nhanVien.getsDT());
		emailTextField.setText(nhanVien.getEmail());

		// Set the status combobox
		trangThaiComboBox.setSelectedItem(nhanVien.getTrangThai());

		taiKhoanTextField.setText(nhanVien.getTaiKhoan().getTenTaiKhoan());
		matKhauTextField.setText(nhanVien.getTaiKhoan().getMatKhau());
	}

	public boolean isSuccess() {
		return success;
	}

	public static void main(String[] args) {
		JFrame frame = new JFrame();
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);

		ChinhSuaNhanVien dialog = new ChinhSuaNhanVien(frame, "LT2502");
		dialog.setVisible(true);
	}
}