package entity;
public class Phong {

	private String maPhong;
	private String tenPhong;
	private LoaiPhong loaiPhong;
	private int soTang;
	private String trangThai;
	
	public Phong(String maPhong, String tenPhong, LoaiPhong loaiPhong, int soTang, String trangThai) {
		super();
		this.maPhong = maPhong;
		this.tenPhong = tenPhong;
		this.loaiPhong = loaiPhong;
		this.soTang = soTang;
		this.trangThai = trangThai;
	}
	public Phong() {
		// TODO Auto-generated constructor stub
	}
	public String getMaPhong() {
		return maPhong;
	}
	public void setMaPhong(String maPhong) {
		this.maPhong = maPhong;
	}
	public String getTenPhong() {
		return tenPhong;
	}
	public void setTenPhong(String tenPhong) {
		this.tenPhong = tenPhong;
	}
	public LoaiPhong getLoaiPhong() {
		return loaiPhong;
	}
	public void setLoaiPhong(LoaiPhong loaiPhong) {
		this.loaiPhong = loaiPhong;
	}
	public int getSoTang() {
		return soTang;
	}
	public void setSoTang(int soTang) {
		this.soTang = soTang;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}
}