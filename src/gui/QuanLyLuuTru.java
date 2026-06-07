package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;

import dao.DAO_ChiTietComBo;
import dao.DAO_ChiTietDichVu;
import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDon;
import dao.DAO_NhanVien;
import dao.DAO_PhieuDatPhong;
import dao.DAO_PhuThu;
import entity.ChiTietComBo;
import entity.ChiTietDichVu;
import entity.ChiTietPhieuDatPhong;
import entity.HoaDon;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.PhuThu;
import overlayUI.DoiPhong;
import overlayUI.GiaHanPhong;
import overlayUI.InHoaDon;
import overlayUI.PhieuThanhToan;
import overlayUI.PhieuThanhToanSoSanh;
import overlayUI.PhieuThanhToanTruocDo2;
import overlayUI.TaoNhanVien;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.stream.Collectors;

public class QuanLyLuuTru extends JPanel {
	private static final long serialVersionUID = 9103144942467530604L;

	private DefaultTableModel tableModel;
	private JTable table;
	private JTextField searchField;
	private JComboBox<String> cbLoaiPhieu, cbTrangThai;
	private JDateChooser dateFrom, dateTo;
	private JButton btnLoc;
	private JButton btnRefresh; // thêm dòng này ở trên cùng
	private JComboBox<String> cbKieuLoc; // Thêm vào khai báo toàn cục
	private java.util.List<Object[]> originalData = new java.util.ArrayList<>();

	private JButton btnSearch;

	private JButton btnDoiPhong;

	private JButton btnGiaHan;

	private JButton btnCheckIn;

	private JButton btnCheckOut;

	private JButton btnThanhToan;

	private Object[] thongTinPhong;

	private PhieuThanhToan phieuThanhToan;

	public QuanLyLuuTru(NhanVien eNhanVien) {
		setLayout(new BorderLayout());
		setBackground(Color.WHITE);

		// ================= TOP =================
		JPanel topPanel = new JPanel(new GridBagLayout());
		topPanel.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 10, 5, 10);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// ===== Search =====
		gbc.gridy = 0;
		gbc.gridx = 0;
		gbc.gridwidth = 4;
		searchField = new JTextField("Tìm kiếm");
		searchField.setForeground(Color.GRAY);
		searchField.setPreferredSize(new Dimension(300, 30));
		topPanel.add(searchField, gbc);

		gbc.gridx = 4;
		gbc.gridwidth = 1;
		btnSearch = new JButton("🔍");
		btnSearch.setPreferredSize(new Dimension(60, 30));
		topPanel.add(btnSearch, gbc);

		gbc.gridx = 5;
		btnRefresh = new JButton("↻"); // gán vào biến toàn cục
		btnRefresh.setPreferredSize(new Dimension(60, 30));
		topPanel.add(btnRefresh, gbc);

		// ===== Bộ lọc =====
		gbc.gridy = 1;
		gbc.gridx = 0;
		topPanel.add(new JLabel("Loại khách:"), gbc);

		gbc.gridx = 1;
		cbLoaiPhieu = new JComboBox<>(new String[] { "Tất cả", "Phiếu khách đoàn", "Phiếu khách lẻ" });
		cbLoaiPhieu.setPreferredSize(new Dimension(130, 25));
		topPanel.add(cbLoaiPhieu, gbc);

		gbc.gridx = 2;
		topPanel.add(new JLabel("Trạng thái:"), gbc);

		gbc.gridx = 3;
		cbTrangThai = new JComboBox<>(new String[] { "Tất cả", "Đang đặt", "Check-in", "Check-out", "Đã hủy" });
		cbTrangThai.setPreferredSize(new Dimension(130, 25));
		topPanel.add(cbTrangThai, gbc);

		// ===== Ngày đến / Ngày đi =====
		gbc.gridy = 2;
		gbc.gridx = 0;
		topPanel.add(new JLabel("Ngày đến:"), gbc);

		gbc.gridx = 1;
		dateFrom = new JDateChooser(new Date());
		dateFrom.setPreferredSize(new Dimension(130, 25));
		topPanel.add(dateFrom, gbc);

		gbc.gridx = 2;
		topPanel.add(new JLabel("Ngày đi:"), gbc);

		gbc.gridx = 3;
		dateTo = new JDateChooser(new Date());
		dateTo.setPreferredSize(new Dimension(130, 25));
		topPanel.add(dateTo, gbc);
		dateTo.setMinSelectableDate(dateFrom.getDate()); // Thiết lập ban đầu

		gbc.gridx = 4;
		cbKieuLoc = new JComboBox<>(new String[] { "Cả 2", "Theo ngày đến", "Theo ngày đi" });
		cbKieuLoc.setPreferredSize(new Dimension(100, 25));
		topPanel.add(cbKieuLoc, gbc);

		gbc.gridx = 5;
		ImageIcon iconLoc = new ImageIcon("img//filter den.png");
		Image scaledImage = iconLoc.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
		btnLoc = new JButton(new ImageIcon(scaledImage));
		btnLoc.setPreferredSize(new Dimension(100, 25));
		btnLoc.setToolTipText("Lọc");
		topPanel.add(btnLoc, gbc);

		add(topPanel, BorderLayout.NORTH);

