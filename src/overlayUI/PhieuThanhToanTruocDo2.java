package overlayUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import dao.DAO_ChiTietComBo;
import dao.DAO_ChiTietDichVu;
import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDon;
import dao.DAO_KhuyenMai;
import dao.DAO_PhieuDatPhong;
import dao.DAO_PhuThu;
import entity.ChiTietComBo;
import entity.ChiTietDichVu;
import entity.ChiTietPhieuDatPhong;
import entity.DichVu;
import entity.HoaDon;
import entity.KhuyenMai;
import entity.Phong;
import entity.PhuThu;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

public class PhieuThanhToanTruocDo2 extends JFrame {

	private LocalDateTime ngayLap;
	private double TongtienPhong;
	private double TongtienDichVu;
	private double tongTienDatCoc;
	private double tongTien;
	private DefaultTableModel model;
	private JButton btnApDungKM;
	private KhuyenMai khuyenMaiApDung;
	private JLabel tongTienPhong_DichVu;
	private JLabel tongTienThueValue;
	private JLabel tongTienThueLabel;
	private JLabel tongTienPhong_DichVuValue;
	private JLabel tongTienLabel;
	private JLabel tongTienValue;
	private JLabel tienGiamGiaValue;
	private JLabel tienGiamGiaLabel;
	private double TongTienChuaGiamGia;
	public JLabel titleLabel;
	public JButton btnHuy;
	public JButton xacNhanButton;
	private JLabel tongTienCocLabel;
	private JLabel tongTienCocValue;
	private JLabel tongTienTraLabel;
	private JLabel tongTienTraValue;
	private JComboBox<String> cmbMaKhuyenMai;
	private JComboBox<Object> cmbPhuThu;
	private JButton btnThemPhuThu;
	private double phuThuCheckInSom;
	private double phuThuCheckOutTre;
	private double phuThuTreEm;
	private double TongPhuThuTruocDo = 0;
	private double TongPhuThu = 0;
	private JLabel lbTongTienPhuThu;
	private JLabel lbTongPhuThuValue;
	private List<PhuThu> dsPhuThu = new ArrayList<>();
	private List<PhuThu> dsPhuThuCu = null;
	private List<ChiTietPhieuDatPhong> dsChiTietPhong = null;
	// Lấy danh sách dịch vụ
	private List<ChiTietDichVu> dsDichVu = null;
	private String tenPhuThu;
	private int soLuong;
	private double phuThuCheckOutSom;
	private long soNgayCheckOutSom;
	private double TongTienGiamGia;
	private JButton btnThemMoiPhuThu;
	private JPopupMenu popupMenu;
	private long thoiGianO;
	private JButton btnRefresh;

