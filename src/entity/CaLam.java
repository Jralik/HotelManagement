package entity;

import java.time.LocalDateTime;

public class CaLam {
	private String maCaLam;
	private NhanVien nhanVien;
	private String trangThai;
	private double tienQuy;
	private LocalDateTime thoiGianMo;
	private LocalDateTime thoiGianKet;

	public CaLam(String maCaLam, NhanVien nhanVien, String trangThai, double tienQuy, LocalDateTime thoiGianMo,
			LocalDateTime thoiGianKet) {
		setMaCaLam(maCaLam);
		setNhanVien(nhanVien);
		setTrangThai(trangThai);
		setTienQuy(tienQuy);
		setThoiGianMo(thoiGianMo);
		setThoiGianKet(thoiGianKet);
	}

	public CaLam(String maCaLam) {
		setMaCaLam(maCaLam);
	}

	public CaLam() {
		super();
	}

	public String getMaCaLam() {
		return maCaLam;
	}

	public void setMaCaLam(String maCaLam) {
		if (maCaLam == null || !maCaLam.matches("^CL\\d{6}$")) {
			throw new IllegalArgumentException("Mã ca làm phải có định dạng 'CL' + 6 chữ số, ví dụ: CL001234.");
		}
		this.maCaLam = maCaLam;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		if (nhanVien == null) {
			throw new IllegalArgumentException("Mã ca làm không được để trống (null).");
		}
		this.nhanVien = nhanVien;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		if ("true".equalsIgnoreCase(trangThai)) {
			if (this.tienQuy <= 0) {
				throw new IllegalStateException(
						"Không thể chuyển trạng thái sang true khi tiền quỹ chưa được cập nhật hợp lệ.");
			}
		}
		this.trangThai = trangThai;
	}

	public double getTienQuy() {
		return tienQuy;
	}

	public void setTienQuy(double tienQuy) {
		if (tienQuy <= 0) {
			throw new IllegalArgumentException("Tiền quỹ phải lớn hơn 0.");
		}
		this.tienQuy = tienQuy;
	}

	public LocalDateTime getThoiGianMo() {
		return thoiGianMo;
	}

	public void setThoiGianMo(LocalDateTime thoiGianMo) {
		if (thoiGianMo == null) {
			throw new IllegalArgumentException("Thời gian mở không được để trống.");
		}
		this.thoiGianMo = thoiGianMo;
	}

	public LocalDateTime getThoiGianKet() {
		return thoiGianKet;
	}

	public void setThoiGianKet(LocalDateTime thoiGianKet) {
		if (thoiGianKet == null) {
			throw new IllegalArgumentException("Thời gian kết không được để trống.");
		}
		if (this.thoiGianMo == null) {
			throw new IllegalStateException("Thời gian mở phải được thiết lập trước khi đặt thời gian kết.");
		}
		if (!thoiGianKet.isAfter(this.thoiGianMo)) {
			throw new IllegalArgumentException("Thời gian kết phải lớn hơn thời gian mở.");
		}
		this.thoiGianKet = thoiGianKet;
	}

	@Override
	public String toString() {
		return "CaLam [maCaLam=" + maCaLam + ", nhanVien=" + nhanVien + ", trangThai=" + trangThai + ", tienQuy="
				+ tienQuy + ", thoiGianMo=" + thoiGianMo + ", thoiGianKet=" + thoiGianKet + "]";
	}
}