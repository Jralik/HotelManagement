package overlayUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDon;
import dao.DAO_PhieuDatPhong;
import dao.DAO_Phong;
import dao.DAO_PhuThu;
import entity.ChiTietPhieuDatPhong;
import entity.HoaDon;
import entity.PhieuDatPhong;
import entity.Phong;
import entity.PhuThu;

public class DoiPhong extends JFrame {

	private JTextField txtNewRoom, txtNewType, txtNewPrice, txtNewDeposit, txtAdditionalFee;
	private JTable roomTable;
	private JComboBox<String> roomTypeComboBox;

	private LocalDateTime ngayDen_time;
	private LocalDateTime ngayTra_time;
	private DefaultTableModel model;
	private ArrayList<Phong> phongTrong;
	private List<ChiTietPhieuDatPhong> dsPhong;
	private JComboBox cbCurrentRoom;
	private JTextField txtNgayDi;
	private JTextField txtNgayDen;
	private JTextField txtLoaiPhong;
	private JTextField txtGiaPhong;
	private JTextField txtSoNguoi;
	private JTextField txtTienCoc;
	private JTextField txtMoTa;

	public DoiPhong(PhieuDatPhong phieuDatPhong, String ngayDen, String ngayDi) {

		setTitle("Đổi phòng");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(950, 650);
		setLocationRelativeTo(null);

		// FORMAT NGÀY GIỜ
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		// PARSE ngày đến và ngày trả
		ngayDen_time = LocalDateTime.parse(ngayDen, formatter);
		ngayDen_time.withHour(0).withMinute(0);
		ngayTra_time = LocalDateTime.parse(ngayDi, formatter);
		ngayTra_time.withHour(23).withMinute(59);

		JPanel mainPanel = new JPanel(null);
		mainPanel.setBackground(new Color(224, 220, 220));

		// Tiêu đề
		JLabel lblTitle = new JLabel("Đổi phòng", SwingConstants.CENTER);
		lblTitle.setBounds(0, 10, 950, 30);
		lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
		lblTitle.setForeground(new Color(0, 120, 215));
		mainPanel.add(lblTitle);

		// Panel thông tin phòng hiện tại
		JPanel currentRoomPanel = new JPanel(null);
		currentRoomPanel.setBounds(50, 50, 850, 120);
		currentRoomPanel.setBorder(new LineBorder(Color.GRAY));
		currentRoomPanel.setBackground(Color.WHITE);

		JLabel lblCurrentInfo = new JLabel("Thông tin phòng hiện tại");
		lblCurrentInfo.setBounds(10, 5, 200, 20);
		lblCurrentInfo.setFont(new Font("Arial", Font.BOLD, 14));
		currentRoomPanel.add(lblCurrentInfo);

		cbCurrentRoom = new JComboBox<>();
		addLabelAndComboBox(currentRoomPanel, "Tên phòng:", 10, 30, cbCurrentRoom, 100, 150);
		addLabelAndTextField(currentRoomPanel, "Loại phòng:", 10, 60, txtLoaiPhong = new JTextField(), 100, 150);
		addLabelAndTextField(currentRoomPanel, "Giá phòng:", 10, 90, txtGiaPhong = new JTextField(), 100, 150);

		addLabelAndTextField(currentRoomPanel, "Ngày đến:", 280, 30, txtNgayDen = new JTextField(), 100, 150);
		addLabelAndTextField(currentRoomPanel, "Ngày đi:", 280, 60, txtNgayDi = new JTextField(), 100, 150);

		addLabelAndTextField(currentRoomPanel, "Số người:", 270, 90, txtSoNguoi = new JTextField(), 70, 50);
		addLabelAndTextField(currentRoomPanel, "Tiền cọc:", 400, 90, txtTienCoc = new JTextField(), 70, 100);
		addLabelAndTextField(currentRoomPanel, "Mô tả:", 590, 90, txtMoTa = new JTextField(), 50, 200);

		mainPanel.add(currentRoomPanel);

		// Panel lọc phòng
		JPanel filterPanel = new JPanel(null);
		filterPanel.setBounds(50, 180, 850, 60);
		filterPanel.setBorder(new LineBorder(Color.GRAY));
		filterPanel.setBackground(Color.WHITE);

		// ComboBox loại phòng
		JLabel lblRoomType = new JLabel("Loại phòng:");
		lblRoomType.setBounds(10, 20, 80, 20);
		filterPanel.add(lblRoomType);

		roomTypeComboBox = new JComboBox<>(
				new String[] { "Tất cả", "Tiêu Chuẩn", "Cao Cấp", "Hạng Sang", "Thượng Hạng" });
		roomTypeComboBox.setBounds(90, 20, 150, 20);
		filterPanel.add(roomTypeComboBox);

		// Các nút chức năng
		String[] buttonLabels = { "Phòng trống", "Nâng phòng", "Hạ phòng", "Chuyển phòng" };
		int x = 260;
		for (String label : buttonLabels) {
			JButton btn = new JButton(label);
			btn.setBounds(x, 20, 120, 20);
			btn.setBackground(new Color(164, 102, 165));
			btn.setForeground(Color.WHITE);
			btn.addActionListener(e -> filterRooms(label));
			filterPanel.add(btn);
			x += 130;
		}

		mainPanel.add(filterPanel);

		// Bảng phòng các tầng
		String[] columnNames = { "Tên Phòng", "Loại phòng", "Sô người ở", "Giá" };

		model = new DefaultTableModel(null, columnNames) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		roomTable = new JTable(model);
		roomTable.setRowHeight(30);
		roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		JScrollPane scrollPane = new JScrollPane(roomTable);
		scrollPane.setBounds(50, 250, 850, 150);
		mainPanel.add(scrollPane);

		// Panel thông tin phòng mới
		JPanel newRoomPanel = new JPanel(null);
		newRoomPanel.setBounds(50, 410, 850, 100);
		newRoomPanel.setBorder(new LineBorder(Color.GRAY));
		newRoomPanel.setBackground(Color.WHITE);

		JLabel lblNewInfo = new JLabel("Thông tin phòng mới");
		lblNewInfo.setBounds(10, 5, 200, 20);
		lblNewInfo.setFont(new Font("Arial", Font.BOLD, 14));
		newRoomPanel.add(lblNewInfo);

		addLabelAndTextField(newRoomPanel, "Tên phòng:", 10, 30, txtNewRoom = new JTextField(), 100, 150);
		addLabelAndTextField(newRoomPanel, "Loại phòng:", 10, 60, txtNewType = new JTextField(), 100, 150);

		addLabelAndTextField(newRoomPanel, "Giá phòng:", 180, 30, txtNewPrice = new JTextField(), 100, 150);
		addLabelAndTextField(newRoomPanel, "Tiền cọc:", 180, 60, txtNewDeposit = new JTextField(), 100, 150);

		addLabelAndTextField(newRoomPanel, "Tiền phụ thu:", 550, 45, txtAdditionalFee = new JTextField(), 100, 150);

		mainPanel.add(newRoomPanel);

		// Nút Đổi phòng và Hủy
		JButton btnDoiPhong = new JButton("Đổi phòng");
		btnDoiPhong.setBounds(250, 520, 120, 40);
		btnDoiPhong.setBackground(new Color(164, 102, 165));
		btnDoiPhong.setForeground(Color.WHITE);

		btnDoiPhong.addActionListener(e -> {

		});
		mainPanel.add(btnDoiPhong);

		JButton btnHuy = new JButton("Hủy");
		btnHuy.setBounds(550, 520, 120, 40);
		btnHuy.setBackground(Color.RED);
		btnHuy.setForeground(Color.WHITE);

		btnHuy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int confirm = JOptionPane.showConfirmDialog(DoiPhong.this, "Bạn có chắc chắn muốn thoát?",
						"Xác nhận thoát", JOptionPane.YES_NO_OPTION);

				if (confirm == JOptionPane.YES_OPTION) {
					dispose(); // Đóng cửa sổ hiện tại nếu người dùng chọn "Có"
				}
			}
		});

		cbCurrentRoom.addActionListener(e -> {
			int index = cbCurrentRoom.getSelectedIndex();
			if (index >= 0 && index < dsPhong.size()) {
				displayRoomInfo(dsPhong.get(index));
			}
		});

		mainPanel.add(btnHuy);
		loadData();

		// Thiết lập phòng hiện tại ban đầu
		updateCurrentRoomInfo(phieuDatPhong);

		add(mainPanel);
		setVisible(true);