	public PhieuThanhToanTruocDo2(HoaDon hoaDon, String ngayDen, String ngayDi,
			List<ChiTietPhieuDatPhong> dsChiTietPhongCu) {
		setTitle("PHIẾU THANH TOÁN HÓA ĐƠN");
		setUndecorated(true);
		getRootPane().setWindowDecorationStyle(JRootPane.PLAIN_DIALOG);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(550, 750);
		setLayout(null);
		setResizable(false);
		// Cấu hình hiển thị
		setLocationRelativeTo(null);

		// Thông tin về ngày
		// FORMAT NGÀY GIỜ
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		// PARSE ngày đến và ngày trả
		LocalDateTime ngayDen_time = LocalDateTime.parse(ngayDen, formatter);
		LocalDateTime ngayTra_time = LocalDateTime.parse(ngayDi, formatter);
		thoiGianO = ChronoUnit.DAYS.between(ngayDen_time.toLocalDate(), LocalDate.now());
		System.out.println("Thoi Gian O: " + thoiGianO);
		
		// Màu nền
		Color backgroundColor = new Color(240, 240, 240);
		getContentPane().setBackground(backgroundColor);

		// Thêm logo
		try {
			File imageFile = new File("img/logodau.jpg");
			Image image = ImageIO.read(imageFile).getScaledInstance(550, 120, Image.SCALE_SMOOTH);
			ImageIcon imageIcon = new ImageIcon(image);
			JLabel imageLabel = new JLabel(imageIcon);
			imageLabel.setBounds(0, 0, 550, 120);
			add(imageLabel);
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Không thể tải hình ảnh logo", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}

		// Label tiêu đề
		titleLabel = new JLabel("HÓA ĐƠN THANH TOÁN");
		titleLabel.setBounds(175, 130, 250, 30);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
		add(titleLabel);

		// Thông tin cơ bản
		int yPos = 170;
		int labelWidth = 200;
		int valueWidth = 300;

		// Mã hóa đơn
		JLabel maHoaDonLabel = new JLabel("Mã hóa đơn:");
		maHoaDonLabel.setBounds(50, yPos, labelWidth, 20);
		add(maHoaDonLabel);

		JLabel maHoaDonValue = new JLabel(hoaDon.getMaHD());
		maHoaDonValue.setBounds(150, yPos, valueWidth, 20);
		maHoaDonValue.setFont(new Font("Arial", Font.PLAIN, 12));
		add(maHoaDonValue);

		// Nhân viên
		yPos += 20;
		JLabel nhanVienLabel = new JLabel("Nhân viên:");
		nhanVienLabel.setBounds(50, yPos, labelWidth, 20);
		add(nhanVienLabel);

		JLabel nhanVienValue = new JLabel(hoaDon.getNhanVien().getTenNhanVien());
		nhanVienValue.setBounds(150, yPos, valueWidth, 20);
		nhanVienValue.setFont(new Font("Arial", Font.PLAIN, 12));
		add(nhanVienValue);

		// Khách hàng
		yPos += 20;
		JLabel khachHangLabel = new JLabel("Khách hàng:");
		khachHangLabel.setBounds(50, yPos, labelWidth, 20);
		add(khachHangLabel);

		JLabel khachHangValue = new JLabel(hoaDon.getKhachHang().getTenKhachHang());
		khachHangValue.setBounds(150, yPos, valueWidth, 20);
		khachHangValue.setFont(new Font("Arial", Font.PLAIN, 12));
		add(khachHangValue);

		// Ngày lập
		yPos += 20;
		JLabel ngayLapLabel = new JLabel("Ngày lập:");
		ngayLapLabel.setBounds(50, yPos, labelWidth, 20);
		add(ngayLapLabel);

		ngayLap = LocalDateTime.now();
		DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yy");
		JLabel ngayLapValue = new JLabel(ngayLap.format(dateFormat));
		ngayLapValue.setBounds(150, yPos, valueWidth, 20);
		ngayLapValue.setFont(new Font("Arial", Font.PLAIN, 12));
		add(ngayLapValue);

		// Ngày lập
		yPos += 20;
		JLabel thoiGianOLabel = new JLabel("Thời gian ở:");
		thoiGianOLabel.setBounds(50, yPos, labelWidth, 20);
		add(thoiGianOLabel);

		JLabel thoiGianOValue = new JLabel(ngayDen + "-" + LocalDateTime.now().format(formatter));
		thoiGianOValue.setBounds(150, yPos, valueWidth, 20);
		thoiGianOValue.setFont(new Font("Arial", Font.PLAIN, 12));
		add(thoiGianOValue);

		// Thêm phần nhập mã khuyến mãi
		yPos += 30;

		JLabel lblMaKhuyenMai = new JLabel("Mã khuyến mãi:");
		lblMaKhuyenMai.setBounds(50, yPos, 100, 20);
		add(lblMaKhuyenMai);

		cmbMaKhuyenMai = new JComboBox<>();
		cmbMaKhuyenMai.setBounds(150, yPos, 200, 25);
		add(cmbMaKhuyenMai);

		List<String> dsMaKhuyenMai = null;
		try {
			dsMaKhuyenMai = new DAO_KhuyenMai().layDanhSachMaDangHoatDong();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (dsMaKhuyenMai != null) {
			for (String ma : dsMaKhuyenMai) {
				cmbMaKhuyenMai.addItem(ma);
			}
		}

		// Nút áp dụng khuyến mãi
		btnApDungKM = new JButton("Áp dụng");
		btnApDungKM.setBounds(360, yPos, 80, 25);
		btnApDungKM.setBackground(new Color(70, 130, 180));
		btnApDungKM.setForeground(Color.WHITE);
		add(btnApDungKM);
		// Nút refresh
		btnRefresh = new JButton("Làm Mới");
		btnRefresh.setBounds(450, yPos, 90, 25);
		btnRefresh.setBackground(new Color(70, 130, 180));
		btnRefresh.setForeground(Color.WHITE);
		add(btnRefresh);
		// Thêm phần nhập mã khuyến mãi
		yPos += 30;
		JLabel lblPhuThu = new JLabel("Phụ thu:");
		lblPhuThu.setBounds(50, yPos, 100, 20);
		add(lblPhuThu);

		cmbPhuThu = new JComboBox<>();
		cmbPhuThu.setBounds(150, yPos, 200, 25);
		add(cmbPhuThu);

		// Nút thêm phụ thu mãi
		btnThemPhuThu = new JButton("Thêm");
		btnThemPhuThu.setBounds(360, yPos, 70, 25);
		btnThemPhuThu.setBackground(new Color(70, 130, 180));
		btnThemPhuThu.setForeground(Color.WHITE);
		add(btnThemPhuThu);

		// Nút thêm phụ thu mãi
		btnThemMoiPhuThu = new JButton("Thêm mới");
		btnThemMoiPhuThu.setBounds(440, yPos, 95, 25);
		btnThemMoiPhuThu.setBackground(new Color(70, 130, 180));
		btnThemMoiPhuThu.setForeground(Color.WHITE);
		add(btnThemMoiPhuThu);

		// Tạo popup menu
		popupMenu = new JPopupMenu();
		JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

		JLabel lblTen = new JLabel("Tên phụ thu:");
		JTextField txtTen = new JTextField(15);

		JLabel lblGia = new JLabel("Giá phụ thu:");
		JTextField txtGia = new JTextField(15);

		JButton btnXacNhan = new JButton("Xác nhận");
		panel.add(lblTen);
		panel.add(txtTen);
		panel.add(lblGia);
		panel.add(txtGia);
		panel.add(new JLabel()); // trống
		panel.add(btnXacNhan);

		popupMenu.add(panel);

		// ======= TÍNH PHỤ THU CHECK-IN SỚM =======
		LocalDateTime noonCheckIn = ngayDen_time.toLocalDate().atTime(12, 0);
		phuThuCheckInSom = 0;
		tenPhuThu = "";

		if (ngayDen_time.isBefore(noonCheckIn)) {
			Duration duration = Duration.between(ngayDen_time, noonCheckIn);
			long soGioPhuThu = duration.toHours();
			if (duration.toMinutes() % 60 != 0) {
				soGioPhuThu++;
			}
			phuThuCheckInSom = soGioPhuThu * 50000;
			if (phuThuCheckInSom > 0) {
				cmbPhuThu.addItem(
						("Check-in sớm: " + String.format("%,.0f", phuThuCheckInSom) + " VND").replace(",", "."));
			}
		}
		// ======= TÍNH PHỤ THU CHECK-OUT SỚM =======
		phuThuCheckOutSom = 0;
		if (LocalDate.now().isBefore(ngayTra_time.toLocalDate())) {

			soNgayCheckOutSom = ChronoUnit.DAYS.between(LocalDate.now(), ngayTra_time.toLocalDate());
			phuThuCheckOutSom = hoaDon.getPhieuDatPhong().tinhTienPhong() * 0.5 * soNgayCheckOutSom;
			cmbPhuThu.addItem(("Check-out sớm: " + String.format("%d ngày", soNgayCheckOutSom)).replace(",", "."));
		}
		// ======= TÍNH PHỤ THU CHECK-OUT TRỄ =======
		LocalDateTime noonCheckOut = ngayTra_time.toLocalDate().atTime(12, 0);
		phuThuCheckOutTre = 0;
		if (ngayTra_time.isAfter(noonCheckOut)) {
			if (ngayTra_time.isBefore(ngayTra_time.toLocalDate().atTime(15, 0))) {
				phuThuCheckOutTre = hoaDon.getPhieuDatPhong().tinhTienPhong() * 0.3f;
				cmbPhuThu.addItem(("Check-out trễ (12h-15h): " + String.format("%,.0f", phuThuCheckOutTre) + " VND")
						.replace(",", "."));
			} else if (ngayTra_time.isBefore(ngayTra_time.toLocalDate().atTime(18, 0))) {
				phuThuCheckOutTre = hoaDon.getPhieuDatPhong().tinhTienPhong() * 0.5f;
				cmbPhuThu.addItem(("Check-out trễ (15h-18h): " + String.format("%,.0f", phuThuCheckOutTre) + " VND")
						.replace(",", "."));
			} else {
				phuThuCheckOutTre = hoaDon.getPhieuDatPhong().tinhTienPhong();
				cmbPhuThu.addItem(("Check-out trễ sau 18h: " + String.format("%,.0f", phuThuCheckOutTre) + " VND")
						.replace(",", "."));
			}
		}

		//
		phuThuTreEm = 0;
		if (hoaDon.getPhieuDatPhong().getSoTreEm() > 0) {
			cmbPhuThu.addItem("Trẻ em đi cùng: " + hoaDon.getPhieuDatPhong().getSoTreEm());
			phuThuTreEm = 100000;
		}

		// Bảng dịch vụ (giống như trong hình)
		yPos += 40;
		String[] columnNames = { "STT", "Các chi Tiêu", "Số lượng", "Thành tiền" };
		model = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		JTable dichVuTable = new JTable(model);
		dichVuTable.setRowHeight(25);
		dichVuTable.getColumnModel().getColumn(0).setMaxWidth(30);
		dichVuTable.getColumnModel().getColumn(2).setMaxWidth(70);
		dichVuTable.getColumnModel().getColumn(1).setMaxWidth(225);
		dichVuTable.getColumnModel().getColumn(3).setMaxWidth(100);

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
		tableScrollPane.setBounds(50, yPos, 425, 150);
		add(tableScrollPane);
		// thêm data
		loadData(hoaDon);

		// Tổng tiền phòng và dịch vụ
		yPos += 150;
		tongTienPhong_DichVu = new JLabel("Tổng tiền phòng và dịch vụ:");
		tongTienPhong_DichVu.setBounds(50, yPos, labelWidth, 20);
		tongTienPhong_DichVu.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienPhong_DichVu);

		TongtienPhong = hoaDon.getPhieuDatPhong().tinhTongTienPhong();
		TongtienDichVu = hoaDon.getPhieuDatPhong().tinhTongTienDichVu();
		tongTienPhong_DichVuValue = new JLabel(
				String.format("%,.0f VND", TongtienPhong + TongtienDichVu).replace(",", "."));

		tongTienPhong_DichVuValue.setBounds(220, yPos, valueWidth, 20);
		tongTienPhong_DichVuValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienPhong_DichVuValue);

		// TienPhuThu
		lbTongTienPhuThu = new JLabel("Tổng tiền phụ thu:");
		lbTongTienPhuThu.setBounds(320, yPos, labelWidth, 20);
		lbTongTienPhuThu.setFont(new Font("Arial", Font.BOLD, 12));
		add(lbTongTienPhuThu);

		lbTongPhuThuValue = new JLabel(String.format("%,.0f VND", TongPhuThuTruocDo).replace(",", "."));

		lbTongPhuThuValue.setBounds(430, yPos, valueWidth, 20);
		lbTongPhuThuValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(lbTongPhuThuValue);

		// Tổng tiền thuế
		yPos += 20;
		tongTienThueLabel = new JLabel("Tổng tiền thuế:");
		tongTienThueLabel.setBounds(50, yPos, labelWidth, 20);
		tongTienThueLabel.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienThueLabel);

