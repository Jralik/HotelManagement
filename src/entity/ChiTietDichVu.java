package entity;

import java.time.LocalDateTime;

public class ChiTietDichVu {

	private DichVu dichVu;
	private int soLuong;
	private ChiTietPhieuDatPhong chiTietPhieuDatPhong;
	private LocalDateTime ngayHetHan;
	private HoaDon hoaDon;

	public ChiTietDichVu(DichVu dichVu, int soLuong, ChiTietPhieuDatPhong chiTietPhieuDatPhong,
			LocalDateTime ngayHetHan, HoaDon hoaDon) {
		setDichVu(dichVu);
		setSoLuong(soLuong);
		setChiTietPhieuDatPhong(chiTietPhieuDatPhong);
		setNgayHetHan(ngayHetHan);
		setHoaDon(hoaDon);
	}

	public ChiTietDichVu(DichVu dichVu, ChiTietPhieuDatPhong chiTietPhieuDatPhong, HoaDon hoaDon) {
		setDichVu(dichVu);
		setChiTietPhieuDatPhong(chiTietPhieuDatPhong);
		setHoaDon(hoaDon);
	}

	public ChiTietDichVu() {
		super();
	}

	public DichVu getDichVu() {
		return dichVu;
	}

	public void setDichVu(DichVu dv) {
	    if (dv == null) {
	        throw new IllegalArgumentException("Dịch vụ không tồn tại");
	    }
	    this.dichVu = dv;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int sl) {
	    if (sl < 1) {
	        throw new IllegalArgumentException("Số lượng không bé hơn 1");
	    }
	    this.soLuong = sl;
	}

	public ChiTietPhieuDatPhong getChiTietPhieuDatPhong() {
		return chiTietPhieuDatPhong;
	}

	public void setChiTietPhieuDatPhong(ChiTietPhieuDatPhong chiTietPhieuDatPhong) {
	    if (chiTietPhieuDatPhong == null) {
	        throw new IllegalArgumentException("Phiếu không tồn tại");
	    }
	    this.chiTietPhieuDatPhong = chiTietPhieuDatPhong;
	}

	public LocalDateTime getNgayHetHan() {
		return ngayHetHan;
	}

	public void setNgayHetHan(LocalDateTime ngay) {
	    if (ngay == null || ngay.isBefore(LocalDateTime.now())) {
	        throw new IllegalArgumentException("Ngày hết hạn nhỏ hơn ngày hiện tại");
	    }
	    this.ngayHetHan = ngay;
	}

	public HoaDon getHoaDon() {
		return hoaDon;
	}

	public void setHoaDon(HoaDon hoaDon) {
	    if (hoaDon == null) {
	        throw new IllegalArgumentException("Hóa đơn không tồn tại");
	    }
	    this.hoaDon = hoaDon;
	}

	@Override
	public String toString() {
		return "ChiTietDichVu [dichVu=" + dichVu + ", soLuong=" + soLuong + ", chiTietPhieuDatPhong="
				+ chiTietPhieuDatPhong + ", ngayHetHan=" + ngayHetHan + ", hoaDon=" + hoaDon + "]";
	}

}