//-------------------------------------Listenner--------------------------

		roomTable.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int selectedRow = roomTable.getSelectedRow();
				if (selectedRow >= 0) {
					String tenPhong = (String) roomTable.getValueAt(selectedRow, 0);
					Phong phong = null;
					for (Phong p : phongTrong) {
						if (p.getTenPhong().equals(tenPhong)) {
							phong = p;
							break;
						}
					}

					if (phong != null) {
						txtNewRoom.setText(phong.getTenPhong());
						txtNewType.setText(phong.getLoaiPhong().getTenLoaiPhong());
						txtNewPrice.setText(String.format("%,.0fđ", phong.getLoaiPhong().getGiaPhong()));

						// Tính tiền cọc mới (có thể giữ nguyên hoặc tính lại)
						int currentRoomIndex = cbCurrentRoom.getSelectedIndex();
						if (currentRoomIndex >= 0 && currentRoomIndex < dsPhong.size()) {
							ChiTietPhieuDatPhong currentCTDP = dsPhong.get(currentRoomIndex);
							txtNewDeposit.setText(String.format("%,.0fđ", currentCTDP.getTienDatCoc()));
						}

						// Tính phụ thu (nếu có)
						double phuThu = 0;
						if(phong.getLoaiPhong().getGiaPhong() < dsPhong.get(currentRoomIndex).getPhong().getLoaiPhong().getGiaPhong()) {
							phuThu = dsPhong.get(currentRoomIndex).getPhong().getLoaiPhong().getGiaPhong()/2;
						}
						txtAdditionalFee.setText(String.format("%,.0fđ", phuThu));
					}
				}
			}
		});

		btnDoiPhong.addActionListener(e -> {
			int currentIndex = cbCurrentRoom.getSelectedIndex();
			int newRoomIndex = roomTable.getSelectedRow();

			if (newRoomIndex < 0) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng phòng mới từ bảng!");
				return;
			}

			ChiTietPhieuDatPhong currentCTDP = dsPhong.get(currentIndex);
			Phong newRoom = phongTrong.get(newRoomIndex);

			LocalDateTime now = LocalDateTime.now();
			LocalDateTime ngayDiHienTai = currentCTDP.getNgayDi();

			int confirm = JOptionPane.showConfirmDialog(this,
					"Bạn có chắc chắn muốn đổi sang phòng \"" + newRoom.getTenPhong() + "\"?", "Xác nhận đổi phòng",
					JOptionPane.YES_NO_OPTION);

			if (confirm == JOptionPane.YES_OPTION) {
				try {
					// 1. Cập nhật chi tiết hiện tại: Set ngày đi là hiện tại
					if (now.getHour() < 4) {
						currentCTDP.setNgayDi(now.minusDays(1).withHour(23).withMinute(59));
					}
					currentCTDP.setNgayDi(now);
					boolean updated = new DAO_ChiTietPhieuDatPhong().capNhatChiTietPhieuDatPhong(currentCTDP);

					if (!updated) {
						JOptionPane.showMessageDialog(this, "Không thể cập nhật ngày đi của phòng cũ.");
						return;
					}

					// 2. Tạo chi tiết phiếu mới
					ChiTietPhieuDatPhong ctdpMoi = new ChiTietPhieuDatPhong();
					ctdpMoi.setMoTa(currentCTDP.getMoTa());
					ctdpMoi.setPhieuDatPhong(currentCTDP.getPhieuDatPhong());
					ctdpMoi.setPhong(newRoom);
					ctdpMoi.setNgayDen(now);
					ctdpMoi.setNgayDi(ngayDiHienTai);
					ctdpMoi.setTienDatCoc(0);
					ctdpMoi.setPhieuDatPhong(phieuDatPhong);

					boolean inserted = new DAO_ChiTietPhieuDatPhong().themChiTietPhieuDatPhong2(ctdpMoi);

					// 3. thêm phụ thu nếu có
					if (ctdpMoi.getPhong().getLoaiPhong().getGiaPhong() < currentCTDP.getPhong().getLoaiPhong()
							.getGiaPhong()) {
						HoaDon hd = new DAO_HoaDon()
								.getHoaDonTheoMaPhieuDatPhong(currentCTDP.getPhieuDatPhong().getMaPhieuDatPhong());
						PhuThu pt = new PhuThu();
						pt.setMaPhuThu(new DAO_PhuThu().generateMaPhuThu()) ;
						pt.setHoaDon(hd);
						pt.setTenPhuThu("Phụ thu hạ hạng phòng");
						pt.setTienPhuThu(currentCTDP.getPhong().getLoaiPhong().getGiaPhong()/2);
						boolean themPhuThu = new DAO_PhuThu().insertPhuThu(pt);
						if(!themPhuThu) {
							JOptionPane.showMessageDialog(this, "Thêm phụ thu thất bại!");
							return ;
						}
					}

					if (inserted) {
						JOptionPane.showMessageDialog(this, "Đổi phòng thành công!");
						this.dispose();
					} else {
						JOptionPane.showMessageDialog(this, "Không thể tạo chi tiết phiếu mới.");
					}

				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(this, "Lỗi khi đổi phòng: " + ex.getMessage());
				}
			}
		});
	}

	private void addLabelAndTextField(JPanel panel, String labelText, int x, int y, JTextField textField,
			int labelWidth, int fieldWidth) {
		JLabel label = new JLabel(labelText);
		label.setBounds(x, y, labelWidth, 20);
		panel.add(label);

		textField.setBounds(x + labelWidth, y, fieldWidth, 20);
		textField.setEditable(false);
		panel.add(textField);
	}

	// Thêm hàm mới để thêm combobox
	private void addLabelAndComboBox(JPanel panel, String labelText, int x, int y, JComboBox<String> comboBox,
			int labelWidth, int fieldWidth) {
		JLabel label = new JLabel(labelText);
		label.setBounds(x, y, labelWidth, 20);
		panel.add(label);

		comboBox.setBounds(x + labelWidth, y, fieldWidth, 20);
		panel.add(comboBox);
	}

	private void loadData() {
		model.setRowCount(0);
		// allPhongTrongData.clear();
		try {
			phongTrong = new DAO_Phong().getPhongTrong(ngayDen_time, ngayTra_time);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		;
		if (phongTrong != null && phongTrong.size() > 0) {
			for (Phong phong : phongTrong) {
				Double giaPhong = phong.getLoaiPhong().getGiaPhong();
				String giaPhongStr = (giaPhong != null) ? String.format("%,.0fđ", giaPhong) : "N/A";
				Object[] row = new Object[] { phong.getTenPhong(), phong.getLoaiPhong().getTenLoaiPhong(),
						phong.getLoaiPhong().getSoNguoiO(), giaPhongStr };
				// allPhongTrongData.add(row);
				model.addRow(row);
			}
		}
	}

	private void updateCurrentRoomInfo(PhieuDatPhong phieuDatPhong) {
		try {
			dsPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(phieuDatPhong.getMaPhieuDatPhong());
			cbCurrentRoom.removeAllItems();
			if (dsPhong != null) {
				for (ChiTietPhieuDatPhong ct : dsPhong) {
					cbCurrentRoom.addItem(ct.getPhong().getTenPhong());
				}
				if (!dsPhong.isEmpty()) {
					displayRoomInfo(dsPhong.getFirst());
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void displayRoomInfo(ChiTietPhieuDatPhong ctdp) {
		if (ctdp == null || ctdp.getPhong() == null || ctdp.getPhong().getLoaiPhong() == null) {
			return;
		}

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		// Ngày đến và ngày đi
		if (ctdp.getNgayDen() != null) {
			txtNgayDen.setText(ctdp.getNgayDen().format(formatter));
		} else {
			txtNgayDen.setText("");
		}

		if (ctdp.getNgayDi() != null) {
			txtNgayDi.setText(ctdp.getNgayDi().format(formatter));
		} else {
			txtNgayDi.setText("");
		}

		// Loại phòng
		txtLoaiPhong.setText(ctdp.getPhong().getLoaiPhong().getTenLoaiPhong());

		// Giá phòng
		Double gia = ctdp.getPhong().getLoaiPhong().getGiaPhong();
		String giaFormatted = (gia != null) ? String.format("%,.0fđ", gia) : "N/A";
		txtGiaPhong.setText(giaFormatted);

		// Số người
		txtSoNguoi.setText(String.valueOf(ctdp.getPhong().getLoaiPhong().getSoNguoiO()));

		// Tiền cọc
		Double tienCoc = ctdp.getTienDatCoc();
		txtTienCoc.setText(tienCoc != null ? String.format("%,.0fđ", tienCoc) : "");

		// Mô tảm
		txtMoTa.setText(!ctdp.getMoTa().isBlank() ? ctdp.getMoTa() : "");
	}

	// Thay thế hàm filterRooms cũ bằng hàm mới sau:
	private void filterRooms(String filterType) {
		try {
			List<Phong> filteredRooms = new ArrayList<>();

			// Lấy loại phòng đang chọn từ combobox
			String selectedType = (String) roomTypeComboBox.getSelectedItem();
			if ("Tất cả".equals(selectedType)) {
				filteredRooms = new DAO_Phong().getPhongTrong(ngayDen_time, ngayTra_time);
			} else {
				filteredRooms = new DAO_Phong().getPhongTrongTheoLoai(selectedType, ngayDen_time, ngayTra_time);
			}

			// Áp dụng bộ lọc bổ sung
			if ("Nâng phòng".equals(filterType)) {
				if (dsPhong != null && !dsPhong.isEmpty()) {
					double currentPrice = dsPhong.get(0).getPhong().getLoaiPhong().getGiaPhong();
					filteredRooms.removeIf(p -> p.getLoaiPhong().getGiaPhong() <= currentPrice);
				}
			} else if ("Hạ phòng".equals(filterType)) {
				if (dsPhong != null && !dsPhong.isEmpty()) {
					double currentPrice = dsPhong.get(0).getPhong().getLoaiPhong().getGiaPhong();
					filteredRooms.removeIf(p -> p.getLoaiPhong().getGiaPhong() >= currentPrice);
				}
			} else if("Chuyển phòng".equals(filterType)) {
				if (dsPhong != null && !dsPhong.isEmpty()) {
					double currentPrice = dsPhong.get(0).getPhong().getLoaiPhong().getGiaPhong();
					filteredRooms.removeIf(p -> (p.getLoaiPhong().getGiaPhong() != currentPrice));
				}
			}

			// Cập nhật bảng
			model.setRowCount(0);
			for (Phong phong : filteredRooms) {
				Double giaPhong = phong.getLoaiPhong().getGiaPhong();
				String giaPhongStr = (giaPhong != null) ? String.format("%,.0fđ", giaPhong) : "N/A";
				model.addRow(new Object[] { phong.getTenPhong(), phong.getLoaiPhong().getTenLoaiPhong(),
						phong.getLoaiPhong().getSoNguoiO(), giaPhongStr });
			}
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lọc phòng: " + e.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> {
			PhieuDatPhong pdp = null;
			try {
				pdp = new DAO_PhieuDatPhong().timPhieuDatPhongTheoMa("SP100016");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			new DoiPhong(pdp, "26/05/2025 00:00", "27/05/2025 00:00");
		});
	}

}