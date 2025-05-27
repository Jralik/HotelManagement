package entity;

import java.time.LocalDateTime;

public class ChiTietDichVu {

	private DichVu dichVu;
	private int soLuong;
	private ChiTietPhieuDatPhong chiTietPhieuDatPhong;
	private LocalDateTime ngayDat;
	private Phong phong;

	public ChiTietDichVu(DichVu dichVu, int soLuong, ChiTietPhieuDatPhong chiTietPhieuDatPhong,
			LocalDateTime ngayDat, Phong phong) {
		setDichVu(dichVu);
		setSoLuong(soLuong);
		setChiTietPhieuDatPhong(chiTietPhieuDatPhong);
		setNgayDat(ngayDat);
		setPhong(phong);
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

	public LocalDateTime getNgayDat() {
		return ngayDat;
	}

	public void setNgayDat(LocalDateTime ngay) {
	    this.ngayDat = ngay;
	}

	public Phong getPhong() {
		return phong;
	}

	public void setPhong(Phong phong) {
	    if (phong == null) {
	        throw new IllegalArgumentException("Phòng không tồn tại");
	    }
	    this.phong = phong;
	}

	@Override
	public String toString() {
		return "ChiTietDichVu [dichVu=" + dichVu + ", soLuong=" + soLuong + ", chiTietPhieuDatPhong="
				+ chiTietPhieuDatPhong + ", ngayDat=" + ngayDat + ", phong=" + phong + "]";
	}
}