		double tienThue = (TongtienPhong + TongtienDichVu + TongPhuThu + TongPhuThuTruocDo) * 0.1
				+ TongtienDichVu * 0.05;
		tongTienThueValue = new JLabel(String.format("%,.0f VND", tienThue).replace(",", "."));
		tongTienThueValue.setBounds(150, yPos, valueWidth, 20);
		tongTienThueValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienThueValue);

		// Tổng tiền
		tongTien = hoaDon.getThanhTien();
		tongTienLabel = new JLabel("Tổng tiền:");
		tongTienLabel.setBounds(320, yPos, labelWidth, 20);
		tongTienLabel.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienLabel);

		tongTienValue = new JLabel(String.format("%,.0f VND", tongTien).replace(",", "."));
		tongTienValue.setBounds(430, yPos, valueWidth, 20);
		tongTienValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienValue);

		// Tiền giảm giá
		yPos += 20;
		String tiLeGiamGia = hoaDon.getKhuyenMai() != null
				? String.format(" (%,.0f", hoaDon.getKhuyenMai().getGiamGia()).replace(",", ".") + "%)"
				: "";
		tienGiamGiaLabel = new JLabel("Tiền giảm giá " + tiLeGiamGia + ":");
		tienGiamGiaLabel.setBounds(50, yPos, labelWidth, 20);
		tienGiamGiaLabel.setFont(new Font("Arial", Font.BOLD, 12));
		add(tienGiamGiaLabel);

		if (tiLeGiamGia.isBlank()) {
			tienGiamGiaValue = new JLabel(String.format("%,.0f VND", 0.0).replace(",", "."));
		} else {
			TongTienGiamGia = (TongtienPhong + TongtienDichVu) * hoaDon.getKhuyenMai().getGiamGia() / 100;
			tienGiamGiaValue = new JLabel(String.format("%,.0f VND", TongTienGiamGia).replace(",", "."));
		}

		tienGiamGiaValue.setBounds(175, yPos, valueWidth, 20);
		tienGiamGiaValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(tienGiamGiaValue);

		// Tiền đặt cọc
		tongTienDatCoc = hoaDon.getPhieuDatPhong().tinhTongTienCoc();
		tongTienCocLabel = new JLabel("Tiền đặt cọc:");
		tongTienCocLabel.setBounds(320, yPos, labelWidth, 20);
		tongTienCocLabel.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienCocLabel);

		tongTienCocValue = new JLabel(String.format("%,.0f VND", tongTienDatCoc).replace(",", "."));
		tongTienCocValue.setBounds(430, yPos, valueWidth, 20);
		tongTienCocValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienCocValue);

		// Tiền cần trả
		yPos += 30;
		tongTienTraLabel = new JLabel("Tiền cần trả:");
		tongTienTraLabel.setBounds(200, yPos, labelWidth, 20);
		tongTienTraLabel.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienTraLabel);

		tongTienTraValue = new JLabel(String.format("%,.0f VND", tongTien - tongTienDatCoc).replace(",", "."));
		tongTienTraValue.setBounds(275, yPos, valueWidth, 20);
		tongTienTraValue.setFont(new Font("Arial", Font.BOLD, 12));
		add(tongTienTraValue);

		// Dòng kẻ ngang
		yPos += 40;
		JSeparator separator = new JSeparator();
		separator.setBounds(50, yPos, 400, 1);
		add(separator);

		// Thông điệp cảm ơn
		yPos += 10;
		JLabel thankYouLabel = new JLabel("Chân thành cảm ơn quý khách");
		thankYouLabel.setBounds(200, yPos, 250, 20);
		thankYouLabel.setFont(new Font("Arial", Font.ITALIC, 12));
		add(thankYouLabel);

		// Nút Xác nhận (thay thế 2 nút In và Đóng)
		xacNhanButton = new JButton("Xác nhận");
		xacNhanButton.setBounds(150, yPos + 40, 100, 30);
		xacNhanButton.setBackground(new Color(70, 130, 180));
		xacNhanButton.setForeground(Color.WHITE);
		xacNhanButton.setFont(new Font("Arial", Font.BOLD, 14));
		xacNhanButton.setFocusPainted(false);
		add(xacNhanButton);
		// Nút Xác nhận (thay thế 2 nút In và Đóng)
		btnHuy = new JButton("Hủy");
		btnHuy.setBounds(300, yPos + 40, 100, 30);
		btnHuy.setBackground(new Color(70, 130, 180));
		btnHuy.setForeground(Color.WHITE);
		btnHuy.setFont(new Font("Arial", Font.BOLD, 14));
		btnHuy.setFocusPainted(false);
		add(btnHuy);

