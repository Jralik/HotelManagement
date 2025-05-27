package entity;

import java.sql.SQLException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import dao.DAO_ChiTietComBo;
import dao.DAO_ChiTietDichVu;
import dao.DAO_ChiTietPhieuDatPhong;

public class PhieuDatPhong {

	private String maPhieuDatPhong;
	private NhanVien nhanVien;
	private KhachHang khachHang;
	private LocalDateTime ngayDat;
	private String trangThai;
	private int soNguoiLon;
	private int soTreEm;

	public PhieuDatPhong(String maPhieuDatPhong, NhanVien nhanVien, KhachHang khachHang, LocalDateTime ngayDat,
			String trangThai, int soNguoiLon, int soTreEm) {
		super();
		this.maPhieuDatPhong = maPhieuDatPhong;
		this.nhanVien = nhanVien;
		this.khachHang = khachHang;
		this.ngayDat = ngayDat;
		this.trangThai = trangThai;
		this.soNguoiLon = soNguoiLon;
		this.soTreEm = soTreEm;
	}

	public PhieuDatPhong() {
		super();
	}
	
	public PhieuDatPhong(String maPhieuDatPhong) {
		super();
		this.maPhieuDatPhong = maPhieuDatPhong;
	}

	public String getMaPhieuDatPhong() {
		return maPhieuDatPhong;
	}

	public void setMaPhieuDatPhong(String maPhieuDatPhong) {
		this.maPhieuDatPhong = maPhieuDatPhong;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		this.nhanVien = nhanVien;
	}

	public KhachHang getKhachHang() {
		return khachHang;
	}

	public void setKhachHang(KhachHang khachHang) {
		this.khachHang = khachHang;
	}

	public LocalDateTime getNgayDat() {
		return ngayDat;
	}

	public void setNgayDat(LocalDateTime ngayDat) {
		this.ngayDat = ngayDat;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	public String getTrangThaiAsString() {
		switch (trangThai) {
		case "0":
			return "Đã đặt";
		case "1":
			return "Check-in";
		case "2":
			return "Check-out";
		case "3":
			return "Đã hủy";
		default:
			return trangThai;
		}
	}

	public int getSoNguoiLon() {
		return soNguoiLon;
	}

	public void setSoNguoiLon(int soNguoiLon) {
		this.soNguoiLon = soNguoiLon;
	}

	public int getSoTreEm() {
		return soTreEm;
	}

	public void setSoTreEm(int soTreEm) {
		this.soTreEm = soTreEm;
	}

	public double tinhTongTienCoc() {
		List<ChiTietPhieuDatPhong> dsChiTietPhong = null;
		try {
			dsChiTietPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (dsChiTietPhong == null || dsChiTietPhong.isEmpty()) {
			return 0;
		}

		double tongTienCoc = 0;

		for (ChiTietPhieuDatPhong ct : dsChiTietPhong) {
			// Lấy giá phòng từ loại phòng
			double tienCoc = ct.getTienDatCoc();
			tongTienCoc += tienCoc;
		}
		return tongTienCoc;
	}

	public double tinhTienPhong() {
		List<ChiTietPhieuDatPhong> dsChiTietPhong = null;
		try {
			dsChiTietPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (dsChiTietPhong == null || dsChiTietPhong.isEmpty()) {
			return 0;
		}

		double tongTien = 0;

		for (ChiTietPhieuDatPhong ct : dsChiTietPhong) {
			// Lấy giá phòng từ loại phòng
			double giaPhong = ct.getPhong().getLoaiPhong().getGiaPhong();
			tongTien += giaPhong;
		}
		return tongTien;
	}

//	public double tinhTongTienPhong() {
//		List<ChiTietPhieuDatPhong> dsChiTietPhong = null;
//		try {
//			dsChiTietPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(maPhieuDatPhong);
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		if (dsChiTietPhong == null || dsChiTietPhong.isEmpty()) {
//			return 0;
//		}
//		double tongTien = 0;
//		
//		for (ChiTietPhieuDatPhong ct : dsChiTietPhong) {
//			// Tính số ngày thuê (làm tròn lên)
//			long soNgayThue = ChronoUnit.DAYS.between(ct.getNgayDen().toLocalDate(), ct.getNgayDi().toLocalDate());
//			if (ct.getNgayDen().getHour() < 4) {
//				soNgayThue++;
//			}
//			// Lấy giá phòng từ loại phòng
//			double giaPhong = ct.getPhong().getLoaiPhong().getGiaPhong();
//
//			// Tính tiền cho phòng này
//			if (soNgayThue < 1) {
//				tongTien += giaPhong;
//			}
//			tongTien += giaPhong * soNgayThue;
//		}
//		return tongTien;
//	}

	public double tinhTongTienPhong() {
		List<ChiTietPhieuDatPhong> dsChiTietPhong = null;
		try {
			dsChiTietPhong = new DAO_ChiTietPhieuDatPhong().getChiTietTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (dsChiTietPhong == null || dsChiTietPhong.isEmpty()) {
			return 0;
		}

		double tongTien = 0;

		for (ChiTietPhieuDatPhong ct : dsChiTietPhong) {
			// Tính số ngày thuê (làm tròn lên)
			long soNgayThue = ct.tinhDemO();
			// Lấy giá phòng từ loại phòng
			double giaPhong = ct.getPhong().getLoaiPhong().getGiaPhong();

			// Tính tiền cho phòng này
//			if (soNgayThue < 1) {
//				tongTien += giaPhong/2;
//			}
			tongTien += giaPhong * soNgayThue;
		}

		return tongTien;
	}

	/**
	 * Tính tổng tiền dịch vụ đã sử dụng
	 * 
	 * @return tổng tiền dịch vụ
	 */
	public double tinhTienDichVu() {
		List<ChiTietDichVu> dsDichVu = null;
		try {
			dsDichVu = new DAO_ChiTietDichVu().getDanhSachChiTietDichVuTheoPhieuDatPhong(maPhieuDatPhong);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (dsDichVu == null || dsDichVu.isEmpty()) {
			return 0;
		}

		double tongTien = 0;

		for (ChiTietDichVu dv : dsDichVu) {
			// Lấy giá dịch vụ và nhân với số lượng
			tongTien += dv.getDichVu().getGiaDichVu() * dv.getSoLuong();
		}

		return tongTien;
	}

	public double tinhTienComBo()
	{
		List<ChiTietComBo> dsComboDichVu = null;
		dsComboDichVu = new DAO_ChiTietComBo().getChiTietComboTheoMaPhieu(maPhieuDatPhong);
		if(dsComboDichVu == null || dsComboDichVu.isEmpty()) {
			return 0;
		}
		double tongTien = 0;
		for (ChiTietComBo cb : dsComboDichVu) {
			// Lấy giá dịch vụ và nhân với số lượng
			tongTien += cb.getSoLuong() * cb.getComBoDichVu().getGiaTien();
		}return tongTien;

	}
	
	public double tinhTongTienDichVu() {
		return tinhTienComBo() + tinhTienDichVu();
	}
	
	@Override
	public String toString() {
		return "PhieuDatPhong [maPhieuDatPhong=" + maPhieuDatPhong + ", nhanVien=" + nhanVien + ", khachHang="
				+ khachHang + ", ngayDat=" + ngayDat + ", trangThai=" + trangThai + ", tongSoNguoiO=" + soNguoiLon
				+ soTreEm + "]";
	}

}