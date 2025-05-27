package overlayUI;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import dao.*;
import entity.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;

public class DangKyDichVu extends JFrame {

	private DefaultTableModel tableModel;
	private DefaultTableModel modelDichVu;
	private DefaultTableModel modelPhong;
	private JTable tblPhong;
	private JTextField tfTenKhach;
	private JTextField tfSoDienThoai;
	private JTextField tfDiaChi;
	private JTextField tfCMND;
	private DefaultTableModel modelDichVuDaChon;
	private JTable tblDichVuDaChon;

	public DangKyDichVu() {
		setTitle("Đăng ký dịch vụ");
		setSize(950, 650);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		setResizable(false);

		JLabel titleLabel = new JLabel("ĐĂNG KÝ DỊCH VỤ", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setBounds(300, 10, 300, 30);
		add(titleLabel);

		// Thông tin khách
		JPanel infoPanel = new JPanel(null);
		infoPanel.setBackground(Color.LIGHT_GRAY);
		infoPanel.setBounds(30, 50, 870, 250);
		add(infoPanel);

		JLabel lblThongTinKhach = new JLabel("Thông tin khách");
		lblThongTinKhach.setFont(new Font("Arial", Font.BOLD, 16));
		lblThongTinKhach.setForeground(Color.BLUE);
		lblThongTinKhach.setBounds(10, 10, 200, 25);
		infoPanel.add(lblThongTinKhach);

		int startX = 20;
		int spacing = 220;
		int iconSize = 24;
		int textfieldWidth = 150;
		int textfieldHeight = 25;
		int y = 40;

		// ==== ICONS + TEXTFIELDS ====
		// Tên khách
		ImageIcon iconTen = new ImageIcon("img\\icon.png");
		ImageIcon resizedIconTen = new ImageIcon(
				iconTen.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		JLabel iconLabelTen = new JLabel(resizedIconTen);
		iconLabelTen.setBounds(startX, y, iconSize, iconSize);
		infoPanel.add(iconLabelTen);

		tfTenKhach = new JTextField("Tên khách");
		tfTenKhach.setBounds(startX + iconSize + 5, y, textfieldWidth, textfieldHeight);
		infoPanel.add(tfTenKhach);
		setupPlaceholder(tfTenKhach, "Tên khách");

		// Số điện thoại
		ImageIcon iconPhone = new ImageIcon("img\\phone.png");
		ImageIcon resizedIconPhone = new ImageIcon(
				iconPhone.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		JLabel iconLabelPhone = new JLabel(resizedIconPhone);
		iconLabelPhone.setBounds(startX + spacing, y, iconSize, iconSize);
		infoPanel.add(iconLabelPhone);

		tfSoDienThoai = new JTextField("Số điện thoại");
		tfSoDienThoai.setBounds(startX + spacing + iconSize + 5, y, textfieldWidth, textfieldHeight);
		infoPanel.add(tfSoDienThoai);
		setupPlaceholder(tfSoDienThoai, "Số điện thoại");

		// Địa chỉ
		ImageIcon iconDiaChi = new ImageIcon("img\\diaChi.png");
		ImageIcon resizedIconDiaChi = new ImageIcon(
				iconDiaChi.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		JLabel iconLabelDiaChi = new JLabel(resizedIconDiaChi);
		iconLabelDiaChi.setBounds(startX + spacing * 2, y, iconSize, iconSize);
		infoPanel.add(iconLabelDiaChi);

		tfDiaChi = new JTextField("Địa Chỉ");
		tfDiaChi.setBounds(startX + spacing * 2 + iconSize + 5, y, textfieldWidth, textfieldHeight);
		infoPanel.add(tfDiaChi);
		setupPlaceholder(tfDiaChi, "Địa Chỉ");

		// CMND
		ImageIcon iconCMND = new ImageIcon("img\\cmnd.png");
		ImageIcon resizedIconCMND = new ImageIcon(
				iconCMND.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		JLabel iconLabelCMND = new JLabel(resizedIconCMND);
		iconLabelCMND.setBounds(startX + spacing * 3, y, iconSize, iconSize);
		infoPanel.add(iconLabelCMND);

		tfCMND = new JTextField("Số CMND");
		tfCMND.setBounds(startX + spacing * 3 + iconSize + 5, y, textfieldWidth, textfieldHeight);
		infoPanel.add(tfCMND);
		setupPlaceholder(tfCMND, "Số CMND");

		// Phòng đã đặt
		JLabel lblPhongDaDat = new JLabel("Phòng đã đặt");
		lblPhongDaDat.setFont(new Font("Arial", Font.BOLD, 14));
		lblPhongDaDat.setForeground(Color.BLUE);
		lblPhongDaDat.setBounds(10, 80, 200, 25);
		infoPanel.add(lblPhongDaDat);

		String[] headersPhong = { "Mã phòng", "Mã Phiếu đặt", "Tên phòng", "Loại phòng", "Số người", "Ngày đến",
				"Ngày đi" };
		modelPhong = new DefaultTableModel(headersPhong, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		loadDataToTablePhong();

		// Tạo bảng và cuộn bảng
		tblPhong = new JTable(modelPhong);
		JScrollPane scrollPhong = new JScrollPane(tblPhong);
		scrollPhong.setBounds(10, 110, 830, 80);
		infoPanel.add(scrollPhong);

		// Checkbox Đặt cho Phiếu đặt
		JCheckBox chkA = new JCheckBox("Đặt cho Phiếu đặt");
		chkA.setFont(new Font("Arial", Font.PLAIN, 14));

		// Tính vị trí bên dưới bên phải bảng scrollPhong
		int xCheckbox = scrollPhong.getX() + scrollPhong.getWidth() - 180;
		int yCheckbox = scrollPhong.getY() + scrollPhong.getHeight() + 5;

		chkA.setBounds(xCheckbox, yCheckbox, 150, 20);
		chkA.setOpaque(false);

		infoPanel.add(chkA);

		// ======= LABELS =======
		// Label "Tìm kiếm"
		JLabel lblSearch = new JLabel("Tìm kiếm");
		lblSearch.setBounds(80, 200, 100, 20);
		infoPanel.add(lblSearch);

		// Label "Chọn loại dịch vụ"
		JLabel lblLoaiDichVu = new JLabel("Chọn loại dịch vụ");
		lblLoaiDichVu.setBounds(270, 200, 150, 20);
		infoPanel.add(lblLoaiDichVu);

		// ======= INPUTS =======
		// TextField "Tìm kiếm"
		ImageIcon rawIcon = new ImageIcon("img\\kinhlup.png");
		Image scaledImage = rawIcon.getImage().getScaledInstance(31, 31, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);

		// Tạo JLabel chứa icon đã resize
		JLabel iconLabel = new JLabel(scaledIcon);
		iconLabel.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));

		// Tạo JTextField với placeholder
		JTextField tfSearch = new JTextField("Tìm kiếm...");
		tfSearch.setForeground(Color.GRAY);
		tfSearch.setBorder(null);
		tfSearch.setPreferredSize(new Dimension(150, 25));

		// Panel chứa cả JTextField và icon
		JPanel searchPanel = new JPanel(new BorderLayout());
		searchPanel.setBounds(80, 220, 180, 25);
		searchPanel.add(tfSearch, BorderLayout.CENTER);
		searchPanel.add(iconLabel, BorderLayout.EAST);
		searchPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		searchPanel.setBackground(Color.WHITE);

		// Nền và alignment
		iconLabel.setOpaque(false);
		searchPanel.setOpaque(true);

		// Thêm vào infoPanel
		infoPanel.add(searchPanel);

		tfSearch.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				if (tfSearch.getText().equals("Tìm kiếm...")) {
					tfSearch.setText("");
					tfSearch.setForeground(Color.BLACK);
				}
			}

			@Override
			public void focusLost(FocusEvent e) {
				if (tfSearch.getText().isEmpty()) {
					tfSearch.setText("Tìm kiếm...");
					tfSearch.setForeground(Color.GRAY);
				}
			}
		});

		// ComboBox "Chọn loại dịch vụ"
		JComboBox<String> comboLoaiDichVu = new JComboBox<>(new String[] { "Tất cả", "Dich Vu", "ComBo Dich Vu" });
		comboLoaiDichVu.setBounds(270, 220, 150, 25);
		infoPanel.add(comboLoaiDichVu);

		// Label "Số lượng"
		JLabel lblSoLuong = new JLabel("Số lượng");
		lblSoLuong.setBounds(440, 200, 100, 20);
		infoPanel.add(lblSoLuong);

		// ComboBox "Số lượng"
		JPanel quantityPanel = new JPanel(new BorderLayout());
		quantityPanel.setBounds(440, 220, 120, 25);
		infoPanel.add(quantityPanel);

		JComboBox<Integer> comboSoLuong = new JComboBox<>();
		for (int i = 1; i <= 10; i++) {
			comboSoLuong.addItem(i);
		}
		quantityPanel.add(comboSoLuong, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
		buttonPanel.setPreferredSize(new Dimension(40, 25));

		// Minus button
		JButton minusButton = new JButton("-");
		minusButton.addActionListener(e -> {
			int current = (int) comboSoLuong.getSelectedItem();
			if (current > 1) {
				comboSoLuong.setSelectedItem(current - 1);
			}
		});
		buttonPanel.add(minusButton);

		// Plus button
		JButton plusButton = new JButton("+");
		plusButton.addActionListener(e -> {
			int current = (int) comboSoLuong.getSelectedItem();
			if (current < 10) {
				comboSoLuong.setSelectedItem(current + 1);
			}
		});
		buttonPanel.add(plusButton);

		quantityPanel.add(buttonPanel, BorderLayout.EAST);
		minusButton.setMargin(new Insets(0, 0, 0, 0));
		plusButton.setMargin(new Insets(0, 0, 0, 0));
		minusButton.setPreferredSize(new Dimension(20, 20));
		plusButton.setPreferredSize(new Dimension(20, 20));
		comboSoLuong.setPreferredSize(new Dimension(60, 25));

		Font buttonFont = new Font("Arial", Font.BOLD, 13);
		Color mainColor = new Color(150, 100, 170);

		// Nút Thêm dịch vụ
		JButton btnThemDichVu = new JButton("Thêm dịch vụ");
		btnThemDichVu.setFont(buttonFont);
		btnThemDichVu.setForeground(Color.WHITE);
		btnThemDichVu.setBackground(mainColor);
		btnThemDichVu.setFocusPainted(false);
		btnThemDichVu.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));
		btnThemDichVu.setBounds(570, 220, 130, 25);
		infoPanel.add(btnThemDichVu);

		// Nút Xóa dịch vụ
		JButton btnXoaDichVu = new JButton("Xóa dịch vụ");
		btnXoaDichVu.setFont(buttonFont);
		btnXoaDichVu.setForeground(Color.WHITE);
		btnXoaDichVu.setBackground(mainColor);
		btnXoaDichVu.setFocusPainted(false);
		btnXoaDichVu.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));
		btnXoaDichVu.setBounds(730, 220, 130, 25);
		infoPanel.add(btnXoaDichVu);

		// Bảng các loại dịch vụ
		JLabel lblCacLoaiDichVu = new JLabel("Các loại dịch vụ");
		lblCacLoaiDichVu.setForeground(Color.BLUE);
		lblCacLoaiDichVu.setBounds(30, 310, 200, 20);
		add(lblCacLoaiDichVu);

		// Khởi tạo bảng và model
		String[] headersDichVu = { "Mã dịch vụ", "Loại dịch vụ", "Tên dịch vụ", "Giá dịch vụ" };
		modelDichVu = new DefaultTableModel(headersDichVu, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		JTable tblCacDichVu = new JTable(modelDichVu);

		// Tạo JScrollPane để hiển thị bảng
		JScrollPane scrollCacDichVu = new JScrollPane(tblCacDichVu);
		scrollCacDichVu.setBounds(30, 340, 420, 120);
		add(scrollCacDichVu);

		// Sự kiện thay đổi giá trị của ComboBox (chọn loại dịch vụ)
		comboLoaiDichVu.addActionListener(e -> {
			String loai = (String) comboLoaiDichVu.getSelectedItem();
			String keyword = tfSearch.getText().trim().toLowerCase();
			if (keyword.equals("tìm kiếm..."))
				keyword = "";
			loadDataToTable(loai, keyword);
		});

		JLabel lblTongTien = new JLabel("Tổng tiền: 0 VND");
		lblTongTien.setFont(new Font("Arial", Font.BOLD, 14));
		lblTongTien.setBounds(470, 470, 200, 25);
		add(lblTongTien);

		// Thêm sự kiện keyReleased vào ô tìm kiếm
		tfSearch.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				String keyword = tfSearch.getText().trim().toLowerCase();
				if (keyword.equals("tìm kiếm..."))
					keyword = "";
				String loai = (String) comboLoaiDichVu.getSelectedItem();
				loadDataToTable(loai, keyword);
			}
		});

		// Thay đổi phần khởi tạo bảng dịch vụ đã chọn
		String[] headersDichVuDaChon = { "Mã dịch vụ", "Tên dịch vụ", "Giá dịch vụ", "Số lượng", "Thành tiền" };
		modelDichVuDaChon = new DefaultTableModel(headersDichVuDaChon, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 3;
			}

			@Override
			public Class<?> getColumnClass(int columnIndex) {
				switch (columnIndex) {
				case 0:
					return String.class;
				case 1:
					return String.class;
				case 2:
					return String.class;
				case 3:
					return Integer.class;
				case 4:
					return String.class;
				default:
					return Object.class;
				}
			}
		};
		loadDataToTable("Tất cả", "");

		// Sự kiên khi chọn item trong Phong
		tblPhong.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					int selectedRow = tblPhong.getSelectedRow();
					if (selectedRow != -1) {
						String maPhong = modelPhong.getValueAt(selectedRow, 0).toString();
						String maPhieuDatPhong = modelPhong.getValueAt(selectedRow, 1).toString();
						doThongTinKhachTheoMaPhong(maPhong, maPhieuDatPhong);
						capNhatDichVuDaChonTheoPhongVaPhieuDat(maPhong, maPhieuDatPhong);
						updateTotalPrice(tblDichVuDaChon, lblTongTien);
					}
				}
			}
		});

		tblDichVuDaChon = new JTable(modelDichVuDaChon);
		JScrollPane scrollDichVuDaChon = new JScrollPane(tblDichVuDaChon);
		scrollDichVuDaChon.setBounds(470, 340, 420, 120);
		add(scrollDichVuDaChon);

		modelDichVuDaChon.addTableModelListener(e -> {
			if (e.getColumn() == 3) {
				int row = e.getFirstRow();
				int soLuong = (int) modelDichVuDaChon.getValueAt(row, 3);

				String giaStr = (String) modelDichVuDaChon.getValueAt(row, 2);
				try {
					double giaDichVu = Double.parseDouble(giaStr.replaceAll("[^\\d]", ""));
					double thanhTien = giaDichVu * soLuong;
					modelDichVuDaChon.setValueAt(new DecimalFormat("#,###").format(thanhTien), row, 4);
					updateTotalPrice(tblDichVuDaChon, lblTongTien);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(this, "Giá dịch vụ không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		btnThemDichVu.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int selectedPhongRow = tblPhong.getSelectedRow();
				if (selectedPhongRow < 0) {
					JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng trước khi thêm dịch vụ!", "Thông báo",
							JOptionPane.WARNING_MESSAGE);
					return;
				}

				int selectedRow = tblCacDichVu.getSelectedRow();
				if (selectedRow >= 0) {
					String ma = tblCacDichVu.getValueAt(selectedRow, 0).toString();
					String ten = tblCacDichVu.getValueAt(selectedRow, 2).toString();

					Object priceObj = tblCacDichVu.getValueAt(selectedRow, 3);
					double gia = 0.0;
					if (priceObj instanceof Number) {
						gia = ((Number) priceObj).doubleValue();
					} else if (priceObj instanceof String) {
						try {
							String priceStr = ((String) priceObj).replaceAll("[^\\d]", "");
							gia = Double.parseDouble(priceStr);
						} catch (NumberFormatException ex) {
							gia = 0.0;
						}
					}

					int soLuongMoi = (Integer) comboSoLuong.getSelectedItem();
					DefaultTableModel model = (DefaultTableModel) tblDichVuDaChon.getModel();

					boolean daTonTai = false;

					for (int i = 0; i < model.getRowCount(); i++) {
						String maHienTai = model.getValueAt(i, 0).toString();

						if (maHienTai.equals(ma)) {
							// Đã tồn tại dịch vụ, tăng số lượng
							int soLuongCu = Integer.parseInt(model.getValueAt(i, 3).toString());
							int soLuongCapNhat = soLuongCu + soLuongMoi;
							double thanhTienCapNhat = gia * soLuongCapNhat;

							model.setValueAt(soLuongCapNhat, i, 3);
							model.setValueAt(new DecimalFormat("#,###").format(thanhTienCapNhat) + " VNĐ", i, 4);

							daTonTai = true;
							break;
						}
					}

					if (!daTonTai) {
						// Nếu chưa tồn tại, thêm dòng mới
						double thanhTien = gia * soLuongMoi;
						model.addRow(new Object[] { ma, ten, new DecimalFormat("#,###").format(gia) + " VNĐ",
								soLuongMoi, new DecimalFormat("#,###").format(thanhTien) + " VNĐ" });
					}

					updateTotalPrice(tblDichVuDaChon, lblTongTien);
				}
			}
		});

		btnXoaDichVu.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int selectedRow = tblDichVuDaChon.getSelectedRow();
				int selectedRowPhong = tblPhong.getSelectedRow();

				if (selectedRow == -1) {
					JOptionPane.showMessageDialog(null, "Vui lòng chọn dịch vụ cần xóa.");
					return;
				}

				if (selectedRowPhong == -1) {
					JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng trước khi xóa dịch vụ.");
					return;
				}

				String maItem = tblDichVuDaChon.getValueAt(selectedRow, 0).toString();
				String maPhong = tblPhong.getValueAt(selectedRowPhong, 0).toString();
				String maPhieuDatPhong = tblPhong.getValueAt(selectedRowPhong, 1).toString();

				// Xóa khỏi CSDL
				boolean deleted = false;
				if (maItem.startsWith("CB")) { // là combo
					deleted = DAO_ChiTietComBo.xoaChiTietCombo(maItem, maPhieuDatPhong, maPhong);
				} else { // là dịch vụ
					deleted = DAO_ChiTietDichVu.xoaChiTietDichVu(maItem, maPhieuDatPhong, maPhong);
				}

				if (deleted) {
					// Xóa dòng khỏi bảng
					DefaultTableModel model = (DefaultTableModel) tblDichVuDaChon.getModel();
					model.removeRow(selectedRow);

					updateTotalPrice(tblDichVuDaChon, lblTongTien);
				} else {
					JOptionPane.showMessageDialog(null, "Không thể xóa dịch vụ hoặc combo trong cơ sở dữ liệu.");
				}
			}
		});

		JButton btnDangKy = new JButton("Đăng ký dịch vụ");
		btnDangKy.setBackground(Color.GREEN);
		btnDangKy.setBounds(300, 510, 150, 30);
		add(btnDangKy);

		JButton btnHuy = new JButton("Hủy");
		btnHuy.setBackground(Color.RED);
		btnHuy.setForeground(Color.WHITE);
		btnHuy.setBounds(470, 510, 80, 30);
		add(btnHuy);

		btnHuy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel modelDichVuDaChon = (DefaultTableModel) tblDichVuDaChon.getModel();
				if (modelDichVuDaChon.getRowCount() == 0) {
					JOptionPane.showMessageDialog(DangKyDichVu.this, "Bạn có chắc chắn muốn thoát!", "Thông báo",
							JOptionPane.WARNING_MESSAGE);
					dispose();
					return;
				}

				tfTenKhach.setText("Tên khách");
				tfSoDienThoai.setText("Số điện thoại");
				tfDiaChi.setText("Địa Chỉ");
				tfCMND.setText("Số CMND");

				// Reset các bảng dịch vụ đã chọn
				modelDichVuDaChon.setRowCount(0);

				// Cập nhật tổng tiền về 0
				lblTongTien.setText("Tổng tiền: 0 VND");

				// Hiển thị thông báo hủy
				JOptionPane.showMessageDialog(DangKyDichVu.this, "Đã hủy đăng ký dịch vụ!", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
			}
		});

		btnDangKy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int selectedRowPhong = tblPhong.getSelectedRow();
				if (selectedRowPhong == -1) {
					JOptionPane.showMessageDialog(null, "Vui lòng chọn phòng trước khi đăng ký dịch vụ.");
					return;
				}

				// Lấy mã phiếu đặt phòng đang chọn
				String maPhieuDatPhong = (String) tblPhong.getValueAt(selectedRowPhong, 1);

				// Lấy danh sách các phòng theo mã phiếu đặt phòng
				List<String> dsPhongTrongPhieu = DAO_ChiTietPhieuDatPhong.layDanhSachPhongTheoPhieu(maPhieuDatPhong);

				// Phòng đang được chọn
				String maPhongDuocChon = (String) tblPhong.getValueAt(selectedRowPhong, 0);

				// Xác định danh sách phòng cần xử lý
				List<String> dsPhongDeXuLy;

				if (chkA.isSelected()) {
					Object[] options = { "Có", "Không" };
					int result = JOptionPane.showOptionDialog(null,
							"Bạn có muốn áp dụng danh sách dịch vụ mới này cho toàn bộ phòng trong phiếu đặt phòng không?",
							"Xác nhận", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options,
							options[0]);
					if (result != JOptionPane.YES_OPTION) {
						return; // Người dùng chọn "Không" hoặc đóng hộp thoại
					}
					dsPhongDeXuLy = dsPhongTrongPhieu;
				} else {
					dsPhongDeXuLy = new ArrayList<>();
					dsPhongDeXuLy.add(maPhongDuocChon);
				}

				boolean allProcessed = true;

				for (String maPhong : dsPhongDeXuLy) {
					for (int i = 0; i < tblDichVuDaChon.getRowCount(); i++) {
						try {
							String ma = (String) tblDichVuDaChon.getValueAt(i, 0); // mã dịch vụ hoặc combo
							int soLuong = Integer.parseInt(tblDichVuDaChon.getValueAt(i, 3).toString());
							LocalDateTime ngayDat = LocalDateTime.now();

							PhieuDatPhong pdp = new PhieuDatPhong();
							pdp.setMaPhieuDatPhong(maPhieuDatPhong);

							Phong phong = new Phong();
							phong.setMaPhong(maPhong);

							ChiTietPhieuDatPhong ctPdp = new ChiTietPhieuDatPhong();
							ctPdp.setPhieuDatPhong(pdp);
							ctPdp.setPhong(phong);

							ChiTietDichVu ct = new ChiTietDichVu();
							ct.setSoLuong(soLuong);
							ct.setChiTietPhieuDatPhong(ctPdp);
							ct.setNgayDat(ngayDat);
							ct.setPhong(phong);

							ChiTietComBo ctcb = new ChiTietComBo();
							ctcb.setSoLuong(soLuong);
							ctcb.setChiTietPhieuDatPhong(ctPdp);
							ctcb.setNgayDat(ngayDat);
							ctcb.setPhong(phong);

							boolean inserted = false;

							if (ma.startsWith("DV")) {
								DAO_ChiTietDichVu.xoaChiTietDichVu(ma, maPhieuDatPhong, maPhong);

								DichVu dv = new DichVu();
								dv.setMaDichVu(ma);
								ct.setDichVu(dv);

								inserted = DAO_ChiTietDichVu.themChiTietDichVu(ct);

							} else if (ma.startsWith("CB")) {
								DAO_ChiTietComBo.xoaChiTietCombo(ma, maPhieuDatPhong, maPhong);

								ComBoDichVu combo = new ComBoDichVu();
								combo.setMaComBo(ma);
								ctcb.setComBoDichVu(combo);

								inserted = DAO_ChiTietComBo.themChiTietCombo(ctcb);
							}

							if (!inserted) {
								allProcessed = false;
								break;
							}

						} catch (Exception ex) {
							ex.printStackTrace();
							allProcessed = false;
							break;
						}
					}

					if (!allProcessed)
						break;
				}

				if (allProcessed) {
					JOptionPane.showMessageDialog(null, "Đăng ký dịch vụ thành công!");
				} else {
					JOptionPane.showMessageDialog(null, "Đã xảy ra lỗi khi đăng ký dịch vụ.");
				}
			}
		});

	}

	// Hàm xử lý placeholder cho từng JTextField
	private void setupPlaceholder(JTextField textField, String placeholder) {
		textField.setText(placeholder);
		textField.setForeground(Color.GRAY);
		textField.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (textField.getText().equals(placeholder)) {
					SwingUtilities.invokeLater(textField::selectAll);
				}
			}
		});

		textField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				if (textField.getText().equals(placeholder)) {
					textField.setText("");
					textField.setForeground(Color.BLACK);
					SwingUtilities.invokeLater(textField::selectAll);
				}
			}

			@Override
			public void focusLost(FocusEvent e) {
				if (textField.getText().trim().isEmpty()) {
					textField.setText(placeholder);
					textField.setForeground(Color.GRAY);
				}
			}
		});
	}

	// Hàm cập nhật bảng dịch vụ dựa trên loại dịch vụ
	private void loadDataToTable(String loai, String search) {
		modelDichVu.setRowCount(0);
		DecimalFormat df = new DecimalFormat("#,### VND");

		DAO_DichVu daoDichVu = new DAO_DichVu();
		DAO_ComboDichVu daoCombo = new DAO_ComboDichVu();

		String keyword = removeVietnameseTone(search.toLowerCase().trim());

		// Dịch vụ
		if (loai.equals("Dich Vu") || loai.equals("Tất cả")) {
			List<DichVu> listDV = daoDichVu.layDanhSachTatCaDichVu();
			for (DichVu dv : listDV) {
				String tenDV = removeVietnameseTone(dv.getTenDichVu().toLowerCase());
				if (tenDV.contains(keyword)) {
					modelDichVu.addRow(new Object[] { dv.getMaDichVu(), "Dịch vụ", dv.getTenDichVu(),
							df.format(dv.getGiaDichVu()) });
				}
			}
		}

		// Combo
		if (loai.equals("ComBo Dich Vu") || loai.equals("Tất cả")) {
			List<ComBoDichVu> listCombo = daoCombo.getAllCombo();
			for (ComBoDichVu combo : listCombo) {
				String tenCombo = removeVietnameseTone(combo.getTenComBo().toLowerCase());
				if (tenCombo.contains(keyword)) {
					modelDichVu.addRow(new Object[] { combo.getMaComBo(), "Combo", combo.getTenComBo(),
							df.format(combo.getGiaTien()) });
				}
			}
		}
	}

	// Hàm bỏ dấu tiếng Việt
	public static String removeVietnameseTone(String str) {
		String temp = java.text.Normalizer.normalize(str, java.text.Normalizer.Form.NFD);
		java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
		return pattern.matcher(temp).replaceAll("").replace('đ', 'd').replace('Đ', 'D');
	}

	// Hàm load phòng đã đặt
	private void loadDataToTablePhong() {
		try {
			modelPhong.setRowCount(0);

			List<Object[]> dsPhong = DAO_PhieuDatPhong.getDanhSachPhongDaDat();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

			for (Object[] row : dsPhong) {
				modelPhong.addRow(new Object[] { row[0], row[1], row[2], row[3], row[4], sdf.format((Date) row[5]),
						sdf.format((Date) row[6]) });
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi tải danh sách phòng đã đặt: " + e.getMessage());
		}
	}

	// hàm cap nhân thông tin khách hàng
	private void doThongTinKhachTheoMaPhong(String maPhong, String maPhieuDatPhong) {
		KhachHang kh = DAO_KhachHang.getKhachHangTheoMaPhongVaPhieu(maPhong, maPhieuDatPhong);
		if (kh != null) {
			tfTenKhach.setText(kh.getTenKhachHang());
			tfSoDienThoai.setText(kh.getSoDienThoai());
			tfCMND.setText(kh.getSoCMND_Visa());
			tfDiaChi.setText(kh.getDiaChi());
		} else {
			tfTenKhach.setText("");
			tfSoDienThoai.setText("");
			tfCMND.setText("");
			tfDiaChi.setText("");
		}
	}

	// Hàm cập nhật bảng dịch vụ đã đặt
	private void capNhatDichVuDaChonTheoPhongVaPhieuDat(String maPhong, String maPhieuDatPhong) {
		DAO_ChiTietDichVu chiTietDichVuDAO = new DAO_ChiTietDichVu();
		DAO_ChiTietComBo chiTietComBoDAO = new DAO_ChiTietComBo();

		List<ChiTietDichVu> dsChiTiet = chiTietDichVuDAO.getChiTietDichVuTheoMaPhong(maPhong, maPhieuDatPhong);
		List<ChiTietComBo> dsChiTietCombo = chiTietComBoDAO.getChiTietComboTheoMaPhong(maPhong, maPhieuDatPhong);

		DecimalFormat df = new DecimalFormat("#,### VND");
		modelDichVuDaChon.setRowCount(0);

		// Thêm dịch vụ lẻ
		for (ChiTietDichVu ct : dsChiTiet) {
			DichVu dv = ct.getDichVu();
			Object[] rowData = new Object[] { dv.getMaDichVu(), dv.getTenDichVu(), df.format(dv.getGiaDichVu()),
					ct.getSoLuong(), df.format(ct.getSoLuong() * dv.getGiaDichVu()), "Dịch vụ" };
			modelDichVuDaChon.addRow(rowData);
		}

		// Thêm combo
		for (ChiTietComBo ctcb : dsChiTietCombo) {
			ComBoDichVu cb = ctcb.getComBoDichVu();
			Object[] rowData = new Object[] { cb.getMaComBo(), cb.getTenComBo(), df.format(cb.getGiaTien()),
					ctcb.getSoLuong(), df.format(ctcb.getSoLuong() * cb.getGiaTien()), "Combo" };
			modelDichVuDaChon.addRow(rowData);
		}
	}

	// Hàm cập nhật bảng dịch vụ với tìm kiếm
	private void updateTotalPrice(JTable tblDichVuDaChon, JLabel lblTongTien) {
		double total = 0.0;
		DefaultTableModel model = (DefaultTableModel) tblDichVuDaChon.getModel();

		for (int i = 0; i < model.getRowCount(); i++) {
			Object value = model.getValueAt(i, 4);
			if (value instanceof Number) {
				total += ((Number) value).doubleValue();
			} else if (value instanceof String) {
				try {
					String strValue = ((String) value).replaceAll("[^\\d]", "");
					total += Double.parseDouble(strValue);
				} catch (NumberFormatException e) {
				}
			}
		}

		DecimalFormat formatter = new DecimalFormat("#,###");
		lblTongTien.setText("Tổng tiền: " + formatter.format(total) + " VND");
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new DangKyDichVu().setVisible(true);
		});
	}
}