//---------------------------Listener----------------------------
		// Sự kiện khi nhấn nút "Thêm phụ thu mới"
		btnThemMoiPhuThu.addActionListener(e -> {
			{
				popupMenu.show(btnThemMoiPhuThu, -300, btnThemMoiPhuThu.getHeight());
			}
		});

		// Sự kiện khi xác nhận thêm phụ thu mới
		btnXacNhan.addActionListener(e -> {
			{
				String ten = txtTen.getText().trim();
				String giaStr = txtGia.getText().trim();

				if (ten.isEmpty() || giaStr.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
					return;
				}

				try {
					double gia = Double.parseDouble(giaStr);
					// TODO: thêm vào danh sách, bảng, hoặc xử lý dữ liệu ở đây
					JOptionPane.showMessageDialog(null, "Đã thêm phụ thu: " + ten + " - " + gia + " VNĐ");
					// STT dựa vào số dòng hiện tại
					int stt = model.getRowCount() + 1;
					model.addRow(new Object[] { stt, ten, "", String.format("%,.0f VND", gia).replace(",", ".") });
					dsPhuThu.add(new PhuThu("", ten, gia, hoaDon));
					// cập nhật lại thông tin về tiền
					TongPhuThu += gia;
					lbTongPhuThuValue
							.setText(String.format("%,.0f VND", TongPhuThu + TongPhuThuTruocDo).replace(",", "."));
					capNhatGiaTriHoaDon(hoaDon);
					popupMenu.setVisible(false); // Ẩn popup
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Giá phụ thu phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		// Xử lý sự kiện cho nút Xác nhận thanh toán
		xacNhanButton.addActionListener(e -> {
			try {
				if (dsPhuThu.size() > 0) {
					for (int i = 0; i < dsPhuThu.size(); i++) {
						dsPhuThu.get(i).setMaPhuThu(new DAO_PhuThu().generateMaPhuThu());
						new DAO_PhuThu().insertPhuThu(dsPhuThu.get(i));
					}
				}

				// Cập nhật trạng thái phiếu thành check-out
				hoaDon.getPhieuDatPhong().setTrangThai("2");
				boolean capNhatPhieu = false;
				capNhatPhieu = new DAO_PhieuDatPhong().capNhatPhieuDatPhong(hoaDon.getPhieuDatPhong());
				if (!capNhatPhieu) {
					JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật phiếu");
					return;
				}
				// Tạo mã phụ thu
				if (dsPhuThu.size() > 0) {
					for (int i = 0; i < dsPhuThu.size(); i++) {
						dsPhuThu.get(i).setMaPhuThu(new DAO_PhuThu().generateMaPhuThu());
					}
				}
				// Cập nhật trạng thái hóa đơn thành "Đã thanh toán"
				hoaDon.setTrangThai("1");

				// Cập nhật ngày thanh toán (nếu cần)
				hoaDon.setNgayLapHoaDon(LocalDateTime.now());
				// Cập nhật vào CSDL
				boolean capNhat = new DAO_HoaDon().capNhatHoaDon(hoaDon);

				if (capNhat) {
					// Thông báo thành công
					JOptionPane.showMessageDialog(PhieuThanhToanTruocDo2.this,
							"Đã xác nhận thanh toán thành công!\nMã hóa đơn: " + hoaDon.getMaHD(), "Thông báo",
							JOptionPane.INFORMATION_MESSAGE);

					// Hiển thị tùy chọn in hóa đơn
					int printOption = JOptionPane.showConfirmDialog(PhieuThanhToanTruocDo2.this,
							"Bạn có muốn in hóa đơn không?", "In hóa đơn", JOptionPane.YES_NO_OPTION);

					if (printOption == JOptionPane.YES_OPTION) {
						new InHoaDon(hoaDon).setVisible(true);
					}

					dispose();
				} else {
					JOptionPane.showMessageDialog(PhieuThanhToanTruocDo2.this, "Cập nhật hóa đơn thất bại", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(PhieuThanhToanTruocDo2.this,
						"Lỗi hệ thống khi cập nhật hóa đơn: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
			}
		});

		btnHuy.addActionListener(e -> {
			try {
				for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhongCu) {
					if (!new DAO_ChiTietPhieuDatPhong().capNhatChiTietPhieuDatPhong(chiTiet)) {
						JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật chi tiết");
						return;
					}
				}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			dispose();
		});

		btnRefresh.addActionListener(e -> {
			model.setRowCount(0);
			TongPhuThu = 0;
			dsPhuThu.clear();
			loadData(hoaDon);
			capNhatGiaTriHoaDon(hoaDon);
		});

		// Xử lý sự kiện khi nhấn nút áp dụng
		btnApDungKM.addActionListener(e -> apDungKhuyenMai(hoaDon));
		btnThemPhuThu.addActionListener(e -> themPhuThuVaoTable(hoaDon));
	}

	private void loadData(HoaDon hoaDon) {
		// Lấy danh sách chi tiết phòng
		try {
			dsChiTietPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<Object[]> dsDichVu = null;
		dsDichVu = new DAO_ChiTietDichVu().layThongTinDichVuTheoPhieu(hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
		// Lấy danh sách phụ thu đã tạo cho hóa đơn
		try {
			dsPhuThuCu = new DAO_PhuThu().getPhuThuTheoHoaDon(hoaDon.getMaHD());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		List<ChiTietComBo> dsComboDichVu = new DAO_ChiTietComBo().getChiTietComboTheoMaPhieu(hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
		
		int stt = 1;

		// Thêm thông tin phòng vào bảng
		if (dsChiTietPhong != null && dsChiTietPhong.size() > 0) {
			for (ChiTietPhieuDatPhong ctpdp : dsChiTietPhong) {
				// Tính số ngày thuê
				long soDem = ctpdp.tinhDemO();
				// Lấy thông tin phòng
				Phong phong = ctpdp.getPhong();
				double giaPhong = phong.getLoaiPhong().getGiaPhong();
				double thanhTien = giaPhong * soDem;

				Object[] row = { stt++, phong.getTenPhong() + " (" + phong.getLoaiPhong().getTenLoaiPhong() + ")",
						soDem + " đêm", String.format("%,.0f VND", thanhTien).replace(",", ".") };
				model.addRow(row);
			}
		}

		// Thêm thông tin dịch vụ vào bảng
		if (dsDichVu != null && dsDichVu.size() > 0) {
			for (Object[] dv : dsDichVu) {
				
				Object[] row = { stt++, dv[1].toString(), dv[2].toString(),
						 String.format("%,.0f VND",dv[3])};
				model.addRow(row);
			}
		}
		
		// Thêm thông tin combo vào bảng
		if (dsComboDichVu != null && dsComboDichVu.size() > 0) {
			for (ChiTietComBo ctcb : dsComboDichVu) {
				
				Object[] row = { stt++, ctcb.getComBoDichVu().getTenComBo(), ctcb.getSoLuong()
						, String.format("%,.0f VND", ctcb.getSoLuong()* ctcb.getComBoDichVu().getGiaTien()).replace(",", ".")};
				model.addRow(row);
			}
		}
		
		// thêm phụ thu đã tạo vào bảng
		if (dsPhuThuCu != null && dsPhuThuCu.size() > 0) {
			for (PhuThu phuThu : dsPhuThuCu) {
				
				Object[] row = { stt++, phuThu.getTenPhuThu(), 
						"" ,String.format("%,.0f VND", phuThu.getTienPhuThu()).replace(",", ".")};
				model.addRow(row);
				//
				TongPhuThuTruocDo += phuThu.getTienPhuThu();
			}
		}
	}
	public void themPhuThuVaoTable(HoaDon hoaDon) {
		String loaiPhuThu = (String) cmbPhuThu.getSelectedItem();
		if (loaiPhuThu == null || loaiPhuThu.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn loại phụ thu.");
			return;
		}

		// ❗ Kiểm tra trùng tên phụ thu trong bảng
		for (int i = 0; i < model.getRowCount(); i++) {
			String tenPhuThuTrongTable = (String) model.getValueAt(i, 1); // Cột 1: Tên phòng/Dịch vụ
			if (tenPhuThuTrongTable.equalsIgnoreCase(loaiPhuThu)) {
				JOptionPane.showMessageDialog(null, "Phụ thu này đã được thêm trước đó.");
				return;
			}
		}

		double thanhTien = 0;
		if (loaiPhuThu.contains("Check-in")) {
			tenPhuThu = "Check-in sớm";
			soLuong = dsChiTietPhong.size();
			thanhTien = phuThuCheckInSom * soLuong; // Đã tính trước
		} else if (loaiPhuThu.contains("Check-out trễ")) {
			tenPhuThu = "Check-out trễ";
			thanhTien = phuThuCheckOutTre;
		} else if (loaiPhuThu.contains("Check-out sớm")) {
			tenPhuThu = "Check-out sớm";
			thanhTien = phuThuCheckOutSom;
		} else if (loaiPhuThu.contains("em")) {
			tenPhuThu = "Trẻ em ở cùng";
			soLuong = hoaDon.getPhieuDatPhong().getSoTreEm();
			thanhTien = phuThuTreEm * soLuong * thoiGianO;
		}
		// Có thể xử lý thêm loại phụ thu khác ở đây

		// STT dựa vào số dòng hiện tại
		int stt = model.getRowCount() + 1;
		model.addRow(new Object[] { stt, tenPhuThu, "", String.format("%,.0f VND", thanhTien).replace(",", ".") });
		dsPhuThu.add(new PhuThu("", tenPhuThu, thanhTien, hoaDon));
		// cập nhật lại thông tin về tiền
		TongPhuThu += thanhTien;
		lbTongPhuThuValue.setText(String.format("%,.0f VND", TongPhuThu + TongPhuThuTruocDo).replace(",", "."));
		capNhatGiaTriHoaDon(hoaDon);
	}

	private void apDungKhuyenMai(HoaDon hoaDon) {
		String maKM = cmbMaKhuyenMai.getSelectedItem().toString();
		if (maKM.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập mã khuyến mãi", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		DAO_KhuyenMai daoKM = new DAO_KhuyenMai();
		try {
			khuyenMaiApDung = daoKM.timKhuyenMaiTheoMa(maKM);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (khuyenMaiApDung == null) {
			JOptionPane.showMessageDialog(this, "Mã khuyến mãi không hợp lệ", "Thông báo", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (khuyenMaiApDung.getTrangThai().equals("0")) {
			JOptionPane.showMessageDialog(this, "Mã khuyến mãi không còn hiệu lực", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

//		if (hoaDon.getKhuyenMai() != null && !hoaDon.getKhuyenMai().getMaKhuyenMai().equalsIgnoreCase(maKM)) {
//			int option = JOptionPane.showConfirmDialog(this,
//					"Bạn đang sử dụng mã giảm giá. Có chắc muốn đổi qua mã giảm giá khác?", "Xác nhận gia hạn",
//					JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
//			if (option == JOptionPane.NO_OPTION) {
//				return;
//			}
//		}

		// Cập nhật lại hóa đơn
		hoaDon.setKhuyenMai(khuyenMaiApDung);
		hoaDon.setThanhTien(hoaDon.getThanhTien()); // Cộng thêm thuế

		boolean capNhat = false;
		try {
			capNhat = new DAO_HoaDon().capNhatHoaDon(hoaDon);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (capNhat == false) {
			JOptionPane.showMessageDialog(this, "Áp dụng khuyến mãi thất bại!", "Thông báo",
					JOptionPane.INFORMATION_MESSAGE);
			return;
		}
		// Hiển thị thông báo thành công
		JOptionPane.showMessageDialog(this,
				"Áp dụng khuyến mãi thành công!\nGiảm giá: " + khuyenMaiApDung.getGiamGia() + "%", "Thông báo",
				JOptionPane.INFORMATION_MESSAGE);

		// Cập nhật lại giao diện
		capNhatGiaTriHoaDon(hoaDon);
	}

	private void capNhatGiaTriHoaDon(HoaDon hoaDon) {
		// Cập nhật lại các giá trị tiền trên giao diện
		tongTienPhong_DichVuValue.setText(String.format("%,.0f VND", TongtienPhong + TongtienDichVu).replace(",", "."));

		double tienThue = (TongtienPhong + TongtienDichVu + TongPhuThu + TongPhuThuTruocDo) * 0.1
				+ (TongtienDichVu + TongtienDichVu) * 0.05;
		tongTienThueValue.setText(String.format("%,.0f VND", tienThue).replace(",", "."));

		String tiLeGiamGia = hoaDon.getKhuyenMai() != null
				? String.format(" (%,.0f", hoaDon.getKhuyenMai().getGiamGia()).replace(",", ".") + "%)"
				: "";
		tienGiamGiaLabel.setText("Tiền giảm giá " + tiLeGiamGia + ":");
		if (tiLeGiamGia.isBlank()) {
			tienGiamGiaValue.setText(String.format("%,.0f VND", TongTienGiamGia).replace(",", "."));
		} else {
			TongTienGiamGia = (TongtienPhong + TongtienDichVu) * hoaDon.getKhuyenMai().getGiamGia() / 100;
			tienGiamGiaValue.setText(String.format("%,.0f VND", TongTienGiamGia).replace(",", "."));
		}

		lbTongPhuThuValue.setText(String.format("%,.0f VND", TongPhuThu + TongPhuThuTruocDo).replace(",", "."));
		tongTienValue.setText(String.format("%,.0f VND", hoaDon.tinhThanhTien() + TongPhuThu * 1.1).replace(",", "."));
		tongTienTraValue.setText(String.format("%,.0f VND", hoaDon.getThanhTien() + TongPhuThu * 1.1 - tongTienDatCoc)
				.replace(",", "."));
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			HoaDon hd = null;
			try {
				hd = new DAO_HoaDon().getHoaDonTheoMa("HD110000012502001");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (hd == null) {
				JOptionPane.showMessageDialog(null, "Hóa đơn không tồn tại", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
				return;
			}
			List<PhuThu> dsPT = null;
			try {
				dsPT = new DAO_PhuThu().getPhuThuTheoHoaDon(hd.getMaHD());
				if (dsPT == null) {
					JOptionPane.showMessageDialog(null, "Phụ thu không tồn tại", "Thông báo",
							JOptionPane.INFORMATION_MESSAGE);
					return;
				}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			new PhieuThanhToanTruocDo2(hd, "12/05/2025 01:13", "12/05/2025 17:44", null).setVisible(true);
		});
	}
}