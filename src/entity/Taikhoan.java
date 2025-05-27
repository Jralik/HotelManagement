package entity;

import java.time.LocalDateTime;

public class TaiKhoan {

	
	
	private String idTaiKhoan;
	private String tenTaiKhoan;
	private String matKhau;
	private LocalDateTime ngayTao;
	
	public TaiKhoan() {
		super();
	}

	public TaiKhoan(LocalDateTime ngayTao) {
		super();
		this.ngayTao = ngayTao;
	}

	public TaiKhoan(String idTaiKhoan, String tenTaiKhoan, String matKhau , LocalDateTime ngayTao) {
		super();
		this.ngayTao = ngayTao;
		this.matKhau = matKhau;
		this.tenTaiKhoan = tenTaiKhoan;
		this.idTaiKhoan = idTaiKhoan;
	}

	public TaiKhoan(String idTaiKhoan) {
		this.idTaiKhoan = idTaiKhoan;
	}

	public LocalDateTime getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public String getTenTaiKhoan() {
		return tenTaiKhoan;
	}

	public void setTenTaiKhoan(String tenTaiKhoan) {
		this.tenTaiKhoan = tenTaiKhoan;
	}

	public String getIdTaiKhoan() {
		return idTaiKhoan;
	}

	public void setIdTaiKhoan(String idTaiKhoan) {
		this.idTaiKhoan = idTaiKhoan;
	}

	@Override
	public String toString() {
		return "Taikhoan [ngayTao=" + ngayTao + ", matKhau=" + matKhau + ", tenTaiKhoan=" + tenTaiKhoan
				+ ", idTaiKhoan=" + idTaiKhoan + "]";
	}

}