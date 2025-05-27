package overlayUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;

import dao.DAO_KhachHang;
import dao.DAO_PhieuDatPhong;
import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_Phong;
import dao.DAO_LoaiPhong;
import entity.ChiTietPhieuDatPhong;
import entity.KhachHang;
import entity.LoaiPhong;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.net.URI;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class DatPhong extends JFrame {
	private JDateChooser toDate;
	private JDateChooser fromDate;
	private DefaultTableModel phongTrongModel;
	private java.util.List<Object[]> allPhongTrongData = new java.util.ArrayList<>();
	private JLabel tienDatCoc;
	private JTable tblPhongTrong;
	private JTable tblPhongChon;
	private JTextField tenKhach;
	private JTextField sdt;
	private JTextField diaChi;
	private JTextField soCMND;
	private JTextField soCCCD_SDT;
	private String placeholder;
	private JLabel tongNguoiO;
	private DefaultTableModel chonModel;
	private JPanel mainPanel;
	private JComboBox soNguoiCombo;
	private JComboBox soTreEmCombo;
	private JLabel soTreEmToiDa;
	private int tongSoTreCoTheO;

	public DatPhong(NhanVien eNhanVien) {
		setTitle("Đặt phòng");
		setSize(1200, 750);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		setResizable(false);
		setVisible(true);

		JLabel title = new JLabel("ĐẶT PHÒNG", SwingConstants.CENTER);
		title.setFont(new Font("Times New Roman", Font.CENTER_BASELINE, 20));
		title.setForeground(new Color(50, 100, 175));
		title.setBackground(new Color(23, 32, 42));
		title.setBounds(0, 10, 1200, 30);
		add(title);

		mainPanel = new JPanel();
		mainPanel.setLayout(null);
		mainPanel.setBackground(Color.WHITE);
		mainPanel.setBounds(40, 50, 1100, 650);
		add(mainPanel);

		JLabel infoRoomLabel = new JLabel("Thông tin phòng");
		infoRoomLabel.setBounds(20, 10, 150, 20);
		infoRoomLabel.setFont(new Font("Arial", Font.BOLD, 14));
		mainPanel.add(infoRoomLabel);

		Border purpleBorder = BorderFactory.createLineBorder(new Color(128, 0, 128), 2);

		JLabel fromLabel = new JLabel("Date");
		fromLabel.setBounds(30, 30, 30, 15);
		fromLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		fromLabel.setBackground(Color.WHITE);
		fromLabel.setOpaque(true);
		fromLabel.setForeground(Color.GRAY);
		mainPanel.add(fromLabel);

		Calendar cal = Calendar.getInstance();
		Date today = cal.getTime();
		cal.add(Calendar.DAY_OF_MONTH, 1);
		Date tomorrow = cal.getTime();

		fromDate = new JDateChooser(today);
		fromDate.setBounds(20, 40, 150, 30);
		fromDate.setLocale(Locale.getDefault());
		fromDate.setDateFormatString("dd/MM/yyyy");
		fromDate.setBorder(purpleBorder);
		fromDate.setMinSelectableDate(today);
		mainPanel.add(fromDate);

		JLabel fromTimeField = new JLabel("2h00pm");
		fromTimeField.setBounds(25, 68, 140, 20);
		fromTimeField.setFont(new Font("Arial", Font.PLAIN, 11));
		fromTimeField.setForeground(Color.GRAY);
		mainPanel.add(fromTimeField);

		JLabel toTextLabel = new JLabel("To");
		toTextLabel.setBounds(180, 42, 20, 20);
		mainPanel.add(toTextLabel);

		JLabel toLabel = new JLabel("Date");
		toLabel.setBounds(210, 30, 30, 15);
		toLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		toLabel.setBackground(Color.WHITE);
		toLabel.setOpaque(true);
		toLabel.setForeground(Color.GRAY);
		mainPanel.add(toLabel);

		toDate = new JDateChooser(tomorrow);
		toDate.setBounds(200, 40, 150, 30);
		toDate.setLocale(Locale.getDefault());
		toDate.setDateFormatString("dd/MM/yyyy");
		toDate.setBorder(purpleBorder);
		mainPanel.add(toDate);

		JLabel toTimeField = new JLabel("10h00am");
		toTimeField.setBounds(205, 68, 140, 20);
		toTimeField.setFont(new Font("Arial", Font.PLAIN, 11));
		toTimeField.setForeground(Color.GRAY);
		mainPanel.add(toTimeField);

		SimpleDateFormat timeFormat = new SimpleDateFormat("HH'h'mm'p'");

		JLabel soNguoiLabel = new JLabel("Số Người Lớn:");
		soNguoiLabel.setBounds(400, 30, 100, 20);
		mainPanel.add(soNguoiLabel);

		Integer[] soNguoiOptions = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		soNguoiCombo = new JComboBox<>(soNguoiOptions);
		soNguoiCombo.setEditable(true);
		soNguoiCombo.setBounds(400, 50, 100, 30);
		mainPanel.add(soNguoiCombo);

		JLabel soTreEmLabel = new JLabel("Số Trẻ Em:");
		soTreEmLabel.setBounds(520, 30, 100, 20);
		mainPanel.add(soTreEmLabel);

		Integer[] soTreEmOptions = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		soTreEmCombo = new JComboBox<>(soTreEmOptions);
		soTreEmCombo.setEditable(true);
		soTreEmCombo.setBounds(520, 50, 100, 30);
		mainPanel.add(soTreEmCombo);

		JLabel moTaLabel = new JLabel("Mô Tả:");
		moTaLabel.setBounds(650, 30, 100, 20);
		mainPanel.add(moTaLabel);

		JTextArea moTa = new JTextArea();
		moTa.setLineWrap(true);
		moTa.setWrapStyleWord(true);
		moTa.setBorder(BorderFactory.createLineBorder(Color.GRAY));

		String[] suggestions = { "Khách muốn phòng gần cửa sổ", "Yêu cầu thêm giường phụ", "Khách lưu trú dài hạn",
				"Không hút thuốc", "Check-in trễ sau 22h" };

		JPopupMenu suggestionMenu = new JPopupMenu();

		Runnable updateSuggestions = () -> {
			String text = moTa.getText().toLowerCase().trim();
			suggestionMenu.setVisible(false);
			suggestionMenu.removeAll();

			if (text.isEmpty())
				return;

			for (String suggest : suggestions) {
				if (suggest.toLowerCase().startsWith(text)) {
					JMenuItem item = new JMenuItem(suggest);
					item.addActionListener(e -> {
						String currentText = moTa.getText().trim();
						if (!currentText.isEmpty()) {
							if (!currentText.endsWith(","))
								currentText += ", ";
							moTa.setText(currentText + suggest);
						} else {
							moTa.setText(suggest);
						}
						suggestionMenu.setVisible(false);
					});
					suggestionMenu.add(item);
				}
			}

			if (suggestionMenu.getComponentCount() > 0) {
				try {
					Rectangle caretCoords = moTa.modelToView(moTa.getCaretPosition());
					suggestionMenu.show(moTa, caretCoords.x, caretCoords.y + 20);
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		};

		moTa.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
			public void insertUpdate(javax.swing.event.DocumentEvent e) {
				SwingUtilities.invokeLater(updateSuggestions);
			}

			public void removeUpdate(javax.swing.event.DocumentEvent e) {
				SwingUtilities.invokeLater(updateSuggestions);
			}

			public void changedUpdate(javax.swing.event.DocumentEvent e) {
			}
		});

		moTa.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mousePressed(java.awt.event.MouseEvent e) {
				if (e.isPopupTrigger())
					showMenu(e);
			}

			public void mouseReleased(java.awt.event.MouseEvent e) {
				if (e.isPopupTrigger())
					showMenu(e);
			}

			private void showMenu(java.awt.event.MouseEvent e) {
				suggestionMenu.setVisible(false);
				suggestionMenu.removeAll();
				for (String suggest : suggestions) {
					JMenuItem item = new JMenuItem(suggest);
					item.addActionListener(ae -> {
						String currentText = moTa.getText().trim();
						if (!currentText.isEmpty()) {
							if (!currentText.endsWith(","))
								currentText += ", ";
							moTa.setText(currentText + suggest);
						} else {
							moTa.setText(suggest);
						}
						suggestionMenu.setVisible(false);
					});
					suggestionMenu.add(item);
				}
				suggestionMenu.show(e.getComponent(), e.getX(), e.getY());
			}
		});

		JScrollPane moTaScroll = new JScrollPane(moTa);
		moTaScroll.setBounds(650, 50, 400, 60);
		mainPanel.add(moTaScroll);

		JLabel phongTrongLabel = new JLabel("Phòng trống");
		phongTrongLabel.setForeground(Color.BLUE);
		phongTrongLabel.setBounds(20, 90, 100, 30);
		mainPanel.add(phongTrongLabel);

		JComboBox<String> loaiPhong = new JComboBox<>(
				new String[] { "Tất cả", "Tiêu Chuẩn", "Cao Cấp", "Hạng Sang", "Thượng Hạng" });
		loaiPhong.setBounds(20, 120, 150, 30);
		mainPanel.add(loaiPhong);

		Font buttonFont = new Font("Arial", Font.BOLD, 13);
		Color mainColor = new Color(150, 100, 170);
		Color hoverColor = new Color(170, 120, 190);

		JButton btnThem = new JButton("Thêm phòng");
		btnThem.setBounds(190, 120, 130, 35);
		btnThem.setFont(buttonFont);
		btnThem.setForeground(Color.WHITE);
		btnThem.setBackground(mainColor);
		btnThem.setFocusPainted(false);
		btnThem.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));
		mainPanel.add(btnThem);

		JButton btnXoa = new JButton("Xóa phòng");
		btnXoa.setBounds(330, 120, 130, 35);
		btnXoa.setFont(buttonFont);
		btnXoa.setForeground(Color.WHITE);
		btnXoa.setBackground(mainColor);
		btnXoa.setFocusPainted(false);
		btnXoa.setBorder(BorderFactory.createLineBorder(mainColor, 1, true));
		mainPanel.add(btnXoa);

		MouseAdapter hoverEffect = new MouseAdapter() {
			public void mouseEntered(MouseEvent a) {
				a.getComponent().setBackground(hoverColor);
			}

			public void mouseExited(MouseEvent a) {
				a.getComponent().setBackground(mainColor);
			}
		};
		btnThem.addMouseListener(hoverEffect);
		btnXoa.addMouseListener(hoverEffect);

		String[] columnNames = { "Tên phòng", "Loại phòng", "Số người tối đa", "Giá phòng" };
		phongTrongModel = new DefaultTableModel(columnNames, 0);
		tblPhongTrong = new JTable(phongTrongModel);
		JScrollPane scrollPhongTrong = new JScrollPane(tblPhongTrong);
		scrollPhongTrong.setBounds(20, 160, 440, 250);
		mainPanel.add(scrollPhongTrong);

		JLabel phongDaChonLabel = new JLabel("Phòng đã chọn");
		phongDaChonLabel.setForeground(Color.BLUE);
		phongDaChonLabel.setBounds(500, 120, 150, 30);
		mainPanel.add(phongDaChonLabel);

		String[] chonColumnNames = { "Tên phòng", "Loại phòng", "Ngày đến", "Ngày đi", "Tiền phòng", "Mô tả" };
		chonModel = new DefaultTableModel(chonColumnNames, 0);
		tblPhongChon = new JTable(chonModel);
		tblPhongChon.getColumnModel().getColumn(1).setPreferredWidth(100);
		JScrollPane scrollPhongChon = new JScrollPane(tblPhongChon);
		scrollPhongChon.setBounds(500, 160, 570, 250);
		mainPanel.add(scrollPhongChon);

		tienDatCoc = new JLabel("Tiền đặt cọc: ...VND");
		tienDatCoc.setForeground(Color.BLUE);
		tienDatCoc.setBounds(525, 410, 200, 30);
		mainPanel.add(tienDatCoc);

		tongNguoiO = new JLabel("Số người lớn có thể ở: ... ");
		tongNguoiO.setForeground(Color.BLUE);
		tongNguoiO.setBounds(525, 430, 200, 30);
		mainPanel.add(tongNguoiO);

		soTreEmToiDa = new JLabel("Số trẻ có thể ở: ... ");
		soTreEmToiDa.setForeground(Color.BLUE);
		soTreEmToiDa.setBounds(525, 450, 200, 30);
		mainPanel.add(soTreEmToiDa);

		JLabel infoKhach = new JLabel("Thông tin khách hàng");
		infoKhach.setBounds(20, 415, 150, 30);
		infoKhach.setFont(new Font("Arial", Font.BOLD, 14));
		mainPanel.add(infoKhach);

		ImageIcon rawIcon = new ImageIcon("img\\kinhlup.png");
		Image scaledImage = rawIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon = new ImageIcon(scaledImage);

		JPanel textPanel = new JPanel(new BorderLayout());
		textPanel.setBounds(20, 445, 300, 30);
		textPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		textPanel.setBackground(Color.WHITE);

		JLabel searchIconLabel = new JLabel(scaledIcon);
		searchIconLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
		searchIconLabel.setHorizontalAlignment(SwingConstants.CENTER);
		searchIconLabel.setVerticalAlignment(SwingConstants.CENTER);

		soCCCD_SDT = new JTextField("Mã Khách Hàng");
		soCCCD_SDT.setForeground(Color.GRAY);
		soCCCD_SDT.setBorder(null);
		soCCCD_SDT.setBackground(Color.WHITE);
		soCCCD_SDT.setPreferredSize(new Dimension(300, 30));

		placeholder = "Tìm khách";

		soCCCD_SDT.addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				if (soCCCD_SDT.getText().equals(placeholder)) {
					soCCCD_SDT.setText("");
					soCCCD_SDT.setForeground(Color.BLACK);
				}
				SwingUtilities.invokeLater(() -> soCCCD_SDT.selectAll());
			}

			@Override
			public void focusLost(FocusEvent e) {
				if (soCCCD_SDT.getText().trim().isEmpty()) {
					soCCCD_SDT.setText(placeholder);
					soCCCD_SDT.setForeground(Color.GRAY);
				}
			}
		});

		soCCCD_SDT.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					searchCustomer(soCCCD_SDT.getText().trim());
				}
			}
		});

		textPanel.add(searchIconLabel, BorderLayout.WEST);
		textPanel.add(soCCCD_SDT, BorderLayout.CENTER);
		mainPanel.add(textPanel);

		int startX = 130, startY = 500, gap = 40, fieldWidth = 200, fieldHeight = 30, iconSize = 24;

		ImageIcon iconTen = new ImageIcon("img\\icon.png");
		ImageIcon resizedIconTen = new ImageIcon(
				iconTen.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		ImageIcon iconPhone = new ImageIcon("img\\phone.png");
		ImageIcon resizedIconPhone = new ImageIcon(
				iconPhone.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		ImageIcon iconDiaChi = new ImageIcon("img\\diaChi.png");
		ImageIcon resizedIconDiaChi = new ImageIcon(
				iconDiaChi.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));
		ImageIcon iconCMND = new ImageIcon("img\\cmnd.png");
		ImageIcon resizedIconCMND = new ImageIcon(
				iconCMND.getImage().getScaledInstance(iconSize, iconSize, Image.SCALE_SMOOTH));

		// Icon và TextField: Tên khách
		JLabel iconLabelTen = new JLabel(resizedIconTen);
		iconLabelTen.setBounds(startX - 35, startY, 30, 30);
		mainPanel.add(iconLabelTen);

		tenKhach = new JTextField();
		tenKhach.setBounds(startX, startY, fieldWidth, fieldHeight);
		setupPlaceholder(tenKhach, "Tên khách");
		mainPanel.add(tenKhach);

		// Icon và TextField: SĐT
		JLabel iconLabelSDT = new JLabel(resizedIconPhone);
		iconLabelSDT.setBounds(startX + fieldWidth + gap - 35, startY, 30, 30);
		mainPanel.add(iconLabelSDT);

		sdt = new JTextField();
		sdt.setBounds(startX + fieldWidth + gap, startY, fieldWidth, fieldHeight);
		setupPlaceholder(sdt, "Số điện thoại");
		mainPanel.add(sdt);

		// Icon và TextField: Địa chỉ
		JLabel iconLabelDiaChi = new JLabel(resizedIconDiaChi);
		iconLabelDiaChi.setBounds(startX + 2 * (fieldWidth + gap) - 35, startY, 30, 30);
		iconLabelDiaChi.setCursor(new Cursor(Cursor.HAND_CURSOR));
		mainPanel.add(iconLabelDiaChi);

		diaChi = new JTextField();
		diaChi.setBounds(startX + 2 * (fieldWidth + gap), startY, fieldWidth, fieldHeight);
		setupPlaceholder(diaChi, "Địa chỉ");
		mainPanel.add(diaChi);

		// Icon và TextField: CMND
		JLabel iconLabelCMND = new JLabel(resizedIconCMND);
		iconLabelCMND.setBounds(startX + 3 * (fieldWidth + gap) - 35, startY, 30, 30);
		mainPanel.add(iconLabelCMND);

		soCMND = new JTextField("Số CMND_Visa");
		soCMND.setBounds(startX + 3 * (fieldWidth + gap), startY, fieldWidth, fieldHeight);
		setupPlaceholder(soCMND, "Số CMND_Visa");
		mainPanel.add(soCMND);
		JButton btnDat = new JButton("Đặt phòng");
		btnDat.setFont(buttonFont);
		btnDat.setBounds(420, 575, 120, 40);
		btnDat.setBackground(new Color(0, 200, 0));
		btnDat.setForeground(Color.WHITE);
		mainPanel.add(btnDat);

		JButton btnHuy = new JButton("Hủy");
		btnHuy.setFont(buttonFont);
		btnHuy.setBounds(600, 575, 120, 40);
		btnHuy.setBackground(Color.RED);
		btnHuy.setForeground(Color.WHITE);
		mainPanel.add(btnHuy);

		loadDataToTablePhongTrong();

//------------------------------------------------------------LISTENNER-------------------------------------------------
		// Xử lý khi người dùng thay đổi fromDate
		fromDate.getDateEditor().addPropertyChangeListener("date", new PropertyChangeListener() {
			@Override
			public void propertyChange(PropertyChangeEvent evt) {
				Date selectedFromDate = fromDate.getDate();

				if (selectedFromDate != null) {
					// Cập nhật giờ/phút hiện tại vào fromDate
					Calendar now = Calendar.getInstance();
					Calendar selectedCal = Calendar.getInstance();
					selectedCal.setTime(selectedFromDate);
					selectedCal.set(Calendar.HOUR_OF_DAY, now.get(Calendar.HOUR_OF_DAY));
					selectedCal.set(Calendar.MINUTE, now.get(Calendar.MINUTE));
					selectedCal.set(Calendar.SECOND, 0);
					selectedCal.set(Calendar.MILLISECOND, 0);
					fromDate.setDate(selectedCal.getTime());

					// Thiết lập ngày tối thiểu cho toDate là fromDate + 1 ngày
					Calendar minToDate = (Calendar) selectedCal.clone();
					minToDate.add(Calendar.DATE, 1);
					toDate.setMinSelectableDate(minToDate.getTime());

					// Nếu toDate hiện tại nhỏ hơn ngày mới cho phép, thì cập nhật toDate
					if (toDate.getDate() == null || toDate.getDate().before(minToDate.getTime())) {
						toDate.setDate(minToDate.getTime());
					}

					// Tải lại dữ liệu phòng trống
					loadDataToTablePhongTrong();
				}
			}
		});

		// Xử lý khi người dùng thay đổi toDate
		toDate.getDateEditor().addPropertyChangeListener("date", new PropertyChangeListener() {
			@Override
			public void propertyChange(PropertyChangeEvent evt) {
				// Đảm bảo toDate không nhỏ hơn fromDate + 1 ngày
				Date from = fromDate.getDate();
				Date to = toDate.getDate();

				if (from != null && to != null) {
					Calendar fromCal = Calendar.getInstance();
					fromCal.setTime(from);

					Calendar minToDate = (Calendar) fromCal.clone();
					minToDate.add(Calendar.DATE, 1);

					if (to.before(minToDate.getTime())) {
						toDate.setDate(minToDate.getTime());
					}
				}

				// Tải lại dữ liệu phòng trống
				loadDataToTablePhongTrong();
			}
		});

		// xử lý thêm phòng vào bảng
		loaiPhong.addActionListener(e -> {
			String selectedLoaiPhong = loaiPhong.getSelectedItem().toString();
			DefaultTableModel model = (DefaultTableModel) tblPhongTrong.getModel();
			model.setRowCount(0);
			for (Object[] row : allPhongTrongData) {
				String loai = row[1].toString();
				if (selectedLoaiPhong.equals("Tất cả") || loai.contains(selectedLoaiPhong)) {
					model.addRow(row);
				}
			}
		});

		btnThem.addActionListener(e -> {
		    if (!kiemTraThongTinDatPhong()) {
		        return;
		    }

		    int selectedRow = tblPhongTrong.getSelectedRow();
		    if (selectedRow == -1) {
		        JOptionPane.showMessageDialog(this, "Vui lòng chọn một phòng trong danh sách!", "Thông báo",
		                JOptionPane.WARNING_MESSAGE);
		        return;
		    }

		    // Lấy thông tin phòng được chọn
		    String tenPhong = tblPhongTrong.getValueAt(selectedRow, 0).toString();
		    String loaiPhongChon = tblPhongTrong.getValueAt(selectedRow, 1).toString();
		    
		    // Kiểm tra xem phòng đã có trong danh sách chọn chưa
		    if (kiemTraPhongDaChon(tenPhong)) {
		        JOptionPane.showMessageDialog(this, "Phòng " + tenPhong + " đã được chọn trước đó!", "Cảnh báo",
		                JOptionPane.WARNING_MESSAGE);
		        return;
		    }

		    // Lấy thông tin số người
		    int soNguoiLon = Integer.parseInt(soNguoiCombo.getSelectedItem().toString());
		    int soTreEmComboBox = Integer.parseInt(soTreEmCombo.getSelectedItem().toString());
		    
		    // Kiểm tra tổng số người ở hiện tại trong các phòng đã chọn
		    int tongNguoiHienTai = tinhTongNguoiO(tblPhongChon);
		    
		    if(soTreEmComboBox > tongSoTreCoTheO) {
		    	soNguoiLon = soNguoiLon + soTreEmComboBox - tongSoTreCoTheO;
		    }
		    
		    // Nếu đã đủ chỗ cho số người mong muốn, hỏi người dùng có muốn tiếp tục thêm không
		    if (tongNguoiHienTai >= soNguoiLon) {
		        int confirm = JOptionPane.showConfirmDialog(this, 
		                "Bạn đã đủ phòng cho " + soNguoiLon + " người lớn và "+ soTreEmComboBox + " trẻ em. Bạn có muốn thêm phòng này không?",
		                "Xác nhận thêm phòng", JOptionPane.YES_NO_OPTION);
		        if (confirm != JOptionPane.YES_OPTION) {
		            return;
		        }
		    }

		    Date ngayDen = fromDate.getDate();
		    Date ngayDi = toDate.getDate();

		    if (ngayDen == null || ngayDi == null) {
		        JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày đến và ngày đi!", "Lỗi",
		                JOptionPane.ERROR_MESSAGE);
		        return;
		    }

		    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		    String ngayDenStr = sdf.format(ngayDen);
		    String ngayDiStr = sdf.format(ngayDi);

		    String moTaPhieuDatPong = moTa.getText().trim();

		    // Tính số đêm
		    LocalDate startDate = ngayDen.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		    LocalDate endDate = ngayDi.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		    long soDem = ChronoUnit.DAYS.between(startDate, endDate);

		    // Tính tiền phòng
		    String giaStr = tblPhongTrong.getValueAt(selectedRow, 3).toString();
		    try {
		        giaStr = giaStr.replace(",", "").replace("đ", "").trim();
		        double giaPhong = Double.parseDouble(giaStr);
		        double tienPhong = giaPhong * soDem;
		        String formattedTienPhong = String.format("%,.0fđ", tienPhong);

		        // Thêm vào bảng phòng chọn
		        DefaultTableModel model = (DefaultTableModel) tblPhongChon.getModel();
		        model.addRow(new Object[] { tenPhong, loaiPhongChon, ngayDenStr, ngayDiStr, formattedTienPhong,
		                moTaPhieuDatPong });
		        
		        // Cập nhật thông tin tiền cọc và số người
		        double TongTienPhong = tinhTongTienPhong(tblPhongChon);
		        String formattedTongDatCoc = String.format("%,.0f", TongTienPhong / 2).replace(",", ".");
		        tienDatCoc.setText("Tiền đặt cọc: " + formattedTongDatCoc + " VND");
		        
		        int tongSoKhachO = tinhTongNguoiO(tblPhongChon);
		        tongNguoiO.setText("Số người lớn tối đa: " + tongSoKhachO);

		        JOptionPane.showMessageDialog(this, "Đã thêm phòng vào danh sách đặt!", "Thành công",
		                JOptionPane.INFORMATION_MESSAGE);
		        
		        // Không cho chọn ngày khác nếu đã chọn phòng
		        setChonNgay();
		    } catch (NumberFormatException ex) {
		        tienDatCoc.setText("Tiền đặt cọc: Không xác định");
		        JOptionPane.showMessageDialog(this, "Giá phòng không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
		    }
		});

		btnXoa.addActionListener(e -> {
			int selectedRow = tblPhongChon.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng cần xoá trong danh sách!", "Thông báo",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xoá phòng này?", "Xác nhận",
					JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				DefaultTableModel model = (DefaultTableModel) tblPhongChon.getModel();
				model.removeRow(selectedRow);
				JOptionPane.showMessageDialog(this, "Đã xoá phòng khỏi danh sách đặt!", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
				// Không cho chọn ngày nếu đã chọn phòng
				setChonNgay();
				// Cập nhật tiền đặt cọc dựa trên dòng được chọn trong tblPhongTrong
				int newSelectedRow = tblPhongTrong.getSelectedRow();
				if (newSelectedRow != -1) {
					try {
						// tính và hiển thị tiền đặt cọc
						double TongTienPhong = tinhTongTienPhong(tblPhongChon);
						String formattedTongDatCoc = String.format("%,.0f", TongTienPhong / 2).replace(",", ".");
						tienDatCoc.setText("Tiền đặt cọc: " + formattedTongDatCoc + " VND");
						// hiển thị thông tin tổng số khách
						int tongSoKhachO = tinhTongNguoiO(tblPhongChon);
						tongNguoiO.setText("Số người lớn tối đa: " + tongSoKhachO);

					} catch (NumberFormatException ex) {
						tienDatCoc.setText("Tiền đặt cọc: Không xác định");
						JOptionPane.showMessageDialog(this, "Giá phòng không hợp lệ sau khi xóa!", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
					}
				} else {
					tienDatCoc.setText("Tiền đặt cọc: ...VND");
				}
			}
		});

		iconLabelDiaChi.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					Desktop.getDesktop().browse(new URI("https://www.google.com/maps"));
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});

		btnDat.addActionListener(e -> {
			try {
				xuLyDatPhong(eNhanVien);

			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});

		btnHuy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Window window = SwingUtilities.getWindowAncestor(mainPanel);
				if (window != null) {
					window.dispose();
				}
			}
		});

	}

	private void xuLyDatPhong(NhanVien eNhanVien) throws SQLException {
		if (!kiemTraDuLieuNhap()) {
			return;
		}
		int soNguoiLon = (int) soNguoiCombo.getSelectedItem();
		int soTreEm = (int) soTreEmCombo.getSelectedItem();
		 // Kiểm tra đã đủ phòng chưa
	    if (!kiemTraDuPhong(tblPhongChon, soNguoiLon, soTreEm)) {
	        JOptionPane.showMessageDialog(mainPanel, "Chưa đủ phòng cho khách!", "Cảnh báo",
	        		JOptionPane.WARNING_MESSAGE);
	        return; 
	    }
		// Lấy thông tin khách hàng
		KhachHang khachHang = DAO_KhachHang.getKhachHangTheoCCCD(soCMND.getText().trim());
		if (khachHang == null) {
			xuLyThemKhachHang();
		}
		khachHang = DAO_KhachHang.getKhachHangTheoCCCD(soCMND.getText().trim());

		LocalDateTime now = LocalDateTime.now();
		int rowCount = chonModel.getRowCount();

		if (rowCount == 0) {
			JOptionPane.showMessageDialog(mainPanel, "Vui lòng chọn ít nhất một phòng", "Cảnh báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Lấy thông tin loại phòng từ phòng đầu tiên
		String tenPhongDauTien = (String) chonModel.getValueAt(0, 0);
		Phong phongDauTien = new DAO_Phong().timPhongTheoTenPhong(tenPhongDauTien);
		if (phongDauTien == null) {
			JOptionPane.showMessageDialog(mainPanel, "Không tìm thấy thông tin phòng", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		LoaiPhong loaiPhong = phongDauTien.getLoaiPhong();
		if (loaiPhong == null) {
			JOptionPane.showMessageDialog(mainPanel, "Không tìm thấy thông tin loại phòng", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		// Tạo mã phiếu đặt phòng
		String maPhieuDatPhong = new DAO_PhieuDatPhong().generateMaPhieuDatPhong(rowCount, loaiPhong.getMaLoaiPhong());

		// Thêm phiếu đặt phòng
		boolean kqThemPhieu = new DAO_PhieuDatPhong().themPhieuDatPhong(maPhieuDatPhong, eNhanVien.getMaNhanVien(),
				khachHang.getMaKhachHang(), now, "0", soNguoiLon, soTreEm);

		if (!kqThemPhieu) {
			JOptionPane.showMessageDialog(mainPanel, "Thêm phiếu đặt phòng thất bại", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Thêm chi tiết phiếu đặt phòng
		boolean kqThemChiTietPhieu = false;
		for (int i = 0; i < rowCount; i++) {
			String tenPhong = (String) chonModel.getValueAt(i, 0);
			Phong phong = new DAO_Phong().timPhongTheoTenPhong(tenPhong);

			LocalDateTime ngayDen = fromDate.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()
					.withHour(14).withMinute(0).withSecond(0);
			LocalDateTime ngayDi = toDate.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()
					.withHour(10).withMinute(0).withSecond(0);

			// Xử lý chuyển đổi tiền phòng an toàn
			double tienPhong;
			String moTaPhieuDatPhong = chonModel.getValueAt(i, 5).toString();
			try {
				String tienPhongStr = chonModel.getValueAt(i, 4).toString();
				tienPhong = Double.parseDouble(tienPhongStr.replaceAll("[^\\d.]", ""));
				tienPhong = tienPhong / 2;
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(mainPanel, "Giá tiền phòng không hợp lệ tại dòng " + (i + 1), "Lỗi",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			System.out.println(tienPhong);

			try {
				kqThemChiTietPhieu = new DAO_ChiTietPhieuDatPhong().themChiTietPhieuDatPhong(maPhieuDatPhong,
						phong.getMaPhong(), ngayDen, ngayDi, tienPhong, moTaPhieuDatPhong);
				System.out.println(kqThemChiTietPhieu);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		if (!kqThemChiTietPhieu) {
			// Nếu thêm chi tiết thất bại, xóa phiếu đã tạo để đảm bảo tính toàn vẹn dữ liệu
			new DAO_PhieuDatPhong().xoaPhieuDatPhong(maPhieuDatPhong);
			JOptionPane.showMessageDialog(mainPanel, "Thêm chi tiết đặt phòng thất bại!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		JOptionPane.showMessageDialog(mainPanel, "Đặt phòng thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
		dispose();
		PhieuDatPhong phieuDatPhongDuocThem = new DAO_PhieuDatPhong().timPhieuDatPhongTheoMa(maPhieuDatPhong);
		new PhieuNhanPhong(phieuDatPhongDuocThem);
		// Có thể thêm code để làm mới form hoặc thực hiện các thao tác sau khi đặt
		// phòng thành công
	}

	private ArrayList<Phong> getPhongData() {
		try {
			DAO_Phong phongDAO = new DAO_Phong();
			LocalDateTime ngayDen = fromDate.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
			LocalDateTime ngayDi = toDate.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
			return phongDAO.getPhongTrong(ngayDen, ngayDi);
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	private void loadDataToTablePhongTrong() {
		phongTrongModel.setRowCount(0);
		allPhongTrongData.clear();
		ArrayList<Phong> phongTrong = getPhongData();
		for (Phong phong : phongTrong) {
			Double giaPhong = phong.getLoaiPhong().getGiaPhong();
			String giaPhongStr = (giaPhong != null) ? String.format("%,.0fđ", giaPhong) : "N/A";
			Object[] row = new Object[] { phong.getTenPhong(), phong.getLoaiPhong().getTenLoaiPhong(),
					phong.getLoaiPhong().getSoNguoiO(), giaPhongStr };
			allPhongTrongData.add(row);
			phongTrongModel.addRow(row);
		}

		if (phongTrongModel.getRowCount() > 0) {
			tblPhongTrong.setRowSelectionInterval(0, 0);
		} else {
			tienDatCoc.setText("Tiền đặt cọc: ...VND");
		}
	}

	public double tinhTongTienPhong(JTable table) {
		double tongTien = 0;
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		int rowCount = model.getRowCount();

		for (int i = 0; i < rowCount; i++) {
			String tienPhongStr = model.getValueAt(i, 4).toString(); // Lấy chuỗi tiền phòng tại cột 6 (index 5)
			try {
				// Loại bỏ dấu chấm và ký hiệu đ, chuyển thành số
				tienPhongStr = tienPhongStr.replace(",", "").replace("đ", "").trim();
				double tienPhong = Double.parseDouble(tienPhongStr);
				tongTien += tienPhong;
			} catch (NumberFormatException ex) {
				System.err.println("Lỗi định dạng tiền phòng tại dòng " + i + ": " + tienPhongStr);
				// Bỏ qua dòng này hoặc xử lý tùy theo yêu cầu
			}
		}
		return tongTien;
	}

	public int tinhTongNguoiO(JTable table) {
		int tongNguoiO = 0;
		tongSoTreCoTheO = 0;
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		int rowCount = model.getRowCount();

		for (int i = 0; i < rowCount; i++) {
			// int nguoiO = (int) model.getValueAt(i, 2); // Lấy chuỗi tiền phòng tại cột 6
			// (index 5)
			Phong phongDat = null;
			try {
				phongDat = new DAO_Phong().timPhongTheoTenPhong(model.getValueAt(i, 0).toString());
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			tongNguoiO += phongDat.getLoaiPhong().getSoNguoiO();
			tongSoTreCoTheO += 2;

		}
		soTreEmToiDa.setText("Số trẻ tối đa: " + tongSoTreCoTheO);
		return tongNguoiO;
	}

	private boolean kiemTraDuPhong(JTable tblPhongChon, int soNguoiLon, int soTreEm) {
		int soNguoiLonToiDa = tinhTongNguoiO(tblPhongChon);
	    
	    // Kiểm tra điều kiện đủ phòng
	    boolean duChoNguoiLon = (soNguoiLonToiDa >= soNguoiLon);
	    boolean duChoTreEm = (tongSoTreCoTheO >= soTreEm);
	    
	    return duChoNguoiLon && duChoTreEm;
	}
	
	
	// Hàm kiểm tra phòng đã có trong danh sách chọn chưa
	private boolean kiemTraPhongDaChon(String tenPhong) {
	    DefaultTableModel model = (DefaultTableModel) tblPhongChon.getModel();
	    for (int i = 0; i < model.getRowCount(); i++) {
	        if (model.getValueAt(i, 0).toString().equals(tenPhong)) {
	            return true;
	        }
	    }
	    return false;
	}
	
	private boolean kiemTraDuLieuNhap() {
		if(!kiemTraThongTinDatPhong()) {
			return false;
		}
		if (tblPhongTrong.getSelectedRow() == -1) {
			JOptionPane.showMessageDialog(mainPanel, "Vui lòng chọn một phòng.");
			return false;
		}
		if (tenKhach.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(mainPanel, "Tên khách hàng không được để trống.");
			return false;
		}

		String sdtText = sdt.getText().trim();
		if (sdtText.length() != 10 || !(sdtText.startsWith("03") || sdtText.startsWith("05") || sdtText.startsWith("07")
				|| sdtText.startsWith("08") || sdtText.startsWith("09"))) {
			JOptionPane.showMessageDialog(mainPanel,
					"Số điện thoại phải có 10 ký tự và bắt đầu bằng các đầu số 03, 05, 07, 08, hoặc 09.");
			return false;
		}

		if (diaChi.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(mainPanel, "Địa chỉ không được để trống.");
			return false;
		}

		if (soCMND.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(mainPanel, "Số CMND/CCCD không được để trống.");
			return false;
		}

		return true;
	}

	private boolean kiemTraThongTinDatPhong() {
		if (fromDate.getDate() == null || toDate.getDate() == null) {
			JOptionPane.showMessageDialog(mainPanel, "Vui lòng chọn ngày đến và ngày đi.");
			return false;
		}

		if (fromDate.getDate().after(toDate.getDate())) {
			JOptionPane.showMessageDialog(mainPanel, "Ngày đến không thể sau ngày đi.");
			return false;
		}

		if ((int) soNguoiCombo.getSelectedItem() < 1) {
			JOptionPane.showMessageDialog(mainPanel, "Vui lòng chọn số người.");
			return false;
		}
		return true;
	}

	public String[] getDanhSachTenPhongChon(JTable table) {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		int rowCount = model.getRowCount();
		String[] dsTenPhongChon = new String[rowCount];

		for (int i = 0; i < rowCount; i++) {
			String tenPhong = (String) model.getValueAt(i, 0); // Assuming room name is in the first column (index 0)
			dsTenPhongChon[i] = tenPhong;
		}
		return dsTenPhongChon;
	}

	private void setChonNgay() {
		if (chonModel.getRowCount() > 0) {
			toDate.setEnabled(false);
			fromDate.setEnabled(false);
		} else {
			toDate.setEnabled(true);
			fromDate.setEnabled(true);
		}
	}

	// Method to handle customer search
	private void searchCustomer(String searchText) {
		if (searchText.equals("") || searchText.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Hãy nhập thông tin khách hàng!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			KhachHang khachHang = null;

			// Try phone number first (assuming phone numbers are all digits)
			if (searchText.matches("\\d+")) {
				khachHang = DAO_KhachHang.getKhachHangTheoSDT(searchText);
			}

			// If not found by phone or input isn't numeric, try CCCD
			if (khachHang == null) {
				khachHang = DAO_KhachHang.getKhachHangTheoCCCD(searchText);
			}

			if (khachHang != null) {
				// Update your UI with the found customer
				displayCustomerInfo(khachHang);
			} else {
				JOptionPane.showMessageDialog(null, "Không tìm thấy khách hàng với thông tin đã nhập", "Thông báo",
						JOptionPane.WARNING_MESSAGE);
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi tìm kiếm khách hàng: " + ex.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	// Method to display customer information
	private void displayCustomerInfo(KhachHang kh) {
		tenKhach.setText(kh.getTenKhachHang());
		sdt.setText(kh.getSoDienThoai());
		;
		diaChi.setText(kh.getDiaChi());
		soCMND.setText(kh.getSoCMND_Visa());
	}

	// Xử lý sự kiện thêm khách hàng
	private void xuLyThemKhachHang() {
		String tenKH = tenKhach.getText().trim();
		String sdtKH = sdt.getText().trim();
		String diaChiKH = diaChi.getText().trim();
		String cccdKH = soCMND.getText().trim();

		try {
			// Validate dữ liệu
			if (tenKH.isEmpty())
				throw new Exception("Tên khách hàng không được để trống");
			if (sdtKH.isEmpty())
				throw new Exception("Số điện thoại không được để trống");
			if (!sdtKH.matches("^(03|05|07|08|09)\\d{8}$")) {
				throw new Exception("Số điện thoại phải hợp lệ (VD: 03x, 05x, ...)");
			}
			if (diaChiKH.isEmpty()) {
				throw new Exception("Địa chỉ không được để trống");
			}
			if (cccdKH.isEmpty())
				throw new Exception("CCCD không được để trống");
			if (!cccdKH.matches("^\\d{9,12}$")) {
				throw new Exception("CCCD phải có từ 9 đến 12 chữ số");
			}

			// Gọi DAO xử lý thêm
			boolean result = DAO_KhachHang.insertKhachHang(tenKH, diaChiKH, sdtKH, cccdKH);
			if (!result) {
				JOptionPane.showMessageDialog(this, "Thêm khách hàng thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void setupPlaceholder(JTextField textField, String placeholder) {
		textField.setText(placeholder);

		textField.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (textField.getText().equals(placeholder)) {
					textField.selectAll();
				}
			}
		});

		textField.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				if (textField.getText().trim().isEmpty()) {
					textField.setText(placeholder);
				}
			}
		});
	}

	public static void main(String[] args) {
		NhanVien nhanVien = new NhanVien("QL2501");
		SwingUtilities.invokeLater(() -> new DatPhong(nhanVien));
	}
}