		// ================= CENTER =================
		String[] columnNames = { "STT", "Mã phiếu", "Loại phiếu", "Tên Khách", "Tên phòng", "Số người đang ở",
				"Trạng thái", "Ngày đến", "Ngày đi", "Tiền đặt cọc" };

		tableModel = new DefaultTableModel(columnNames, 20) {
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};

		table = new JTable(tableModel);
		table.setRowHeight(35);
		table.setFont(new Font("Arial", Font.PLAIN, 13));
		table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
		table.getTableHeader().setBackground(Color.BLACK);
		table.getTableHeader().setForeground(Color.WHITE);
		table.getTableHeader().setReorderingAllowed(false);
		table.setCellSelectionEnabled(true);
		table.setRowSelectionAllowed(true);
		table.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		table.getColumnModel().getColumn(0).setPreferredWidth(30);

		JScrollPane scrollPane = new JScrollPane(table, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
		add(scrollPane, BorderLayout.CENTER);

		// ================= BOTTOM =================

		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
		bottomPanel.setBackground(Color.WHITE);
		btnDoiPhong = new JButton("Đổi phòng");
		btnGiaHan = new JButton("Gia hạn phòng");
		btnCheckIn = new JButton("Check-in");
		btnCheckOut = new JButton("Check-out");
		btnThanhToan = new JButton("Thanh toán");

		JButton[] buttons = { btnDoiPhong, btnGiaHan, btnCheckIn, btnCheckOut, btnThanhToan };
		for (JButton btn : buttons) {
			Dimension size = btn.getPreferredSize();
			btn.setPreferredSize(new Dimension(size.width + 20, 40));
			btn.setBackground(new Color(40, 60, 80));
			btn.setFont(new Font("Arial", Font.BOLD, 13));
			btn.setForeground(Color.WHITE);
			btn.setFocusPainted(false);
			bottomPanel.add(btn);
		}
		add(bottomPanel, BorderLayout.SOUTH);

		// ===== Add Listeners =====
		addEventListeners(eNhanVien);

		// ===== Load dữ liệu ban đầu =====
		loadDataToTable();

	}

