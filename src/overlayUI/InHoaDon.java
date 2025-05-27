package overlayUI;

import entity.*;
import javax.swing.*;
import java.awt.*;
import java.awt.print.*;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

import javax.imageio.ImageIO;
import dao.DAO_ChiTietComBo;
import dao.DAO_ChiTietDichVu;
import dao.DAO_ChiTietPhieuDatPhong;
import dao.DAO_PhuThu;

public class InHoaDon extends JFrame implements Printable {
	private HoaDon hoaDon;
	private Image logo;
	private Font fontTitle = new Font("Arial", Font.BOLD, 16);
	private Font fontHeader = new Font("Arial", Font.BOLD, 11);
	private Font fontNormal = new Font("Arial", Font.PLAIN, 10);
	private Color colorPrimary = new Color(0, 100, 180);
	private Color colorSecondary = new Color(70, 130, 180);

	// Thông tin khách sạn
	private final String HOTEL_NAME = "KHÁCH SẠN MILONG";
	private final String HOTEL_ADDRESS = "3A Quân Trấn, Phường Lộc Thọ, TP. Nha Trang, Khánh Hòa";
	private final String HOTEL_PHONE = "ĐT: 0375917112";
	private final String HOTEL_EMAIL = "Email: Khachsanmilo@milonghotel.com";

	public InHoaDon(HoaDon hoaDon) {
		this.hoaDon = hoaDon;
		loadLogo();
		initUI();
	}

	private void loadLogo() {
		try {
			logo = ImageIO.read(new File("img\\logoKhachSan.png")).getScaledInstance(250, 60, Image.SCALE_SMOOTH);
		} catch (IOException e) {
			logo = null;
			System.err.println("Không tải được logo: " + e.getMessage());
		}
	}

