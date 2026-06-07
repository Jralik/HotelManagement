package gui;

import com.toedter.calendar.JDateChooser;

import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDonHoanTien;
import dao.DAO_PhieuDatPhong;
import dao.DAO_Phong;
import overlayUI.ChinhSuaDatPhong;
import overlayUI.DangKyDichVu;
import overlayUI.DatPhong;
import overlayUI.HoaDonHoanTien_UI;
import entity.ChiTietPhieuDatPhong;
import entity.NhanVien;
import entity.PhieuDatPhong;
import entity.Phong;
import entity.HoaDonHoanTien;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class QuanLyDatPhong extends JPanel {

	private JDateChooser dateChooser1;
	private JDateChooser dateChooser2;
	private JPanel selectedRoomPanel = null;
	private JComboBox<String> cboLoaiPhong;
	private JComboBox<String> cboSoNguoi;
	private JButton btnRefresh;
	private JButton btnSearch;
	private JScrollPane scrollPane;
	private JPanel mainContentPanel;
	private List<ChiTietPhieuDatPhong> dsPhongDaDat;
	private JButton btnDatPhong;
	private JButton btnHuyPhong;
	private JButton btnChinhSua;
	private JButton btnDangKyDichVu;
	private Phong selectedPhong;
	private List<ChiTietPhieuDatPhong> dsPhongSapHuy;

	public QuanLyDatPhong(NhanVien eNhanVien) {
		setLayout(new BorderLayout());

		// Panel chọn ngày và bộ lọc
		JPanel topPanel = new JPanel(new GridBagLayout());
		topPanel.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 10, 5, 10);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Date pickers
		// Tạo date
		Calendar cal = Calendar.getInstance();
		Date today = cal.getTime();
		cal.add(Calendar.DAY_OF_MONTH, 1);
		Date tomorrow = cal.getTime();

		gbc.gridx = 0;
		topPanel.add(new JLabel("Ngày đến:"), gbc);
		gbc.gridx = 1;
		topPanel.add(dateChooser1 = new JDateChooser(today), gbc);
		dateChooser1.setPreferredSize(new Dimension(150, 25));

		gbc.gridx = 2;
		topPanel.add(new JLabel("Ngày Đi:"), gbc);
		gbc.gridx = 3;
		topPanel.add(dateChooser2 = new JDateChooser(tomorrow), gbc);
		dateChooser2.setPreferredSize(new Dimension(150, 25));

		gbc.gridx = 4;
		topPanel.add(btnSearch = new JButton("🔍"), gbc); // nút lọc

		gbc.gridx = 5;
		topPanel.add(btnRefresh = new JButton("⟳"), gbc); // nút refresh
		// Loại phòng
		gbc.gridx = 0;
		gbc.gridy = 1;
		topPanel.add(new JLabel("Loại phòng:"), gbc);
		gbc.gridx = 1;
		topPanel.add(cboLoaiPhong = new JComboBox<>(
				new String[] { "Tất cả", "Tiêu Chuẩn", "Cao Cấp", "Hạng Sang", "Thượng Hạng" }),
				gbc);

		// Số người
		gbc.gridx = 2;
		topPanel.add(new JLabel("Số người:"), gbc);
		gbc.gridx = 3;
		topPanel.add(cboSoNguoi = new JComboBox<>(new String[] { "Tất cả", "1", "2", "3", "4", "5" }), gbc);

		add(topPanel, BorderLayout.NORTH);

		// Panel trung tâm với scrollbar
		mainContentPanel = new JPanel(new BorderLayout()); 
		mainContentPanel.setBackground(Color.WHITE);

		// Thêm tiêu đề
		JPanel tieuDe = new JPanel();
		tieuDe.setBackground(Color.white);
		JLabel danhSachLabel = new JLabel("Danh sách phòng");
		danhSachLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		danhSachLabel.setFont(new Font("Arial", Font.BOLD, 18));
		tieuDe.add(danhSachLabel);
		mainContentPanel.add(tieuDe, BorderLayout.NORTH);

		// Thêm legend
		JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
		legend.add(createLegendItem(new Color(144, 238, 144), "Trống"));
		legend.add(createLegendItem(new Color(220, 220, 220), "Đã đặt"));
		legend.add(createLegendItem(new Color(255, 182, 193), "Đang ở"));
		legend.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
		legend.setBackground(Color.WHITE);
		mainContentPanel.add(legend, BorderLayout.SOUTH);

		// Panel chứa nội dung chính (sẽ scroll)
		JPanel contentPanel = new JPanel();
		contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
		contentPanel.setBackground(Color.WHITE);

		// Tạo scroll pane
		scrollPane = new JScrollPane(contentPanel);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setBorder(BorderFactory.createEmptyBorder());
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);

		// Lấy dữ liệu phòng
		ArrayList<Phong> dsPhong = getPhongData();

		// Tạo panel cho từng tầng
		int currentFloor = -1;
		JPanel floorPanel = null;
		int roomCountInFloor = 0;

		for (Phong phong : dsPhong) {
			if (phong.getSoTang() != currentFloor) {
				currentFloor = phong.getSoTang();
				roomCountInFloor = 0;

				// Thêm khoảng cách giữa các tầng
				contentPanel.add(Box.createVerticalStrut(15));

				// Panel tiêu đề tầng
				JPanel floorHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
				floorHeader.setBackground(Color.WHITE);
				JLabel floorLabel = new JLabel("Tầng " + currentFloor);
				floorLabel.setFont(new Font("Arial", Font.BOLD, 14));
				floorHeader.add(floorLabel);
				contentPanel.add(floorHeader);

				// Panel chứa các phòng của tầng (sử dụng GridLayout)
				floorPanel = new JPanel(new GridLayout(0, 10, 5, 5)); // 10 cột, khoảng cách 10px
				floorPanel.setBackground(Color.WHITE);
				floorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
				contentPanel.add(floorPanel);
			}

			// Thêm phòng vào tầng
			floorPanel.add(createRoomPanel(phong));
			roomCountInFloor++;
		}

		// Thêm panel trống nếu số phòng lẻ để căn chỉnh layout
		if (floorPanel != null && roomCountInFloor % 5 != 0) {
			int emptySlots = 5 - (roomCountInFloor % 5);
			for (int i = 0; i < emptySlots; i++) {
				floorPanel.add(new JPanel()); // Panel trống
			}
		}

		mainContentPanel.add(scrollPane, BorderLayout.CENTER);
		add(mainContentPanel, BorderLayout.CENTER);

		// Nút chức năng
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		buttonPanel.setBackground(Color.WHITE);

		btnDatPhong = new JButton("Đặt phòng");
		btnHuyPhong = new JButton("Hủy Đặt Phòng");
		btnChinhSua = new JButton("Chỉnh sửa đặt phòng");
		btnDangKyDichVu = new JButton("Đăng ký dịch vụ");

		JButton[] buttons = { btnDatPhong, btnHuyPhong, btnChinhSua, btnDangKyDichVu };
		for (JButton btn : buttons) {
			Dimension size = btn.getPreferredSize();
			btn.setPreferredSize(new Dimension(size.width + 20, 40));
			btn.setBackground(new Color(40, 60, 80));
			btn.setFont(new Font("Arial", Font.BOLD, 13));
			btn.setForeground(Color.WHITE);
			btn.setFocusPainted(false);
			buttonPanel.add(btn);
		}
		add(buttonPanel, BorderLayout.SOUTH);

		// Thêm sự kiện nút
		btnDatPhong.addActionListener(e -> {
			// Giao diện Đặt phòng (nếu có)
			DatPhong datPhongUI = new DatPhong(eNhanVien);
			datPhongUI.setVisible(true);
			datPhongUI.setLocationRelativeTo(null);
		});

		btnHuyPhong.addActionListener( e -> xuLyHuyPhong(eNhanVien));
		
		btnChinhSua.addActionListener(e -> {
			xuLyChinhSuaPhieu();
		});

		btnDangKyDichVu.addActionListener(e -> {
			// Giao diện Đăng ký dịch vụ
			DangKyDichVu dangKyDichVuUI = new DangKyDichVu();
			dangKyDichVuUI.setVisible(true);
			dangKyDichVuUI.setLocationRelativeTo(null);
		});

		// listener DateChooser
		//dateChooser1.setMinSelectableDate(today);
		//dateChooser2.setMinSelectableDate(tomorrow);

		// Xử lý khi người dùng thay đổi fromDate
		dateChooser1.getDateEditor().addPropertyChangeListener("date", new PropertyChangeListener() {
			@Override
			public void propertyChange(PropertyChangeEvent evt) {
				Date selectedFromDate = dateChooser1.getDate();

				if (selectedFromDate != null) {
					// Cập nhật giờ/phút hiện tại vào fromDate
					Calendar now = Calendar.getInstance();
					Calendar selectedCal = Calendar.getInstance();
					selectedCal.setTime(selectedFromDate);
					selectedCal.set(Calendar.HOUR_OF_DAY, now.get(Calendar.HOUR_OF_DAY));
					selectedCal.set(Calendar.MINUTE, now.get(Calendar.MINUTE));
					selectedCal.set(Calendar.SECOND, 0);
					selectedCal.set(Calendar.MILLISECOND, 0);
					dateChooser1.setDate(selectedCal.getTime());

					// Thiết lập ngày tối thiểu cho toDate là fromDate + 1 ngày
					Calendar minToDate = (Calendar) selectedCal.clone();
					minToDate.add(Calendar.DATE, 1);
					dateChooser2.setMinSelectableDate(minToDate.getTime());

					// Nếu toDate hiện tại nhỏ hơn ngày mới cho phép, thì cập nhật toDate
					if (dateChooser2.getDate() == null || dateChooser2.getDate().before(minToDate.getTime())) {
						dateChooser2.setDate(minToDate.getTime());
					}
				}
			}
		});

		// Xử lý khi người dùng thay đổi toDate
		dateChooser2.getDateEditor().addPropertyChangeListener("date", new PropertyChangeListener() {
			@Override
			public void propertyChange(PropertyChangeEvent evt) {
				// Đảm bảo toDate không nhỏ hơn fromDate + 1 ngày
				Date from = dateChooser1.getDate();
				Date to = dateChooser2.getDate();

				if (from != null && to != null) {
					Calendar fromCal = Calendar.getInstance();
					fromCal.setTime(from);

					Calendar minToDate = (Calendar) fromCal.clone();
					minToDate.add(Calendar.DATE, 1);

					if (to.before(minToDate.getTime())) {
						dateChooser2.setDate(minToDate.getTime());
					}
				}
			}
		});
		
		btnSearch.addActionListener(e -> searchPhong());
		btnRefresh.addActionListener(e -> refreshDuLieuPhong());
		
	}

	// Lấy thông tin phòng
	private ArrayList<Phong> getPhongData() {
		try {
			DAO_Phong phongDAO = new DAO_Phong();
			LocalDateTime ngayDen = dateChooser1.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);
			LocalDateTime ngayDi = dateChooser2.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(23);

			ArrayList<Phong> dsPhong = phongDAO.getAllPhongVoiTrangThaiGiuaCacNgay(ngayDen, ngayDi);

			// Sắp xếp phòng theo tầng và tên phòng
			dsPhong.sort((p1, p2) -> {
				int tangCompare = Integer.compare(p1.getSoTang(), p2.getSoTang());
				if (tangCompare != 0)
					return tangCompare;
				return p1.getTenPhong().compareTo(p2.getTenPhong());
			});

			return dsPhong;
		} catch (SQLException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	private JPanel createRoomPanel(Phong phong) {
		JPanel room = new JPanel(new BorderLayout());
	    room.setPreferredSize(new Dimension(100, 100));
	    room.setMinimumSize(new Dimension(100, 100));
	    room.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

	    // Lấy thông tin phòng
	    String roomName = phong.getTenPhong();
	    String roomType = phong.getLoaiPhong() != null ? 
	                     phong.getLoaiPhong().getTenLoaiPhong() : "Không xác định";
	    String capacity = phong.getLoaiPhong() != null ? 
	                    String.valueOf(phong.getLoaiPhong().getSoNguoiO()) : "0";

	    // Lấy thông tin ngày (nếu phòng đã đặt hoặc đang ở)
	    String dateInfo = "";
	    if (phong.getTrangThai().equals("Đã đặt") || phong.getTrangThai().equals("Đang ở")) {
	        // Tìm ngày cho phiếu đã đặt
			LocalDateTime ngayBatDau = dateChooser1.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);
			LocalDateTime ngayKetThuc = dateChooser2.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(23);
			dsPhongDaDat = null;
			try {
				dsPhongDaDat = new DAO_ChiTietPhieuDatPhong().getChiTietPhieuDatPhongTheoPhong_ThoiGian(phong.getMaPhong().toString(), ngayBatDau, ngayKetThuc);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			if (dsPhongDaDat != null && !dsPhongDaDat.isEmpty()) {
			    LocalDateTime ngayDen = dsPhongDaDat.get(0).getNgayDen();
			    LocalDateTime ngayDi = dsPhongDaDat.get(0).getNgayDi();

			    if (ngayDen != null && ngayDi != null) {
			        String strNgayDen = ngayDen.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			        String strNgayDi = ngayDi.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			        dateInfo = "<br>Ngày Đến: " + strNgayDen + 
			                   "<br>Ngày Đi: " + strNgayDi;
			    }
			}

	    }

	    // Tạo label hiển thị
	    JLabel label = new JLabel("<html><center><b>" + roomName + "</b><br>" + 
	                            roomType + "<br>" + capacity + " người" + 
	                            dateInfo + "</center></html>");
	    label.setHorizontalAlignment(SwingConstants.CENTER);
	    label.setFont(new Font("Arial", Font.PLAIN, 10));
	    room.add(label, BorderLayout.CENTER);

	    // Đặt màu theo trạng thái
	    switch(phong.getTrangThai()) {
	        case "Trống": 
	            room.setBackground(new Color(144, 238, 144));
	            break;
	        case "Đã đặt": 
	            room.setBackground(new Color(220, 220, 220));
	            break;
	        case "Đang ở": 
	            room.setBackground(new Color(255, 182, 193));
	            break;
	        case "Bảo trì": 
	            room.setBackground(new Color(255, 255, 153));
	            break;
	        default: 
	            room.setBackground(Color.WHITE);
	    }

	    // Thêm hiệu ứng hover
	    room.addMouseListener(new MouseAdapter() {
	        private Color originalColor = room.getBackground();
	        
	        @Override
	        public void mouseEntered(MouseEvent e) {
	            room.setBackground(originalColor.darker());
	            room.setCursor(new Cursor(Cursor.HAND_CURSOR));
	        }
	        
	        @Override
	        public void mouseExited(MouseEvent e) {
	            room.setBackground(originalColor);
	            room.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
	        }
	        
	        @Override
	        public void mouseClicked(MouseEvent e) {
	            if (selectedRoomPanel != null) {
	                selectedRoomPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
	            }
	            selectedRoomPanel = room;
	            room.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
	            
	            // Gọi phương thức xử lý khi click
	            handleRoomClick(phong);
	        }
	    });
	    return room;
	}

	private JPanel createLegendItem(Color color, String text) {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
		panel.setBackground(Color.WHITE);

		JLabel colorLabel = new JLabel();
		colorLabel.setOpaque(true);
		colorLabel.setBackground(color);
		colorLabel.setPreferredSize(new Dimension(15, 15));
		colorLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

		panel.add(colorLabel);
		panel.add(new JLabel(text));

		return panel;
	}

	// Phương thức tìm kiếm phòng
	private void searchPhong() {
		String loaiPhong = (String) cboLoaiPhong.getSelectedItem().toString();
		String soNguoi = (String) cboSoNguoi.getSelectedItem().toString();

		try {
			DAO_Phong phongDAO = new DAO_Phong();
			LocalDateTime ngayDen = dateChooser1.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);
			LocalDateTime ngayDi = dateChooser2.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);

			ArrayList<Phong> dsPhong = phongDAO.getAllPhongVoiTrangThaiGiuaCacNgay(ngayDen, ngayDi);

			// Lọc theo loại phòng
			if (!"Tất cả".equals(loaiPhong)) {
				dsPhong.removeIf(p -> !p.getLoaiPhong().getTenLoaiPhong().contains(loaiPhong));
			}

			// Lọc theo số người
			if (!"Tất cả".equals(soNguoi)) {
				int soNguoiInt = Integer.parseInt(soNguoi);
				dsPhong.removeIf(p -> p.getLoaiPhong().getSoNguoiO() < soNguoiInt);
			}

			// Sắp xếp phòng theo tầng và tên phòng
			dsPhong.sort((p1, p2) -> {
				int tangCompare = Integer.compare(p1.getSoTang(), p2.getSoTang());
				if (tangCompare != 0)
					return tangCompare;
				return p1.getTenPhong().compareTo(p2.getTenPhong());
			});
			
			// Cập nhật giao diện với danh sách phòng đã lọc
			updateRoomDisplay(dsPhong);

		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu phòng", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	// Phương thức làm mới dữ liệu
	private void refreshDuLieuPhong() {
		// Reset các bộ lọc
		cboLoaiPhong.setSelectedIndex(0);
		cboSoNguoi.setSelectedIndex(0);

		// Lấy lại dữ liệu gốc
		ArrayList<Phong> dsPhong = getPhongData();
		updateRoomDisplay(dsPhong);
	}

	private void updateRoomDisplay(ArrayList<Phong> dsPhong) {
	    // Lấy mainContentPanel từ layout chính
	    Component centerComp = ((BorderLayout)this.getLayout()).getLayoutComponent(BorderLayout.CENTER);
	    
	    if (centerComp instanceof JPanel) {
	        JPanel mainContentPanel = (JPanel) centerComp;
	        
	        // Tìm JScrollPane trong mainContentPanel
	        JScrollPane scrollPane = null;
	        for (Component comp : mainContentPanel.getComponents()) {
	            if (comp instanceof JScrollPane) {
	                scrollPane = (JScrollPane) comp;
	                break;
	            }
	        }
	        
	        if (scrollPane != null) {
	            // Lấy contentPanel từ scrollPane
	            JViewport viewport = scrollPane.getViewport();
	            JPanel contentPanel = (JPanel) viewport.getView();
	            
	    		// Xóa nội dung cũ
	    		contentPanel.removeAll();

	    		// Thêm tiêu đề
	    		JPanel tieuDe = new JPanel();
	    		tieuDe.setBackground(Color.white);
	    		JLabel danhSachLabel = new JLabel("Danh sách phòng");
	    		danhSachLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
	    		danhSachLabel.setFont(new Font("Arial", Font.BOLD, 18));
	    		tieuDe.add(danhSachLabel);
	    		mainContentPanel.add(tieuDe, BorderLayout.NORTH);

	    		// Thêm legend
	    		JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
	    		legend.add(createLegendItem(new Color(144, 238, 144), "Trống"));
	    		legend.add(createLegendItem(new Color(220, 220, 220), "Đã đặt"));
	    		legend.add(createLegendItem(new Color(255, 182, 193), "Đang ở"));
	    		legend.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
	    		legend.setBackground(Color.WHITE);
	    		mainContentPanel.add(legend, BorderLayout.SOUTH);

	    		// Hiển thị lại các phòng theo dsPhong mới
	    		int currentFloor = -1;
	    		JPanel floorPanel = null;

	    		for (Phong phong : dsPhong) {
	    			if (phong.getSoTang() != currentFloor) {
	    				currentFloor = phong.getSoTang();

	    				// Thêm khoảng cách giữa các tầng
	    				contentPanel.add(Box.createVerticalStrut(15));

	    				// Panel tiêu đề tầng
	    				JPanel floorHeader = new JPanel(new FlowLayout(FlowLayout.LEFT));
	    				floorHeader.setBackground(Color.WHITE);
	    				JLabel floorLabel = new JLabel("Tầng " + currentFloor);
	    				floorLabel.setFont(new Font("Arial", Font.BOLD, 14));
	    				floorHeader.add(floorLabel);
	    				contentPanel.add(floorHeader);

	    				// Panel chứa các phòng của tầng
	    				floorPanel = new JPanel(new GridLayout(0, 10, 5, 5));
	    				floorPanel.setBackground(Color.WHITE);
	    				floorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
	    				contentPanel.add(floorPanel);
	    			}

	    			// Thêm phòng vào tầng
	    			floorPanel.add(createRoomPanel(phong));
	    		}
	    		// Cập nhật giao diện
	    		contentPanel.revalidate();
	    		contentPanel.repaint();
	    		scrollPane.getVerticalScrollBar().setValue(0); 
	        }
	    }
	}
	
	private void handleRoomClick(Phong phong) {
	    // Lưu phòng được chọn vào biến field
	    this.selectedPhong = phong;
	}
	private void xuLyHuyPhong(NhanVien nhanVien) {
		if(selectedPhong==null) {
			JOptionPane.showMessageDialog(this, "Hãy chọn phòng với trạng thái đã đặt!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		LocalDateTime ngayDen = dateChooser1.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);
		LocalDateTime ngayDi = dateChooser2.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);   
		dsPhongSapHuy = null;
		try {
			dsPhongSapHuy = new DAO_ChiTietPhieuDatPhong().getChiTietPhieuDatPhongTheoPhong_ThoiGian(selectedPhong.getMaPhong().toString(), ngayDen, ngayDi);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(dsPhongSapHuy == null|| dsPhongSapHuy.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Hãy chọn phòng với trạng thái đã đặt!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		PhieuDatPhong phieuDatPhong = dsPhongSapHuy.getFirst().getPhieuDatPhong();
		new HoaDonHoanTien_UI(nhanVien, phieuDatPhong);
		selectedPhong = null;
	}
	private void xuLyChinhSuaPhieu() {
		LocalDateTime ngayDen = dateChooser1.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);
		LocalDateTime ngayDi = dateChooser2.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(0);   
		dsPhongSapHuy = null;
		if(selectedPhong==null) {
			JOptionPane.showMessageDialog(this, "Hãy chọn phòng với trạng thái đã đặt!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		try {
			dsPhongSapHuy = new DAO_ChiTietPhieuDatPhong().getChiTietPhieuDatPhongTheoPhong_ThoiGian(selectedPhong.getMaPhong().toString(), ngayDen, ngayDi);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(dsPhongSapHuy == null|| dsPhongSapHuy.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Hãy chọn phòng với trạng thái đã đặt!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		PhieuDatPhong phieuDatPhong = dsPhongSapHuy.getFirst().getPhieuDatPhong();
		if(phieuDatPhong.getTrangThai().equals("0")) {
			// Giao diện Chỉnh sửa đặt phòng
			ChinhSuaDatPhong chinhSuaUI = new ChinhSuaDatPhong(phieuDatPhong);
			chinhSuaUI.setVisible(true);
			chinhSuaUI.setLocationRelativeTo(null);
			selectedPhong = null;
		}else {
			JOptionPane.showMessageDialog(this, "Hãy chọn phòng với trạng thái đã đặt!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		
	}
}