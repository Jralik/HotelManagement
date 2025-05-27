package overlayUI;

import com.toedter.calendar.JDateChooser;

import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_HoaDon;
import dao.DAO_PhieuDatPhong;
import entity.ChiTietPhieuDatPhong;
import entity.HoaDon;
import entity.PhieuDatPhong;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class GiaHanPhong extends JFrame {

	private JTable thongTinPhongTable;
	private JLabel lichDatGanLabel, tienCocCuLabel, tienMoiLabel, cocMoiLabel;
	private JDateChooser ngayBatDauChooser, ngayKetThucChooser;
	private DefaultTableModel tableModel;
	private JButton capNhatBtn, huyBtn;
	private double TongtienPhong;
	private double TongtienCoc;
	private LocalDateTime ngayDiHienTai;
	private LocalDateTime ngayDenHienTai;
	private Date ngayDen;
	private Date ngayDi;
	private double[] tienMoiPhong = null;
	private List<ChiTietPhieuDatPhong> dsPhongDat = null;
	private PhieuDatPhong phieuDatPhong;
	private boolean allSuccess = true;
	private JLabel tienPhongLabel;
	private Date maxNgayDiMoi = null;
	private LocalDateTime ngayDiLonNhat;
	private LocalDateTime ngayDenNhoNhat;

	public GiaHanPhong(String maPhieuDatPhong) {
		setTitle("Gia hạn phòng");
		setSize(950, 650);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBackground(new Color(240, 240, 240)); // Màu nền chính
		setLayout(null);

		// Tiêu đề
		JLabel titleLabel = new JLabel("GIA HẠN PHÒNG", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
		titleLabel.setForeground(new Color(0, 0, 0));
		titleLabel.setBounds(0, 20, 950, 40);
		add(titleLabel);

		// Panel chính
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(null);
		mainPanel.setBounds(50, 80, 850, 500);
		mainPanel.setBackground(Color.LIGHT_GRAY);
		mainPanel.setBorder(
				BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
						BorderFactory.createEmptyBorder(15, 15, 15, 15)));
		add(mainPanel);

		// Panel thông tin phòng
		JPanel infoPanel = new JPanel(new BorderLayout());
		infoPanel.setBounds(30, 20, 790, 120);
		infoPanel.setBackground(Color.LIGHT_GRAY); // nền xám nhạt

		// Border có tiêu đề màu xanh và chữ to
		infoPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)),
				"Thông tin phòng hiện tại", TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 16), // Font
																													// lớn
				new Color(0, 102, 204) // Màu xanh dương
		));
		mainPanel.add(infoPanel);

		// Bảng thông tin phòng
		String[] columnNames = { "Tên phòng", "Loại phòng", "Ngày đến", "Ngày đi", "Tiền phòng" };
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // Không cho phép chỉnh sửa bảng
			}
		};

		thongTinPhongTable = new JTable(tableModel);
		thongTinPhongTable.setRowHeight(25);
		thongTinPhongTable.setFont(new Font("Arial", Font.PLAIN, 12));
		thongTinPhongTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
		thongTinPhongTable.getTableHeader().setBackground(new Color(245, 245, 245)); // nền header nhạt
		thongTinPhongTable.getTableHeader().setForeground(Color.BLACK); // chữ đen
		thongTinPhongTable.setGridColor(new Color(220, 220, 220)); // đường kẻ nhạt
		thongTinPhongTable.setShowGrid(true);
		thongTinPhongTable.setBackground(Color.WHITE); // nền trắng

		// ScrollPane chứa bảng
		JScrollPane scrollPane = new JScrollPane(thongTinPhongTable);
		scrollPane.setBorder(BorderFactory.createEmptyBorder()); // không viền scrollpane
		infoPanel.add(scrollPane, BorderLayout.CENTER);

		// Lấy thông tin đặt phòng

		try {
			phieuDatPhong = new DAO_PhieuDatPhong().timPhieuDatPhongTheoMa(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Lấy danh sách phòng đặt

		try {
			dsPhongDat = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		TongtienCoc = 0;
		DateTimeFormatter thoiGian = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		tienMoiPhong = new double[dsPhongDat.size()];

		ngayDenNhoNhat = null; // Khởi tạo biến lưu ngày đến nhỏ nhất
		ngayDiLonNhat = null; // Khởi tạo biến lưu ngày đi lớn nhất
		ChiTietPhieuDatPhong phongDatTrung = null; // Tạo biến tìm lịch trùng

		TongtienPhong = phieuDatPhong.tinhTongTienPhong();

		for (int i = 0; i < dsPhongDat.size(); i++) {
			// Thêm dữ liệu mẫu vào bảng
			String tenPhong = dsPhongDat.get(i).getPhong().getTenPhong();
			String loaiPhong = dsPhongDat.get(i).getPhong().getLoaiPhong().getTenLoaiPhong();
			LocalDate startDate = dsPhongDat.get(i).getNgayDen().toLocalDate();
			LocalDate endDate = dsPhongDat.get(i).getNgayDi().toLocalDate();
			double tienPhong = dsPhongDat.get(i).getPhong().getLoaiPhong().getGiaPhong();
			Object[] row = { tenPhong, loaiPhong, startDate.format(thoiGian), endDate.format(thoiGian),
					String.format("%,.0f VND", tienPhong) };
			tableModel.addRow(row);

			TongtienCoc += dsPhongDat.get(i).getTienDatCoc();

			// Tìm ngày đến nhỏ nhất
			if (ngayDenNhoNhat == null || dsPhongDat.get(i).getNgayDen().isBefore(ngayDenNhoNhat)) {
				ngayDenNhoNhat = dsPhongDat.get(i).getNgayDen();
			}

			// Tìm ngày đến nhỏ nhất
			if (ngayDiLonNhat == null || dsPhongDat.get(i).getNgayDi().isAfter(ngayDiLonNhat)) {
				ngayDiLonNhat = dsPhongDat.get(i).getNgayDi();
			}
		}
		//
		for (int i = 0; i < dsPhongDat.size(); i++) {
			if(dsPhongDat.get(i).getNgayDi().toLocalDate().isEqual(ngayDiLonNhat.toLocalDate())) {
				double tienPhong = dsPhongDat.get(i).getPhong().getLoaiPhong().getGiaPhong();
				tienMoiPhong[i] = tienPhong;
			}
		}
		
		// tìm giới hạn ngày đi mới
		LocalDateTime ngayDenTrungNhoNhat = ngayDiLonNhat.plusYears(1);
		for (int i = 0; i < dsPhongDat.size(); i++) {
			try {
				phongDatTrung = new DAO_ChiTietPhieuDatPhong().getChiTietPhieuDatPhongTrongKhoangThoiGian(
						dsPhongDat.get(i).getPhieuDatPhong().getMaPhieuDatPhong(),
						dsPhongDat.get(i).getPhong().getMaPhong(), ngayDenNhoNhat);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			if (phongDatTrung != null) {
				if(phongDatTrung.getNgayDen().isBefore(ngayDenTrungNhoNhat));
				ngayDenTrungNhoNhat = phongDatTrung.getNgayDen();
				System.out.println(ngayDenTrungNhoNhat + " Mã phiếu: " + phongDatTrung.getPhieuDatPhong().getMaPhieuDatPhong());
			}
			
		}
		maxNgayDiMoi = Date.from(ngayDenTrungNhoNhat.atZone(ZoneId.systemDefault()).toInstant());
		

		// Panel thông tin cũ
		JPanel oldInfoPanel = new JPanel();
		oldInfoPanel.setLayout(null);
		oldInfoPanel.setBounds(30, 150, 790, 60);
		oldInfoPanel.setBackground(new Color(245, 245, 245));
		oldInfoPanel.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(new Color(180, 180, 180)), "Thông tin hiện tại", TitledBorder.LEFT,
				TitledBorder.TOP, new Font("Arial", Font.BOLD, 16), new Color(0, 102, 204)));
		mainPanel.add(oldInfoPanel);

		// Thông tin tổng quan phòng
		Calendar cal = Calendar.getInstance();
		ngayDen = Date.from(ngayDenNhoNhat.atZone(ZoneId.systemDefault()).toInstant());
		cal.add(Calendar.DAY_OF_MONTH, 7); // Giả sử đặt phòng 7 ngày
		ngayDi = Date.from(ngayDiLonNhat.atZone(ZoneId.systemDefault()).toInstant());
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		lichDatGanLabel = new JLabel(
				"Lịch đặt phòng gần đây: " + ngayDenNhoNhat.format(thoiGian) + " - " + ngayDiLonNhat.format(thoiGian));
		lichDatGanLabel.setBounds(20, 20, 500, 25);
		lichDatGanLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		oldInfoPanel.add(lichDatGanLabel);
		long daysBetween = ChronoUnit.DAYS.between(ngayDenNhoNhat.toLocalDate(), ngayDiLonNhat.toLocalDate());
		tienPhongLabel = new JLabel("Tổng tiền phòng: " + String.format("%,.0f VND", TongtienPhong).replace(",", "."));
		tienPhongLabel.setBounds(550, 10, 220, 25);
		tienPhongLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		tienCocCuLabel = new JLabel("Tổng tiền cọc: " + String.format("%,.0f VND", TongtienCoc).replace(",", "."));
		tienCocCuLabel.setBounds(550, 30, 220, 25);
		tienCocCuLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		oldInfoPanel.add(tienPhongLabel);
		oldInfoPanel.add(tienCocCuLabel);

		// Panel chọn ngày mới
		JPanel datePanel = new JPanel();
		datePanel.setLayout(null);
		datePanel.setBounds(30, 220, 790, 80);
		datePanel.setBackground(new Color(245, 245, 245));
		datePanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)),
				"Chọn ngày gia hạn mới", TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 16),
				new Color(0, 102, 204)));
		mainPanel.add(datePanel);

		JLabel ngayBatDauLabel = new JLabel("Ngày bắt đầu:");
		ngayBatDauLabel.setBounds(20, 25, 100, 25);
		ngayBatDauLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		datePanel.add(ngayBatDauLabel);

		ngayBatDauChooser = new JDateChooser();
		ngayBatDauChooser.setDate(ngayDen); // Mặc định ngày bắt đầu là ngày kết thúc hiện tại
		ngayBatDauChooser.setBounds(120, 25, 150, 25);
		ngayBatDauChooser.setFont(new Font("Arial", Font.PLAIN, 14));
		ngayBatDauChooser.setEnabled(false);
		datePanel.add(ngayBatDauChooser);

		JLabel ngayKetThucLabel = new JLabel("Ngày kết thúc:");
		ngayKetThucLabel.setBounds(300, 25, 100, 25);
		ngayKetThucLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		datePanel.add(ngayKetThucLabel);

		Date minNgayDiMoi = Date.from(ngayDiLonNhat.plusDays(1).atZone(ZoneId.systemDefault()).toInstant());
		ngayKetThucChooser = new JDateChooser();
		ngayKetThucChooser.setBounds(400, 25, 150, 25);
		ngayKetThucChooser.setFont(new Font("Arial", Font.PLAIN, 14));
		if (maxNgayDiMoi != null) {
			ngayKetThucChooser.setMaxSelectableDate(maxNgayDiMoi);
		}

		ngayKetThucChooser.setMinSelectableDate(minNgayDiMoi);
		datePanel.add(ngayKetThucChooser);

		// Khi ngày bắt đầu thay đổi, cập nhật ngày tối thiểu cho ngày kết thúc
		ngayKetThucChooser.getDateEditor().addPropertyChangeListener(e -> {
			if ("date".equals(e.getPropertyName())) {
				calculateNewPayment();
			}
		});

		// Panel thông tin mới
		JPanel newInfoPanel = new JPanel();
		newInfoPanel.setLayout(null);
		newInfoPanel.setBounds(30, 310, 790, 80);
		newInfoPanel.setBackground(new Color(245, 245, 245));
		newInfoPanel.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(new Color(180, 180, 180)), "Thông tin gia hạn mới", TitledBorder.LEFT,
				TitledBorder.TOP, new Font("Arial", Font.BOLD, 16), new Color(0, 102, 204)));
		mainPanel.add(newInfoPanel);

		tienMoiLabel = new JLabel("Tiền đặt phòng mới: ...");
		tienMoiLabel.setBounds(20, 25, 350, 25);
		tienMoiLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		newInfoPanel.add(tienMoiLabel);

		cocMoiLabel = new JLabel("Tiền đặt cọc mới: ...");
		cocMoiLabel.setBounds(20, 50, 350, 25);
		cocMoiLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		newInfoPanel.add(cocMoiLabel);

		// Panel nút bấm
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));
		buttonPanel.setBounds(30, 400, 790, 60);
		mainPanel.add(buttonPanel);

		// Nút hủy
		huyBtn = new JButton("HỦY");
		huyBtn.setPreferredSize(new Dimension(150, 40));
		huyBtn.setFont(new Font("Arial", Font.BOLD, 14));
		huyBtn.setBackground(new Color(220, 53, 69)); // Màu đỏ hiện đại
		huyBtn.setForeground(Color.BLACK); // Màu chữ trắng

		// Hiệu ứng hover
		huyBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				huyBtn.setBackground(new Color(200, 35, 51)); // Màu đỏ đậm hơn khi hover
			}

			@Override
			public void mouseExited(MouseEvent e) {
				huyBtn.setBackground(new Color(220, 53, 69)); // Trở lại màu ban đầu
			}
		});

		buttonPanel.add(huyBtn);

		// Nút cập nhật
		capNhatBtn = new JButton("CẬP NHẬT");
		capNhatBtn.setPreferredSize(new Dimension(150, 40));
		capNhatBtn.setFont(new Font("Arial", Font.BOLD, 14));
		capNhatBtn.setBackground(new Color(70, 160, 70));
		capNhatBtn.setForeground(new Color(0, 0, 0));
		capNhatBtn.setFocusPainted(false);
		capNhatBtn.setEnabled(false);
		capNhatBtn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
		buttonPanel.add(capNhatBtn);

		// Hiệu ứng hover
		capNhatBtn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				capNhatBtn.setBackground(new Color(70, 140, 70)); // Màu đỏ đậm hơn khi hover
			}

			@Override
			public void mouseExited(MouseEvent e) {
				capNhatBtn.setBackground(new Color(70, 160, 70)); // Trở lại màu ban đầu
			}
		});

		// Sự kiện cho nút cập nhật
		capNhatBtn.addActionListener(e -> {
		    if (!validateDates()) {
		        return;
		    }

		    // Format ngày tháng sử dụng java.time (hiện đại hơn SimpleDateFormat)
		    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		    String start = ngayBatDauChooser.getDate().toInstant()
		                      .atZone(ZoneId.systemDefault())
		                      .toLocalDate().format(dateFormatter);
		    String end = ngayKetThucChooser.getDate().toInstant()
		                    .atZone(ZoneId.systemDefault())
		                    .toLocalDate().format(dateFormatter);

		    // Tạo thông báo xác nhận
		    String confirmMessage = String.format("<html><b>Xác nhận gia hạn phòng</b><br><br>"
		            + "Từ ngày: %s<br>Đến ngày: %s<br><br>"
		            + "Tổng tiền phòng mới: %s<br>Tiền cọc mới: %s</html>",
		            start, end, tienMoiLabel.getText(), cocMoiLabel.getText());

		    int option = JOptionPane.showConfirmDialog(this, confirmMessage,
		            "Xác nhận gia hạn", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

		    if (option == JOptionPane.YES_OPTION) {
		        try {
		            // Chuẩn bị dữ liệu trước khi cập nhật
		            LocalDateTime ngayDiMoi = ngayKetThucChooser.getDate().toInstant()
		                                        .atZone(ZoneId.systemDefault())
		                                        .toLocalDateTime()
		                                        .withHour(10).withMinute(0);
		            
		            DAO_ChiTietPhieuDatPhong dao = new DAO_ChiTietPhieuDatPhong();
		            allSuccess = true;
		            
		            // Cập nhật tất cả phòng
		            for (ChiTietPhieuDatPhong phong : dsPhongDat) {
		            	if(phong.getNgayDi().toLocalDate().isEqual(ngayDiLonNhat.toLocalDate())) {
		            		phong.setNgayDi(ngayDiMoi);
			                // Tính số ngày thuê
			                long soNgayThue = ChronoUnit.DAYS.between(
			                    phong.getNgayDen().toLocalDate(), 
			                    ngayDiMoi.toLocalDate()
			                );

			                // Tính tiền đặt cọc (ví dụ: 50% tổng tiền * số ngày)
			                double tienDatCoc = (tienMoiPhong[dsPhongDat.indexOf(phong)]) * soNgayThue * 0.5;
			                phong.setTienDatCoc(tienDatCoc);
			                
			                if (!dao.capNhatChiTietPhieuDatPhong(phong)) {
			                	allSuccess = false;
			                    break;
			                }
		            	}
		            }
		            
		            HoaDon hoaDon = new DAO_HoaDon().getHoaDonTheoMaPhieuDatPhong(maPhieuDatPhong);
		            hoaDon.setTrangThai("0");
					//  Cập nhật vào CSDL
					boolean capNhat = new DAO_HoaDon().capNhatHoaDon(hoaDon);

					if (!capNhat) {
						//  Thông báo thành công
						JOptionPane.showMessageDialog(this, "Cập nhật trạng thái hóa đơn thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
					}
		            
		            if (allSuccess) {
		                JOptionPane.showMessageDialog(this, 
		                    "Gia hạn phòng thành công", 
		                    "Thông báo", 
		                    JOptionPane.INFORMATION_MESSAGE);
		                allSuccess = true;
		                dispose();
		            } else {
		                JOptionPane.showMessageDialog(this, 
		                    "Gia hạn phòng thất bại!", 
		                    "Lỗi", 
		                    JOptionPane.ERROR_MESSAGE);
		                // Có thể thêm rollback ở đây nếu cần
		            }
		        } catch (SQLException ex) {
		            JOptionPane.showMessageDialog(this,
		                "Lỗi kết nối cơ sở dữ liệu: " + ex.getMessage(),
		                "Lỗi hệ thống",
		                JOptionPane.ERROR_MESSAGE);
		            ex.printStackTrace();
		        } catch (Exception ex) {
		            JOptionPane.showMessageDialog(this,
		                "Lỗi không xác định: " + ex.getMessage(),
		                "Lỗi",
		                JOptionPane.ERROR_MESSAGE);
		            ex.printStackTrace();
		        }
		    }
		});


		// Sự kiện cho nút hủy
		huyBtn.addActionListener(e -> {
			int option = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn hủy thao tác gia hạn?", "Xác nhận hủy",
					JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

			if (option == JOptionPane.YES_OPTION) {
				dispose();
				// Hoặc có thể chuyển về màn hình chính
				// new MainScreen().setVisible(true);
			}
		});
	}

	private void calculateNewPayment() {
		if (ngayBatDauChooser.getDate() != null && ngayKetThucChooser.getDate() != null) {
			if (validateDates()) {
				Date startDate = ngayBatDauChooser.getDate();
				Date endDate = ngayKetThucChooser.getDate();
				LocalDateTime startLocalDate = ngayDiLonNhat;
				LocalDateTime endLocalDate = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().withHour(10);

				double newRoomPrice = calculateRoomPrice(startLocalDate, endLocalDate);
				double newDeposit = newRoomPrice * 0.5; // Cọc 50% giá phòng
				System.out.println(startLocalDate + " " + endLocalDate);
				System.out.println(newRoomPrice + " " + newDeposit);

				tienMoiLabel.setText("Tiền đặt phòng mới: " + String.format("%,.0f VND", newRoomPrice + TongtienPhong));
				cocMoiLabel.setText("Tiền đặt cọc mới: " + String.format("%,.0f VND", newDeposit + TongtienCoc));

				capNhatBtn.setEnabled(true);
			}
		} else {
			tienMoiLabel.setText("Tiền đặt phòng mới: ...");
			cocMoiLabel.setText("Tiền đặt cọc mới: ...");
			capNhatBtn.setEnabled(false);
		}
	}

	private double calculateRoomPrice(LocalDateTime startDate, LocalDateTime endDate) {
        long diff = ChronoUnit.DAYS.between(startDate, endDate);

		// tiền phòng
		double pricePerDay = 0;
		for(int i = 0; i < tienMoiPhong.length; i++) {
			pricePerDay += tienMoiPhong[i];
		}
		return pricePerDay * diff;
	}

	private boolean validateDates() {
		if (ngayBatDauChooser.getDate() == null || ngayKetThucChooser.getDate() == null) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ ngày bắt đầu và ngày kết thúc", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}

		if (ngayKetThucChooser.getDate().before(ngayBatDauChooser.getDate())) {
			JOptionPane.showMessageDialog(this, "Ngày kết thúc phải sau ngày bắt đầu", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}

		return true;
	}

	public boolean getAllSuccess() {
		return allSuccess;
	}

	public static boolean showGUI(String maPhieuDatPhong) {
		GiaHanPhong gui = new GiaHanPhong(maPhieuDatPhong);
		gui.setVisible(true); // Dialog sẽ chặn ở đây cho đến khi đóng
		return gui.getAllSuccess();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			try {
				UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			new GiaHanPhong("SP000001");
		});
	}
}