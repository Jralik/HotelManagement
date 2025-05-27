package overlayUI;

import javax.swing.*;

import dao.DAO_KhachHang;
import entity.KhachHang;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ThemKhachHang extends JDialog {
	private JTextField tenKhachHangTextField, soDienThoaiTextField, cccdTextField;
	private JComboBox<String> diaChiComboBox;
	private JButton capNhatButton, dongButton;
	private JLabel imageLabel;
	private boolean success = false;

	public ThemKhachHang(JFrame parent) {
		super(parent, "", true); // Modal dialog
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(400, 550);
		setLayout(null);
		setResizable(false);
		try {
    	    ImageIcon icon = new ImageIcon("img/logoungdung.jpg");
    	    setIconImage(icon.getImage());
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

		// Đặt vị trí giữa cửa sổ cha
		setLocationRelativeTo(parent);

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
		Image tenKhachHangImage = tenKhachHangIcon.getImage().getScaledInstance(iconWidth, iconHeight,
				Image.SCALE_SMOOTH);
		Image soDienThoaiImage = soDienThoaiIcon.getImage().getScaledInstance(iconWidth, iconHeight,
				Image.SCALE_SMOOTH);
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
		String[] tinhThanhPho = { "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Bắc Kạn", "Bạc Liêu", "Bắc Ninh",
				"Bến Tre", "Bình Định", "Bình Dương", "Bình Phước", "Bình Thuận", "Cà Mau", "Cần Thơ", "Cao Bằng",
				"Đà Nẵng", "Đắk Lắk", "Đắk Nông", "Điện Biên", "Đồng Nai", "Đồng Tháp", "Gia Lai", "Hà Giang", "Hà Nam",
				"Hà Nội", "Hà Tĩnh", "Hải Dương", "Hải Phòng", "Hậu Giang", "Hòa Bình", "Hưng Yên", "Khánh Hòa",
				"Kiên Giang", "Kon Tum", "Lai Châu", "Lâm Đồng", "Lạng Sơn", "Lào Cai", "Long An", "Nam Định",
				"Nghệ An", "Ninh Bình", "Ninh Thuận", "Phú Thọ", "Phú Yên", "Quảng Bình", "Quảng Nam", "Quảng Ngãi",
				"Quảng Ninh", "Quảng Trị", "Sóc Trăng", "Sơn La", "Tây Ninh", "Thái Bình", "Thái Nguyên", "Thanh Hóa",
				"Thừa Thiên Huế", "Tiền Giang", "TP Hồ Chí Minh", "Trà Vinh", "Tuyên Quang", "Vĩnh Long", "Vĩnh Phúc",
				"Yên Bái", "Khác" };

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
		capNhatButton = new JButton("Thêm");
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

		dongButton.addActionListener(e -> {
			success = false;
			dispose();
		});

		// Xử lý sự kiện nút Cập nhật
		capNhatButton.addActionListener(e -> xuLyThemKhachHang());
	}

	// Xử lý sự kiện thêm khách hàng
	private void xuLyThemKhachHang() {
		String tenKH = tenKhachHangTextField.getText().trim();
		String sdt = soDienThoaiTextField.getText().trim();
		String diaChi = (String) diaChiComboBox.getSelectedItem();
		String cccd = cccdTextField.getText().trim();

		try {
			// Validate dữ liệu
			if (tenKH.isEmpty())
				throw new Exception("Tên khách hàng không được để trống");
			if (sdt.isEmpty())
				throw new Exception("Số điện thoại không được để trống");
			if (!sdt.matches("^(03|05|07|08|09)\\d{8}$")) {
				throw new Exception("Số điện thoại phải hợp lệ (VD: 03x, 05x, ...)");
			}
			if (cccd.isEmpty())
				throw new Exception("CCCD không được để trống");
			if (!cccd.matches("^\\d{9,12}$")) {
				throw new Exception("CCCD phải có từ 9 đến 12 chữ số");
			}

			// Gọi DAO xử lý thêm
			boolean result = DAO_KhachHang.insertKhachHang(tenKH, diaChi, sdt, cccd);
			if (result) {
				JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!", "",
						JOptionPane.INFORMATION_MESSAGE);
				
				success = true;
				dispose();
				
			} else {
				JOptionPane.showMessageDialog(this, "Thêm khách hàng thất bại!", "", JOptionPane.ERROR_MESSAGE);
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	public boolean isSuccess() {
		return success;
	}

	public static boolean showDialog(JFrame parent) {
		ThemKhachHang dialog = new ThemKhachHang(parent);
		dialog.setVisible(true); // Dialog sẽ chặn ở đây cho đến khi đóng
		return dialog.isSuccess();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			// Tạo frame giả làm parent
			JFrame testFrame = new JFrame();
			testFrame.setSize(800, 600);
			testFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

			// Hiển thị dialog test
			ThemKhachHang dialog = new ThemKhachHang(testFrame);
			dialog.setVisible(true);

			// Khi dialog đóng, đóng luôn frame test
			testFrame.dispose();
		});
	}
}