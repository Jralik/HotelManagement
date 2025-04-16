package entity;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class HoaDonHoanTien {

	private String maHDHT;
	private NhanVien nhanVien;
	private LocalDateTime ngayHuyPhong;
	private double tienHoanTra;
	private PhieuDatPhong phieuDatPhong;
	private HoaDon hoaDon;

	public void setMaHDHT(String maHDHT) {
	    if (maHDHT == null || !maHDHT.matches("^HDHT\\d{6}(LT|QL)$")) {
	        throw new IllegalArgumentException("Mã hóa đơn hủy phòng không hợp lệ");
	    }
	    this.maHDHT = maHDHT;
	}

	public void setNhanVien(NhanVien nv) {
	    if (nv == null) {
	        throw new IllegalArgumentException("Nhân viên không tồn tại");
	    }
	    this.nhanVien = nv;
	}

	public void setHoaDon(HoaDon hoaDon) {
	    if (hoaDon == null) {
	        throw new IllegalArgumentException("Hóa đơn không tồn tại");
	    }
	    this.hoaDon = hoaDon;
	}

	public void setNgayHuyPhong(LocalDateTime ngay) {
	    if (ngay == null || ngay.isAfter(LocalDateTime.now())) {
	        throw new IllegalArgumentException("Ngày hủy phòng lớn hơn ngày hiện tại");
	    }
	    this.ngayHuyPhong = ngay;
	}

	public void setTienHoanTra(double tien) {
	    if (tien < 0) {
	        throw new IllegalArgumentException("Số tiền bé hơn không");
	    }
	    this.tienHoanTra = tien;
	}

	public void setTienHoanTraTheoThoiGian() {
	    if (phieuDatPhong == null) {
	        throw new IllegalArgumentException("Phiếu không tồn tại");
	    }

	    LocalDateTime ngayNhanPhong = phieuDatPhong.getNgayDat(); 
	    long daysBetween = ChronoUnit.DAYS.between(ngayHuyPhong.toLocalDate(), ngayNhanPhong.toLocalDate());
	    double tienCoc = phieuDatPhong.getTongTienDatCoc(); 

	    if (daysBetween > 7) {
	        this.tienHoanTra = tienCoc;
	    } else if (daysBetween >= 3) {
	        this.tienHoanTra = tienCoc * 0.5;
	    } else {
	        this.tienHoanTra = 0;
	    }
	}

	public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
	    if (phieuDatPhong == null) {
	        throw new IllegalArgumentException("Phiếu không tồn tại");
	    }
	    this.phieuDatPhong = phieuDatPhong;
	}


}