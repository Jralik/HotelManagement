package entity;

import java.time.LocalDateTime;

public class HoaDonHoanTien {

	private String maHDHT;
	private NhanVien nhanVien;
	private LocalDateTime ngayHuyPhong;
	private double tienHoanTra;
	private PhieuDatPhong phieuDatPhong;

	public HoaDonHoanTien() {
		super();
	}

	public HoaDonHoanTien(String maHDHT) {
		super();
		this.maHDHT = maHDHT;
	}

	public HoaDonHoanTien(String maHDHT, NhanVien nhanVien, LocalDateTime ngayHuyPhong, double tienHoanTra,
			PhieuDatPhong phieuDatPhong) {
		super();
		this.maHDHT = maHDHT;
		this.nhanVien = nhanVien;
		this.ngayHuyPhong = ngayHuyPhong;
		this.tienHoanTra = tienHoanTra;
		this.phieuDatPhong = phieuDatPhong;
	}

	public String getMaHDHT() {
		return maHDHT;
	}

	public void setMaHDHT(String maHDHT) {
		this.maHDHT = maHDHT;
	}

	public NhanVien getNhanVien() {
		return nhanVien;
	}

	public void setNhanVien(NhanVien nhanVien) {
		this.nhanVien = nhanVien;
	}

	public LocalDateTime getNgayHuyPhong() {
		return ngayHuyPhong;
	}

	public void setNgayHuyPhong(LocalDateTime ngayHuyPhong) {
		this.ngayHuyPhong = ngayHuyPhong;
	}

	public double getTienHoanTra() {
		return tienHoanTra;
	}

	public void setTienHoanTra(double tienHoanTra) {
		this.tienHoanTra = tienHoanTra;
	}

	public PhieuDatPhong getPhieuDatPhong() {
		return phieuDatPhong;
	}

	public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
		this.phieuDatPhong = phieuDatPhong;
	}

}