	// các hàm listener
	private void addEventListeners(NhanVien eNhanVien) {
		searchField.addFocusListener(new FocusAdapter() {
			public void focusGained(FocusEvent e) {
				if (searchField.getText().equals("Tìm kiếm")) {
					searchField.setText("");
					searchField.setForeground(Color.BLACK);
				}
			}

			public void focusLost(FocusEvent e) {
				if (searchField.getText().isEmpty()) {
					searchField.setText("Tìm kiếm");
					searchField.setForeground(Color.GRAY);
				}
			}
		});

		dateFrom.getDateEditor().addPropertyChangeListener(e -> {
			if ("date".equals(e.getPropertyName())) {
				Date fromDate = dateFrom.getDate();
				if (fromDate != null) {
					dateTo.setMinSelectableDate(fromDate); // Cập nhật giới hạn tối thiểu
					Date toDate = dateTo.getDate();
					if (toDate == null || toDate.before(fromDate)) {
						dateTo.setDate(fromDate); // Đảm bảo ngày đi không nhỏ hơn ngày đến
					}
				}
			}
		});

		table.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				handleTableClick();
			}
		});

		// Sự kiện double click vào table
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				// Chỉ xử lý khi là double click (click count = 2)
				if (e.getClickCount() == 2) {
					int row = table.rowAtPoint(e.getPoint());
					if (row >= 0) {
						String maPhieuDatPhong = table.getValueAt(row, 1).toString(); // Lấy mã phiếu từ cột thứ 2
						showRoomDetails(maPhieuDatPhong);
					}
				}
			}
		});

		btnLoc.addActionListener(e -> handleFilter());
		btnRefresh.addActionListener(e -> refreshData());
		btnSearch.addActionListener(e -> handleSearch());

		btnCheckIn.addActionListener(e -> xuLyCheck_in(eNhanVien));
		//
		btnDoiPhong.addActionListener(e -> {
			String maPhieuDatPhong = handleTableClick();
			if (maPhieuDatPhong == null || maPhieuDatPhong.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu đặt phòng");
				return;
			}
			PhieuDatPhong pdp = null;
			try {
				pdp = new DAO_PhieuDatPhong().timPhieuDatPhongTheoMa(maPhieuDatPhong);
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			if (pdp != null) {
				new DoiPhong(pdp, thongTinPhong[5].toString(), thongTinPhong[6].toString());
			} else {
				JOptionPane.showMessageDialog(null, "Lỗi khi lấy thông tin phiếu");
			}
		});

		btnGiaHan.addActionListener(e -> {
			xuLyGiaHanPhong();
			loadDataToTable();
		});
		btnCheckOut.addActionListener(e -> xuLyCheck_out());
		btnThanhToan.addActionListener(e -> {
			String maPhieuDatPhong = handleTableClick();
			if (maPhieuDatPhong == null || maPhieuDatPhong.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu đặt phòng");
				return;
			}
			HoaDon hd = null;
			try {
				hd = new DAO_HoaDon().getHoaDonTheoMaPhieuDatPhong(maPhieuDatPhong);
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			if (hd == null) {
				JOptionPane.showMessageDialog(null, "Hóa đơn chưa được tạo nên không thể tiếp tục!");
				return;
			}
			if (hd.getTrangThai().equals("1")) {
				int luaChon = JOptionPane.showConfirmDialog(null,
						"Hóa đơn đã được thanh toán. Bạn có muốn thanh toán lại hay không?", "Xác nhận",
						JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

				if (luaChon == JOptionPane.YES_OPTION) {
					new PhieuThanhToan(hd, thongTinPhong[5].toString(), thongTinPhong[6].toString()).setVisible(true);
					return; // người dùng chọn No
				} else {
					return;
				}
			}
			new PhieuThanhToan(hd, thongTinPhong[5].toString(), thongTinPhong[6].toString()).setVisible(true);
		});
	}

	private void xuLyCheck_in(NhanVien eNhanVien) {
		String maPhieuDatPhong = handleTableClick();
		if (maPhieuDatPhong == null || maPhieuDatPhong.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu đặt phòng");
			return;
		}

		// Giả sử ngayHienTai là LocalDateTime hoặc LocalDate
		LocalDate ngayHienTaiDate = LocalDate.now(); // Chỉ lấy phần ngày

		// Chuyển thongTinPhong[5] và [6] từ String sang LocalDate
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		LocalDate ngayDenDate = LocalDate.parse(thongTinPhong[5].toString(), dateFormatter);
		LocalDate ngayDiDate = LocalDate.parse(thongTinPhong[6].toString(), dateFormatter);

		// So sánh ngày
		if (ngayDenDate.isAfter(ngayHienTaiDate)) {
			int option = JOptionPane.showConfirmDialog(this,
					"Chưa đến thời gian check-in. Bạn có chắc muốn check-in sớm?", "Xác nhận hủy",
					JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
			if (option == JOptionPane.NO_OPTION) {
				JOptionPane.showMessageDialog(null, "Check-out thất bại do chưa tới thời gian check-out");
				return;
			}
		}

		if (ngayHienTaiDate.isAfter(ngayDiDate)) {
			JOptionPane.showMessageDialog(null, "Không thể check-in do đã quá hạn");
			return;
		}

		try {
			// Khởi tạo các DAO cần thiết
			DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
			DAO_ChiTietPhieuDatPhong chiTietDAO = new DAO_ChiTietPhieuDatPhong();
			DAO_HoaDon hoaDonDAO = new DAO_HoaDon();
			DAO_NhanVien nhanVienDAO = new DAO_NhanVien();

			// Lấy thông tin phiếu
			PhieuDatPhong phieuDatPhong = phieuDAO.timPhieuDatPhongTheoMa(maPhieuDatPhong);
			if (phieuDatPhong == null) {
				JOptionPane.showMessageDialog(null, "Không tìm thấy phiếu đặt phòng");
				return;
			}

			// Kiểm tra trạng thái hiện tại
			if ("1".equals(phieuDatPhong.getTrangThai())) {
				JOptionPane.showMessageDialog(null, "Phiếu đã được check-in trước đó");
				return;
			}

			// Cập nhật trạng thái
			phieuDatPhong.setTrangThai("1"); // 1 = Check-in
			boolean capNhatPhieu = phieuDAO.capNhatPhieuDatPhong(phieuDatPhong);

			if (!capNhatPhieu) {
				JOptionPane.showMessageDialog(null, "Check-in thất bại khi cập nhật phiếu");
				return;
			}

			// Cập nhật ngày đến cho các chi tiết
			LocalDateTime ngayDen = LocalDateTime.now();
			List<ChiTietPhieuDatPhong> dsChiTietPhieu = chiTietDAO.getChiTietTheoPhieuDatPhong(maPhieuDatPhong);

			for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhieu) {
				chiTiet.setNgayDen(ngayDen);
				if (!chiTietDAO.capNhatChiTietPhieuDatPhong(chiTiet)) {
					JOptionPane.showMessageDialog(null, "Check-in thất bại khi cập nhật chi tiết");
					return;
				}
			}
			HoaDon hoaDon = null;
			hoaDon = new DAO_HoaDon().getHoaDonTheoMaPhieuDatPhong(maPhieuDatPhong);
			if (hoaDon != null) {
				JOptionPane.showMessageDialog(null, "Check-in thành công!");
				loadDataToTable(); // Cập nhật lại giao diện
				return;
			}
			// TẠO HÓA ĐƠN SAU KHI CHECK-IN THÀNH CÔNG NẾU CHƯA CÓ HÓA ĐƠN
			try {

				// Tạo hóa đơn mới
				hoaDon = new HoaDon();

				// Tạo mã hóa đơn tự động
				String maHD = hoaDonDAO.generateMaHD(eNhanVien);
				hoaDon.setMaHD(maHD);

				// Thiết lập thông tin hóa đơn
				hoaDon.setNgayLapHoaDon(LocalDateTime.now());
				hoaDon.setNhanVien(eNhanVien);
				hoaDon.setKhachHang(phieuDatPhong.getKhachHang());
				hoaDon.setPhieuDatPhong(phieuDatPhong);
				hoaDon.setThueVAT(10); // 10% VAT
				hoaDon.setThueDichVu(5); // 5% phí dịch vụ
				hoaDon.setTrangThai("0");

				// Tính toán thành tiền (giả sử đã có phương thức tính)
				hoaDon.setThanhTien(hoaDon.getThanhTien());

				// Thêm hóa đơn vào CSDL
				boolean themHoaDonThanhCong = hoaDonDAO.themHoaDon(hoaDon);

				if (themHoaDonThanhCong) {
					JOptionPane.showMessageDialog(null, "Check-in thành công! Đã tạo hóa đơn " + maHD);
				} else {
					JOptionPane.showMessageDialog(null, "Check-in thành công nhưng tạo hóa đơn thất bại");
				}
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(null, "Check-in thành công nhưng lỗi khi tạo hóa đơn: " + e.getMessage());
			}
			loadDataToTable(); // Cập nhật lại giao diện

		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi hệ thống: " + e.getMessage());
		}
	}

	private void xuLyGiaHanPhong() {
		if (handleTableClick() != null) {
			boolean result = GiaHanPhong.showGUI(handleTableClick());
			if (result) {
				loadDataToTable();
			}
		} else {
			JOptionPane.showMessageDialog(null, "Hãy chọn phiếu để gia hạn!");
		}
	}

	private void xuLyCheck_out() {
		String maPhieuDatPhong = handleTableClick();
		if (maPhieuDatPhong == null || maPhieuDatPhong.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn phiếu đặt phòng");
			return;
		}

		HoaDon hoaDon = null;
		try {
			hoaDon = new DAO_HoaDon().getHoaDonTheoMaPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Giả sử ngayHienTai là LocalDateTime hoặc LocalDate
		LocalDate ngayHienTaiDate = LocalDate.now(); // Chỉ lấy phần ngày

		// Chuyển thongTinPhong[5] và [6] từ String sang LocalDate
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		LocalDate ngayDenDate = LocalDate.parse(thongTinPhong[5].toString(), dateFormatter);
		LocalDate ngayDiDate = LocalDate.parse(thongTinPhong[6].toString(), dateFormatter);

		// So sánh ngày
		if (ngayDiDate.isAfter(ngayHienTaiDate)) {
			int option = JOptionPane.showConfirmDialog(this,
					"Chưa đến thời gian check-out. Bạn có chắc muốn check-out sớm?", "Xác nhận check-out",
					JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
			if (option == JOptionPane.NO_OPTION) {
				JOptionPane.showMessageDialog(null, "Check-out thất bại do chưa tới thời gian check-out");
				return;
			}
		}

		if (ngayHienTaiDate.isAfter(ngayDiDate)) {
			JOptionPane.showMessageDialog(null, "Không thể check-out do đã quá hạn hãy gia hạng phòng rồi check-out");
			return;
		}

		try {
			// Khởi tạo các DAO cần thiết
			DAO_PhieuDatPhong phieuDAO = new DAO_PhieuDatPhong();
			DAO_ChiTietPhieuDatPhong chiTietDAO = new DAO_ChiTietPhieuDatPhong();
			DAO_HoaDon hoaDonDAO = new DAO_HoaDon();
			DAO_NhanVien nhanVienDAO = new DAO_NhanVien();

			// Lấy thông tin phiếu
			PhieuDatPhong phieuDatPhong = phieuDAO.timPhieuDatPhongTheoMa(maPhieuDatPhong);
			if (phieuDatPhong == null) {
				JOptionPane.showMessageDialog(null, "Không tìm thấy phiếu đặt phòng");
				return;
			}

			// Kiểm tra trạng thái hiện tại
			if ("2".equals(phieuDatPhong.getTrangThai())) {
				JOptionPane.showMessageDialog(null, "Phiếu đã được check-out trước đó");
				return;
			}

			// Cập nhật trạng thái
			phieuDatPhong.setTrangThai("2"); // 1 = Check-in

			// Cập nhật ngày đến cho các chi tiết
			LocalDateTime ngayDi = LocalDateTime.now();
			List<ChiTietPhieuDatPhong> dsChiTietPhieu = chiTietDAO.getChiTietTheoPhieuDatPhong(maPhieuDatPhong);

			String ngayDiHienTai = ngayDi.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

			// LoadHoaDon nếu hoaDon Thay Đổi không thì cập nhật lại csdl
			if (!dsChiTietPhieu.getLast().getNgayDi().toLocalDate().isEqual(ngayDi.toLocalDate())) {
				for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhieu) {
					chiTiet.setNgayDi(ngayDi);
				}
				new PhieuThanhToanSoSanh(hoaDon, thongTinPhong[5].toString(), thongTinPhong[6].toString(),
						dsChiTietPhieu, QuanLyLuuTru.this);
				return;
			} else {
				HoaDon hd = new DAO_HoaDon().getHoaDonTheoMaPhieuDatPhong(maPhieuDatPhong);
				if (!hd.getTrangThai().equals("1") || LocalDateTime.now().isAfter(ngayDiDate.atTime(12, 00))) {
					if (LocalDateTime.now().isAfter(ngayDiDate.atTime(12, 00)) && hd.getTrangThai().equals("1")) {
						int option = JOptionPane.showConfirmDialog(this,
								"Có thể thêm phụ thu check-out trễ. Bạn có muốn thêm không?", "Xác nhận thêm",
								JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
						if (option != JOptionPane.YES_OPTION) {
							// Hiển thị tùy chọn in hóa đơn
							int printOption = JOptionPane.showConfirmDialog(this, "Bạn có muốn in hóa đơn không?",
									"In hóa đơn", JOptionPane.YES_NO_OPTION);
							if (printOption == JOptionPane.YES_OPTION) {
								new InHoaDon(hoaDon).setVisible(true);
							}

						}
					} else if (hd.getTrangThai().equals("0")) {
						int option = JOptionPane.showConfirmDialog(this,
								"Hóa Đơn chưa được thanh toán. Hãy thanh toán hóa đơn!", "Xác nhận thêm",
								JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
						if (option != JOptionPane.YES_OPTION) {
							JOptionPane.showMessageDialog(null, "Đã hủy check-out!");
							return;
						}
					}
					phieuThanhToan = new PhieuThanhToan(hd, thongTinPhong[5].toString(), ngayDiHienTai);
					phieuThanhToan.setVisible(true);
					phieuThanhToan.xacNhanButton.addActionListener(e -> {
						boolean capNhatPhieu = false;
						try {
							capNhatPhieu = phieuDAO.capNhatPhieuDatPhong(phieuDatPhong);
							for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhieu) {
								if (!chiTietDAO.capNhatChiTietPhieuDatPhong(chiTiet)) {
									JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật chi tiết");
									return;
								}
							}
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						if (!capNhatPhieu) {
							JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật phiếu");
							return;
						} else {
							loadDataToTable();
							JOptionPane.showMessageDialog(null, "Check-out Thành Công");
						}
					});

				} else {
					boolean capNhatPhieu = phieuDAO.capNhatPhieuDatPhong(phieuDatPhong);
					if (!capNhatPhieu) {
						JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật phiếu");
						return;
					}

					for (ChiTietPhieuDatPhong chiTiet : dsChiTietPhieu) {
						if (!chiTietDAO.capNhatChiTietPhieuDatPhong(chiTiet)) {
							JOptionPane.showMessageDialog(null, "Check-out thất bại khi cập nhật chi tiết");
							return;
						}
					}
					loadDataToTable();
					JOptionPane.showMessageDialog(null, "Check-out Thành Công");
					// Hiển thị tùy chọn in hóa đơn
					int printOption = JOptionPane.showConfirmDialog(this, "Bạn có muốn in hóa đơn không?", "In hóa đơn",
							JOptionPane.YES_NO_OPTION);
					if (printOption == JOptionPane.YES_OPTION) {
						new InHoaDon(hoaDon).setVisible(true);
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi hệ thống: " + e.getMessage());
		}
	}

	private String handleTableClick() {
		int row = table.getSelectedRow();
		String maPhieuDatPhong = null;
		if (row != -1) {
			maPhieuDatPhong = table.getValueAt(row, 1).toString();
			Object loaiPhieu = table.getValueAt(row, 2);
			Object tenKhach = table.getValueAt(row, 3);
			Object tenPhong = table.getValueAt(row, 4);
			int soNguoiO = (int) table.getValueAt(row, 5);
			String trangThaiPhieu = table.getValueAt(row, 6).toString();
			Object NgayDen = table.getValueAt(row, 7);
			Object NgayDi = table.getValueAt(row, 8);

			Object[] thongTinPhongTrenTable = { maPhieuDatPhong, loaiPhieu, tenKhach, tenPhong, trangThaiPhieu, NgayDen,
					NgayDi };
			thongTinPhong = thongTinPhongTrenTable;

			if (trangThaiPhieu.contains("Đã đặt")) {
				btnDoiPhong.setEnabled(false);
				btnGiaHan.setEnabled(false);
				btnCheckOut.setEnabled(false);
				btnCheckIn.setEnabled(true);
				btnThanhToan.setEnabled(true);
			}
			if (trangThaiPhieu.contains("Check-in")) {
				btnCheckIn.setEnabled(false);
				btnDoiPhong.setEnabled(true);
				btnGiaHan.setEnabled(true);
				btnThanhToan.setEnabled(true);
				btnCheckOut.setEnabled(true);
			}
			if (trangThaiPhieu.contains("Check-out") || trangThaiPhieu.contains("Đã hủy")) {
				btnThanhToan.setEnabled(false);
				btnCheckIn.setEnabled(false);
				btnGiaHan.setEnabled(false);
				btnDoiPhong.setEnabled(false);
				btnCheckOut.setEnabled(false);
			}
		} else {
			return null;
		}
		if (thongTinPhong[0].toString() != null) {
			return thongTinPhong[0].toString();
		}
		return null;
	}

	private void handleFilter() {
		String locLoaiPhieu = cbLoaiPhieu.getSelectedItem().toString();
		String trangThai = cbTrangThai.getSelectedItem().toString();
		String kieuLoc = cbKieuLoc.getSelectedItem().toString();

		Date ngayDenFilter = dateFrom.getDate();
		Date ngayDiFilter = dateTo.getDate();

		tableModel.setRowCount(0); // clear bảng hiện tại

		for (Object[] row : originalData) {
			String loaiPhieu = row[2].toString();
			String trangThaiRow = row[6].toString();
			String strNgayDen = row[7].toString();
			String strNgayDi = row[8].toString();

			boolean match = false;

			try {
				java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
				sdf.setTimeZone(TimeZone.getTimeZone("GMT+7"));

				Date ngayDenRow = sdf.parse(strNgayDen);
				Date ngayDiRow = sdf.parse(strNgayDi);

				// Làm tương tự với ngày lọc (lọc bỏ giờ)
				Date ngayDenFilterOnlyDate = sdf.parse(sdf.format(ngayDenFilter));
				Date ngayDiFilterOnlyDate = sdf.parse(sdf.format(ngayDiFilter));

				boolean loaiPhieuMatch = locLoaiPhieu.equals("Tất cả") || loaiPhieu.equalsIgnoreCase(locLoaiPhieu);
				boolean trangThaiMatch = trangThai.equals("Tất cả") || trangThaiRow.equalsIgnoreCase(trangThai);

				// Lọc ngày tùy theo kiểu lọc
				boolean ngayDenMatch = true;
				boolean ngayDiMatch = true;

				if (kieuLoc.equals("Cả 2")) {
					ngayDenMatch = ngayDenFilter == null || !ngayDenRow.before(ngayDenFilterOnlyDate);
					ngayDiMatch = ngayDiFilter == null || !ngayDiRow.after(ngayDiFilterOnlyDate);
				} else if (kieuLoc.equals("Theo ngày đến")) {
					ngayDenMatch = ngayDenFilter == null || ngayDenRow.equals(ngayDenFilterOnlyDate);
					ngayDiMatch = true;
				} else if (kieuLoc.equals("Theo ngày đi")) {
					ngayDenMatch = true;
					ngayDiMatch = ngayDiFilter == null || ngayDiRow.equals(ngayDiFilterOnlyDate);
				}

				if (loaiPhieuMatch && trangThaiMatch && ngayDenMatch && ngayDiMatch) {
					match = true;
				}

			} catch (Exception ex) {
				ex.printStackTrace();
			}

			if (match) {
				tableModel.addRow(row);
			}
		}
	}

	private void handleSearch() {
		String searchText = searchField.getText().toLowerCase();
		tableModel.setRowCount(0); // clear bảng hiện tại

		for (Object[] row : originalData) {
			String maPhieu = row[1].toString().toLowerCase();
			String tenKhach = row[3].toString().toLowerCase();
			String tenPhong = row[4].toString().toLowerCase();

			if (maPhieu.contains(searchText) || tenKhach.contains(searchText) || tenPhong.contains(searchText)) {
				tableModel.addRow(row);
			}
		}
	}

	public void loadDataToTable() {
		tableModel.setRowCount(0);
		originalData.clear(); // reset trước khi thêm mới

		try {
			// Lấy danh sách phiếu đặt phòng từ DAO
			DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
			java.util.List<PhieuDatPhong> dsPhieuDatPhong = phieuDatPhongDAO.getTatCaPhieuDatPhong();

			// Duyệt qua từng phiếu đặt phòng
			for (int i = 0; i < dsPhieuDatPhong.size(); i++) {
				PhieuDatPhong phieu = dsPhieuDatPhong.get(i);

				// Lấy chi tiết phiếu đặt phòng
				DAO_ChiTietPhieuDatPhong chiTietDAO = new DAO_ChiTietPhieuDatPhong();
				java.util.List<ChiTietPhieuDatPhong> dsChiTiet = chiTietDAO
						.getChiTietTheoPhieuDatPhong(phieu.getMaPhieuDatPhong());

				if (dsChiTiet.isEmpty()) {
					continue; // Bỏ qua nếu không có chi tiết
				}

				// Xác định loại phiếu
				String loaiPhieu = (dsChiTiet.size() > 1) ? "Phiếu khách đoàn" : "Phiếu khách lẻ";

				// Tính tổng số người ở
				int tongNguoiO = phieu.getSoNguoiLon() + phieu.getSoTreEm();

				// Lấy danh sách tên phòng
				String danhSachPhong = dsChiTiet.stream().map(ct -> ct.getPhong().getTenPhong())
						.collect(Collectors.joining(", "));

				// Kiểm tra xem có 2 chi tiết có cùng ngày đến và đi không
				LocalDateTime commonNgayDen = null;
				LocalDateTime commonNgayDi = null;
				boolean foundCommonDates = false;

				// Tìm cặp ngày đến/đi giống nhau
				outerloop: for (int j = 0; j < dsChiTiet.size(); j++) {
					for (int k = j + 1; k < dsChiTiet.size(); k++) {
						ChiTietPhieuDatPhong ct1 = dsChiTiet.get(j);
						ChiTietPhieuDatPhong ct2 = dsChiTiet.get(k);

						if (ct1.getNgayDen().equals(ct2.getNgayDen()) && ct1.getNgayDi().equals(ct2.getNgayDi())) {
							commonNgayDen = ct1.getNgayDen();
							commonNgayDi = ct1.getNgayDi();
							foundCommonDates = true;
							break outerloop;
						}
					}
				}

				// Xác định ngày đến và ngày đi
				LocalDateTime ngayDen;
				LocalDateTime ngayDi;

				if (foundCommonDates) {
					// Nếu tìm thấy 2 chi tiết có cùng ngày đến/đi
					ngayDen = commonNgayDen;
					ngayDi = commonNgayDi;
				} else {
					// Ngược lại lấy min ngày đến và max ngày đi
					ngayDen = dsChiTiet.stream().map(ChiTietPhieuDatPhong::getNgayDen).min(LocalDateTime::compareTo)
							.orElse(dsChiTiet.get(0).getNgayDen());

					ngayDi = dsChiTiet.stream().map(ChiTietPhieuDatPhong::getNgayDi).max(LocalDateTime::compareTo)
							.orElse(dsChiTiet.get(0).getNgayDi());
				}

				String strNgayDen = ngayDen.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
				String strNgayDi = ngayDi.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

				// Tính tổng tiền đặt cọc
				double tongTienCoc = dsChiTiet.stream().mapToDouble(ChiTietPhieuDatPhong::getTienDatCoc).sum();

				// Tạo dòng dữ liệu
				Object[] row = new Object[] { (i + 1), // STT
						phieu.getMaPhieuDatPhong(), // Mã phiếu
						loaiPhieu, // Loại phiếu
						phieu.getKhachHang().getTenKhachHang(), // Tên khách
						danhSachPhong, // Danh sách phòng
						tongNguoiO, // Tổng số người ở
						phieu.getTrangThaiAsString(), // Trạng thái
						strNgayDen, // Ngày đến
						strNgayDi, // Ngày đi
						String.format("%,.0f VND", tongTienCoc) // Tổng tiền đặt cọc
				};

				originalData.add(row);
				tableModel.addRow(row);
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu từ cơ sở dữ liệu: " + ex.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void refreshData() {
		// enable tất cả button
		btnThanhToan.setEnabled(true);
		btnCheckIn.setEnabled(true);
		btnGiaHan.setEnabled(true);
		btnDoiPhong.setEnabled(true);
		btnCheckOut.setEnabled(true);
		// Reset bộ lọc về mặc định
		searchField.setText("Tìm kiếm");
		searchField.setForeground(Color.GRAY);
		cbLoaiPhieu.setSelectedIndex(0);
		cbTrangThai.setSelectedIndex(0);
		dateFrom.setDate(new Date());
		dateTo.setDate(new Date());
		dateTo.setMinSelectableDate(dateFrom.getDate());
		cbKieuLoc.setSelectedIndex(0);
		// Tải lại dữ liệu vào bảng
		loadDataToTable();
	}

	// Hàm hiển thị thông tin chi tiết phòng
	private void showRoomDetails(String maPhieuDatPhong) {
		try {
			// Lấy thông tin phiếu đặt phòng
			DAO_PhieuDatPhong phieuDatPhongDAO = new DAO_PhieuDatPhong();
			PhieuDatPhong phieu = phieuDatPhongDAO.timPhieuDatPhongTheoMa(maPhieuDatPhong);

			// Lấy chi tiết phiếu đặt phòng
			DAO_ChiTietPhieuDatPhong chiTietDAO = new DAO_ChiTietPhieuDatPhong();
			List<ChiTietPhieuDatPhong> dsChiTiet = chiTietDAO.getChiTietTheoPhieuDatPhong(maPhieuDatPhong);

			HoaDon hd = new DAO_HoaDon().getHoaDonTheoMaPhieuDatPhong(maPhieuDatPhong);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
			if (dsChiTiet.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Không tìm thấy thông tin phòng", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
				return;
			}

			// Tạo dialog hiển thị thông tin
			JDialog dialog = new JDialog();
			dialog.setTitle("Chi tiết thông tin phòng - Phiếu " + maPhieuDatPhong);
			dialog.setSize(800, 600);
			dialog.setLocationRelativeTo(this);
			dialog.setLayout(new BorderLayout());

			// Panel chứa thông tin chung
			JPanel infoPanel = new JPanel(new GridLayout(0, 2, 10, 10));
			infoPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

			// Thêm thông tin khách hàng
			infoPanel.add(new JLabel("Tên khách hàng:"));
			infoPanel.add(new JLabel(phieu.getKhachHang().getTenKhachHang()));

			infoPanel.add(new JLabel("Ngày đặt phòng:"));
			infoPanel.add(new JLabel(phieu.getNgayDat().format(formatter)));

			infoPanel.add(new JLabel("Trạng thái:"));
			infoPanel.add(new JLabel(phieu.getTrangThaiAsString()));

			dialog.add(infoPanel, BorderLayout.NORTH);

			// TabbedPane cho các phòng
			JTabbedPane tabbedPane = new JTabbedPane();

			for (ChiTietPhieuDatPhong chiTiet : dsChiTiet) {
				JPanel roomPanel = new JPanel(new BorderLayout());
				roomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

				// Thông tin cơ bản của phòng
				JPanel basicInfoPanel = new JPanel(new GridLayout(0, 2, 5, 5));
				basicInfoPanel.add(new JLabel("Tên phòng:"));
				basicInfoPanel.add(new JLabel(chiTiet.getPhong().getTenPhong()));

				basicInfoPanel.add(new JLabel("Loại phòng:"));
				basicInfoPanel.add(new JLabel(chiTiet.getPhong().getLoaiPhong().getTenLoaiPhong()));

				basicInfoPanel.add(new JLabel("Giá phòng:"));
				basicInfoPanel.add(
						new JLabel(String.format("%,.0f VND/đêm", chiTiet.getPhong().getLoaiPhong().getGiaPhong())));

				basicInfoPanel.add(new JLabel("Ngày đến:"));
				basicInfoPanel
						.add(new JLabel(chiTiet.getNgayDen().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));

				basicInfoPanel.add(new JLabel("Ngày đi:"));
				basicInfoPanel
						.add(new JLabel(chiTiet.getNgayDi().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));

				basicInfoPanel.add(new JLabel("Tiền phòng: "));
				basicInfoPanel.add(new JLabel(String.format("%,.0f VND",
						chiTiet.getPhong().getLoaiPhong().getGiaPhong() * chiTiet.tinhDemO())));

				basicInfoPanel.add(new JLabel("Mô tả: "));
				basicInfoPanel.add(new JLabel(String.format("%s", chiTiet.getMoTa())));

				basicInfoPanel.add(new JLabel("Trạng thái thanh toán: "));
				String tranhThaiThanhToan = "Chưa thanh toán";
				if(hd == null) {
					tranhThaiThanhToan = "Chưa thanh toán";
				}else if( hd.getTrangThai().equals("1")) {
					tranhThaiThanhToan = "Đã thanh toán";
				}
				basicInfoPanel.add(new JLabel(
						String.format("%s", tranhThaiThanhToan)));

				roomPanel.add(basicInfoPanel, BorderLayout.NORTH);

				// Thông tin dịch vụ
				DAO_ChiTietDichVu dichVuDAO = new DAO_ChiTietDichVu();
				List<ChiTietDichVu> dsDichVu = dichVuDAO.getChiTietDichVuTheoMaPhong(chiTiet.getPhong().getMaPhong(),
						maPhieuDatPhong);
				List<ChiTietComBo> dsComboDichVu = new DAO_ChiTietComBo().getChiTietComboTheoMaPhieu(maPhieuDatPhong);

				if (!dsDichVu.isEmpty() || !dsComboDichVu.isEmpty()) {
					String[] dichVuColumns = { "Tên dịch vụ", "Số lượng", "Giá", "Ngày hết hạn" };
					DefaultTableModel dichVuModel = new DefaultTableModel(dichVuColumns, 0);

					double tongTienDichVu = 0;
					
					
					if (!dsDichVu.isEmpty()) {
						for (ChiTietDichVu dv : dsDichVu) {
							double gia = dv.getDichVu().getGiaDichVu();
							int soLuong = dv.getSoLuong();
							tongTienDichVu += gia * soLuong;

							dichVuModel.addRow(new Object[] { dv.getDichVu().getTenDichVu(), soLuong,
									String.format("%,.0f VND", gia),
									dv.getNgayDat().format(formatter) });
						}
					}

					if (!dsComboDichVu.isEmpty()) {
						for (ChiTietComBo ctcb : dsComboDichVu) {
							double gia = ctcb.getComBoDichVu().getGiaTien();
							int soLuong = ctcb.getSoLuong();
							tongTienDichVu += gia * soLuong;
							String ngayDat = "";
							if(ctcb.getNgayDat() != null) {
								ngayDat = ctcb.getNgayDat().format(formatter);
							}else {
								 ngayDat = "không xác định";
							}

							dichVuModel.addRow(new Object[] { ctcb.getComBoDichVu().getTenComBo(), soLuong,
									String.format("%,.0f VND", gia),
									ngayDat });
						}
					}

					JTable dichVuTable = new JTable(dichVuModel);
					JScrollPane scrollPane = new JScrollPane(dichVuTable);
					scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách dịch vụ"));

					// Panel chứa bảng + tổng tiền
					JPanel dichVuPanel = new JPanel(new BorderLayout());
					dichVuPanel.add(scrollPane, BorderLayout.CENTER);

					JLabel lblTongTienDichVu = new JLabel(
							"Tổng tiền dịch vụ: " + String.format("%,.0f VND", tongTienDichVu));
					lblTongTienDichVu.setHorizontalAlignment(SwingConstants.RIGHT);
					lblTongTienDichVu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
					dichVuPanel.add(lblTongTienDichVu, BorderLayout.SOUTH);

					roomPanel.add(dichVuPanel, BorderLayout.CENTER);
				} else {
					roomPanel.add(new JLabel("Không có dịch vụ nào được đặt cho phòng này", JLabel.CENTER),
							BorderLayout.CENTER);
				}

				tabbedPane.addTab(chiTiet.getPhong().getTenPhong(), roomPanel);
			}

			dialog.add(tabbedPane, BorderLayout.CENTER);

			// Nút đóng
			JButton closeButton = new JButton("Đóng");
			closeButton.addActionListener(e -> dialog.dispose());
			JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
			buttonPanel.add(closeButton);
			dialog.add(buttonPanel, BorderLayout.SOUTH);

			dialog.setVisible(true);

		} catch (SQLException ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lấy thông tin phòng: " + ex.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}
}