	private void initUI() {
		setTitle("In hóa đơn - " + hoaDon.getMaHD());
		setSize(500, 700);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		JPanel buttonPanel = new JPanel();

		// Nút in
		JButton btnIn = new JButton("In hóa đơn");
		btnIn.setBackground(colorSecondary);
		btnIn.setForeground(Color.WHITE);
		btnIn.addActionListener(e -> inHoaDon());

		// Nút gửi email
		JButton btnHuy = new JButton("Hủy");
		btnHuy.setBackground(colorPrimary);
		btnHuy.setForeground(Color.WHITE);
		btnHuy.addActionListener(e -> dispose());

		buttonPanel.add(btnIn);
		buttonPanel.add(btnHuy);
		add(buttonPanel, BorderLayout.SOUTH);

		// Panel xem trước
		JPanel previewPanel = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				veHoaDon(g2d, 50, 20, getWidth() - 100, hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());
			}
		};
		previewPanel.setPreferredSize(new Dimension(450, 600));
		add(new JScrollPane(previewPanel), BorderLayout.CENTER);
	}

	private void inHoaDon() {
		PrinterJob job = PrinterJob.getPrinterJob();
		job.setPrintable(this);

		if (job.printDialog()) {
			try {
				job.print();
				JOptionPane.showMessageDialog(this, "In hóa đơn thành công!", "Thông báo",
						JOptionPane.INFORMATION_MESSAGE);
				dispose();
			} catch (PrinterException ex) {
				JOptionPane.showMessageDialog(this, "Lỗi khi in hóa đơn: " + ex.getMessage(), "Lỗi",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	@Override
	public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) {
		if (pageIndex > 0)
			return NO_SUCH_PAGE;

		Graphics2D g2d = (Graphics2D) graphics;
		g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

		int width = (int) pageFormat.getImageableWidth();
		veHoaDon(g2d, 50, 50, width - 100, hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());

		return PAGE_EXISTS;
	}

	private void veHoaDon(Graphics2D g2d, int x, int y, int width, String maPhieuDatPhong) {
		// Vẽ logo
		if (logo != null) {
			g2d.drawImage(logo, x + (width - 250) / 2, y, null);
			y += 80;
		}

		// Thông tin khách sạn
		g2d.setColor(colorPrimary);
		g2d.setFont(new Font("Arial", Font.BOLD, 12));
		int centerX = x + (width - g2d.getFontMetrics().stringWidth(HOTEL_NAME)) / 2;
		g2d.drawString(HOTEL_NAME, centerX, y);
		y += 20;

		g2d.setColor(Color.DARK_GRAY);
		g2d.setFont(fontNormal);
		g2d.drawString(HOTEL_ADDRESS, x + (width - g2d.getFontMetrics().stringWidth(HOTEL_ADDRESS)) / 2, y);
		y += 15;
		g2d.drawString(HOTEL_PHONE, x + (width - g2d.getFontMetrics().stringWidth(HOTEL_PHONE)) / 2, y);
		y += 15;
		g2d.drawString(HOTEL_EMAIL, x + (width - g2d.getFontMetrics().stringWidth(HOTEL_EMAIL)) / 2, y);
		y += 20;

		// Tiêu đề hóa đơn
		g2d.setColor(Color.black);
		g2d.setFont(fontTitle);
		String title = "HÓA ĐƠN THANH TOÁN";
		int titleWidth = g2d.getFontMetrics().stringWidth(title);
		g2d.drawString(title, x + (width - titleWidth) / 2, y);
		y += 10;

		// Thông tin cơ bản
		g2d.setFont(fontHeader);
		y += 20;
		g2d.drawString("Mã hóa đơn: " + hoaDon.getMaHD(), x + 10, y);
		y += 20;
		g2d.drawString("Ngày lập: " + hoaDon.getNgayLapHoaDon().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
				x + 10, y);
		y += 20;
		g2d.drawString("Nhân viên: " + hoaDon.getNhanVien().getTenNhanVien(), x + 10, y);
		y += 20;
		g2d.drawString("Khách hàng: " + hoaDon.getKhachHang().getTenKhachHang(), x + 10, y);

		// Tiêu đề bảng
		y += 15;
		g2d.drawLine(x + 10, y, x + width - 10, y);
		y += 15;
		g2d.drawString("STT", x + 10, y);
		g2d.drawString("Các chi tiêu", x + 40, y);
		g2d.drawString("Số lượng", x + width - 180, y);
		g2d.drawString("Thành tiền", x + width - 80, y);
		y += 10;
		g2d.drawLine(x + 10, y, x + width - 10, y);

		// Chi tiết hóa đơn
		g2d.setFont(fontNormal);
		int stt = 1;
		// Lấy danh sách chi tiết phòng
		List<ChiTietPhieuDatPhong> dsChiTietPhong = null;
		try {
			dsChiTietPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// Lấy danh sách dịch vụ
		List<ChiTietDichVu> dsDichVu = null;
		try {
			dsDichVu = new DAO_ChiTietDichVu().getDanhSachChiTietDichVuTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<ChiTietComBo> dsComboDichVu = null;
		dsComboDichVu = new DAO_ChiTietComBo()
				.getChiTietComboTheoMaPhieu(hoaDon.getPhieuDatPhong().getMaPhieuDatPhong());

		List<PhuThu> dsPhuThu = null;
		// Lấy danh sách phụ thu đã tạo cho hóa đơn
		try {
			dsPhuThu = new DAO_PhuThu().getPhuThuTheoHoaDon(hoaDon.getMaHD());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Danh sách phòng
		if (dsChiTietPhong != null && dsChiTietPhong.size() > 0) {
			for (ChiTietPhieuDatPhong ct : dsChiTietPhong) {
				y += 15;
				String tenPhong = ct.getPhong().getTenPhong();
				String loaiPhong = ct.getPhong().getLoaiPhong().getTenLoaiPhong();
				long soNgay = ChronoUnit.DAYS.between(ct.getNgayDen().toLocalDate(), ct.getNgayDi().toLocalDate());
				double giaPhong = ct.getPhong().getLoaiPhong().getGiaPhong();
				double thanhTien = giaPhong * soNgay;

				g2d.drawString(String.valueOf(stt++), x + 10, y);
				g2d.drawString(tenPhong + " (" + loaiPhong + ")", x + 40, y);
				g2d.drawString(soNgay + " ngày", x + width - 180, y);
				g2d.drawString(String.format("%,.0f", thanhTien), x + width - 80, y);
			}
		}

		// Danh sách dịch vụ
		if (dsDichVu != null && dsDichVu.size() > 0) {
			for (ChiTietDichVu ct : dsDichVu) {
				y += 15;
				String tenDV = ct.getDichVu().getTenDichVu();
				int soLuong = ct.getSoLuong();
				double giaDV = ct.getDichVu().getGiaDichVu();
				double thanhTien = giaDV * soLuong;

				g2d.drawString(String.valueOf(stt++), x + 10, y);
				g2d.drawString(tenDV, x + 40, y);
				g2d.drawString(String.valueOf(soLuong), x + width - 180, y);
				g2d.drawString(String.format("%,.0f", thanhTien), x + width - 80, y);
			}
		}

		if (dsComboDichVu != null && dsComboDichVu.size() > 0) {
			for (ChiTietComBo ctcb : dsComboDichVu) {
				y += 15;
				g2d.drawString(String.valueOf(stt++), x + 10, y);
				g2d.drawString(ctcb.getComBoDichVu().getTenComBo(), x + 40, y);
				g2d.drawString(String.valueOf(ctcb.getSoLuong()), x + width - 180, y);
				g2d.drawString(String.format("%,.0f", ctcb.getComBoDichVu().getGiaTien() * ctcb.getSoLuong()),
						x + width - 80, y);
			}
		}

		if (dsPhuThu != null && dsPhuThu.size() > 0) {
			for (PhuThu phuThu : dsPhuThu) {
				y += 15;
				g2d.drawString(String.valueOf(stt++), x + 10, y);
				g2d.drawString(phuThu.getTenPhuThu(), x + 40, y);
				g2d.drawString("", x + width - 180, y);
				g2d.drawString(String.format("%,.0f", phuThu.getTienPhuThu()), x + width - 80, y);
			}
		}

		double tienPhong = hoaDon.getPhieuDatPhong().tinhTongTienPhong();
		double tienDV = hoaDon.getPhieuDatPhong().tinhTongTienDichVu();
		double tongTienPhong_DV = tienPhong + tienDV;
		double tienPhuThu = hoaDon.tinhTienPhuThu();

		// Tổng cộng
		y += 20;
		g2d.drawLine(x + 10, y, x + width - 10, y);
		y += 15;
		g2d.setFont(fontHeader);
		g2d.drawString("Tổng tiền phòng và dịch vụ:", x + 10, y);
		g2d.drawString((String.format("%,.0f", tongTienPhong_DV).replace(",", ".")), x + width - 40, y);

		y += 15;
		g2d.drawString("Thuế VAT (10%):", x + 10, y);
		g2d.drawString((String.format("%,.0f", (tongTienPhong_DV + tienPhuThu) * 0.1)).replace(",", "."),
				x + width - 40, y);

		y += 15;
		g2d.drawString("Phí dịch vụ (5%):", x + 10, y);
		g2d.drawString((String.format("%,.0f", (tongTienPhong_DV) * 0.05)).replace(",", "."), x + width - 40, y);

		// Khuyến mãi (nếu có)
		if (hoaDon.tinhTienPhuThu() > 0) {
			y += 15;
			g2d.drawString("Tiền phụ thu:", x + 10, y);
			String phuThuText = (String.format("%,.0f", tienPhuThu).replace(",", "."));
			g2d.drawString(phuThuText, x + width - 40, y);
		}

		// Khuyến mãi (nếu có)
		if (hoaDon.getKhuyenMai() != null) {
			y += 15;
			g2d.drawString("Khuyến mãi:", x + 10, y);
			String kmText = "0 VND";
			if (hoaDon.getKhuyenMai() != null) {
				kmText = hoaDon.getKhuyenMai().getTrangThai().equals("1") ? hoaDon.getKhuyenMai().getGiamGia() + "%"
						: String.format("%,.0f", tongTienPhong_DV * hoaDon.getKhuyenMai().getGiamGia() / 100);
			}
			g2d.drawString(kmText, x + width - 40, y);
		}

		y += 15;
		g2d.drawLine(x + 10, y, x + width - 10, y);
		y += 15;
		g2d.drawString("TỔNG CỘNG:", x + 10, y);
		g2d.drawString((String.format("%,.0f", hoaDon.getThanhTien()).replace(",", ".")), x + width - 40, y);

		// Chân trang
		y += 30;
		g2d.setFont(new Font("Arial", Font.ITALIC, 10));
		g2d.drawString("Cảm ơn quý khách!", x + (width - g2d.getFontMetrics().stringWidth("Cảm ơn quý khách!")) / 2, y);
		y += 15;
		g2d.drawString("Hẹn gặp lại!", x + (width - g2d.getFontMetrics().stringWidth("Hẹn gặp lại!")) / 2, y);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			// Tạo hóa đơn test
			// HoaDon testHD = ...;
			// new InHoaDon(testHD).setVisible(true);
		});
	}
}