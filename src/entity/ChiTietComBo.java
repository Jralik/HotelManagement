package entity;

import java.time.LocalDateTime;

public class ChiTietComBo {
	private ComBoDichVu comBoDichVu;
	private int soLuong;
	private ChiTietPhieuDatPhong chiTietPhieuDatPhong;
	private LocalDateTime ngayDat;
	private Phong phong;

	public ChiTietComBo(ComBoDichVu comBoDichVu, int soLuong, ChiTietPhieuDatPhong chiTietPhieuDatPhong,
			LocalDateTime ngayDat, Phong phong) {
		setComBoDichVu(comBoDichVu);
		setSoLuong(soLuong);
		setChiTietPhieuDatPhong(chiTietPhieuDatPhong);
		setNgayDat(ngayDat);
		setPhong(phong);
	}

	public ChiTietComBo() {
		super();
	}

	public ComBoDichVu getComBoDichVu() {
		return comBoDichVu;
	}

	public void setComBoDichVu(ComBoDichVu cb) {
	    if (cb == null) {
	        throw new IllegalArgumentException("Dịch vụ không tồn tại");
	    }
	    this.comBoDichVu = cb;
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
		return "ChiTietComBo[comBoDichVu=" + comBoDichVu + ", soLuong=" + soLuong + ", chiTietPhieuDatPhong="
				+ chiTietPhieuDatPhong + ", ngayDat=" + ngayDat + ", phong=" + phong + "]";
	}
}
