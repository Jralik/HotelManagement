package entity;

import java.time.LocalDateTime;

public class NhanVien {

	private String maNhanVien;
	private String tenNhanVien;
	private String loaiNhanVien;
	private LocalDateTime ngayVaoLam;
	private TaiKhoan taiKhoan;
	private String sDT;
	private String email;
	private String trangThai;
	public NhanVien(String maNhanVien, String tenNhanVien, String loaiNhanVien, LocalDateTime ngayVaoLam,
			TaiKhoan taiKhoan, String sDT, String email, String trangThai) {
		super();
		this.maNhanVien = maNhanVien;
		this.tenNhanVien = tenNhanVien;
		this.loaiNhanVien = loaiNhanVien;
		this.ngayVaoLam = ngayVaoLam;
		this.taiKhoan = taiKhoan;
		this.sDT = sDT;
		this.email = email;
		this.trangThai = trangThai;
	}
	public NhanVien(String maNhanVien) {
		super();
		this.maNhanVien = maNhanVien;
	}
	public NhanVien() {
		super();
	}
	public String getMaNhanVien() {
		return maNhanVien;
	}
	public void setMaNhanVien(String maNhanVien) {
		this.maNhanVien = maNhanVien;
	}
	public String getTenNhanVien() {
		return tenNhanVien;
	}
	public void setTenNhanVien(String tenNhanVien) {
		this.tenNhanVien = tenNhanVien;
	}
	public String getLoaiNhanVien() {
		return loaiNhanVien;
	}
	public void setLoaiNhanVien(String loaiNhanVien) {
		this.loaiNhanVien = loaiNhanVien;
	}
	public LocalDateTime getNgayVaoLam() {
		return ngayVaoLam;
	}
	public void setNgayVaoLam(LocalDateTime ngayVaoLam) {
		this.ngayVaoLam = ngayVaoLam;
	}
	public TaiKhoan getTaiKhoan() {
		return taiKhoan;
	}
	public void setTaiKhoan(TaiKhoan taiKhoan) {
		this.taiKhoan = taiKhoan;
	}
	public String getsDT() {
		return sDT;
	}
	public void setsDT(String sDT) {
		this.sDT = sDT;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	
}