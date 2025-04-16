package entity;

import java.time.LocalDateTime;

public class HoaDon {

	private String MaHD;
	private LocalDateTime ngayLapHoaDon;
	private double thueVAT;
	private double thueDichVu;
	private NhanVien nhanVien;
	private KhachHang khachHang;
	private ChiTietPhieuDatPhong chiTietPhieuDatPhong;
	private double thanhTien;
	private String trangThai;
	private KhuyenMai khuyenMai;

	public String getMaHD() {
        return MaHD;
    }

    public void setMaHD(String maHD) {
        if (maHD == null || !maHD.matches("^HD\\d{15}$")) {
            throw new IllegalArgumentException("Mã hóa đơn không hợp lệ");
        }
        this.MaHD = maHD;
    }

    public LocalDateTime getNgayLapHoaDon() {
        return ngayLapHoaDon;
    }

    public void setNgayLapHoaDon(LocalDateTime ngayLapHoaDon) {
        if (ngayLapHoaDon == null) {
            throw new IllegalArgumentException("Ngày lập hóa đơn không được để trống");
        }

        LocalDateTime now = LocalDateTime.now();
        // So sánh chỉ phần ngày (không xét giờ phút giây)
        if (!ngayLapHoaDon.toLocalDate().equals(now.toLocalDate())) {
            throw new IllegalArgumentException("Ngày lập hóa đơn phải là ngày hiện tại");
        }

        this.ngayLapHoaDon = ngayLapHoaDon;
    }

    public double getThueVAT() {
        return thueVAT;
    }

    public void setThueVAT(double thueVAT) {
        if (thueVAT != 0.10) {
            throw new IllegalArgumentException("Thuế VAT phải là 10%");
        }
        this.thueVAT = thueVAT;
    }

    public double getThueDichVu() {
        return thueDichVu;
    }

    public void setThueDichVu(double thueDichVu) {
        if (thueDichVu != 0.05) {
            throw new IllegalArgumentException("Thuế dịch vụ phải là 5%");
        }
        this.thueDichVu = thueDichVu;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        if (nhanVien == null) {
            throw new IllegalArgumentException("Nhân viên không được để trống");
        }
        this.nhanVien = nhanVien;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        if (khachHang == null) {
            throw new IllegalArgumentException("Khách hàng không được để trống");
        }
        this.khachHang = khachHang;
    }

    public KhuyenMai getKhuyenMai() {
        return khuyenMai;
    }

    public void setKhuyenMai(KhuyenMai khuyenMai) {
        if (khuyenMai == null) {
            throw new IllegalArgumentException("Khuyến mãi không được để trống");
        }
        this.khuyenMai = khuyenMai;
    }

	public HoaDon(String maHD, LocalDateTime ngayLapHoaDon, double thueVAT, double thueDichVu, NhanVien nhanVien,
			KhachHang khachHang, ChiTietPhieuDatPhong chiTietPhieuDatPhong, double thanhTien, String trangThai,
			KhuyenMai khuyenMai) {
		super();
		MaHD = maHD;
		this.ngayLapHoaDon = ngayLapHoaDon;
		this.thueVAT = thueVAT;
		this.thueDichVu = thueDichVu;
		this.nhanVien = nhanVien;
		this.khachHang = khachHang;
		this.chiTietPhieuDatPhong = chiTietPhieuDatPhong;
		this.thanhTien = thanhTien;
		this.trangThai = trangThai;
		this.khuyenMai = khuyenMai;
	}

	public HoaDon() {
		super();
	}

	@Override
	public String toString() {
		return "HoaDon [MaHD=" + MaHD + ", ngayLapHoaDon=" + ngayLapHoaDon + ", thueVAT=" + thueVAT + ", thueDichVu="
				+ thueDichVu + ", nhanVien=" + nhanVien + ", khachHang=" + khachHang + ", chiTietPhieuDatPhong="
				+ chiTietPhieuDatPhong + ", thanhTien=" + thanhTien + ", trangThai=" + trangThai + ", khuyenMai="
				+ khuyenMai + "]";
	}
    
    
}