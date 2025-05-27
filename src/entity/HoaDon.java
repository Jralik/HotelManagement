package entity;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import dao.DAO_PhuThu;

public class HoaDon {
    private String maHD;
    private LocalDateTime ngayLapHoaDon;
    private double thueVAT;
    private double thueDichVu;
    private NhanVien nhanVien;
    private KhachHang khachHang;
    private PhieuDatPhong phieuDatPhong;
    private KhuyenMai khuyenMai;
    private double thanhTien;
    private String trangThai;

    // Constructors
    public HoaDon() {
    }

    public HoaDon(String maHD, LocalDateTime ngayLapHoaDon, double thueVAT, double thueDichVu, 
                 NhanVien nhanVien, KhachHang khachHang, PhieuDatPhong phieuDatPhong, 
                 KhuyenMai khuyenMai, String trangThai) {
        this.maHD = maHD;
        this.ngayLapHoaDon = ngayLapHoaDon;
        this.thueVAT = thueVAT;
        this.thueDichVu = thueDichVu;
        this.nhanVien = nhanVien;
        this.khachHang = khachHang;
        this.phieuDatPhong = phieuDatPhong;
        this.khuyenMai = khuyenMai;
        this.thanhTien = this.getThanhTien();
        this.trangThai = trangThai;
    }

    // Getters and Setters
    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public LocalDateTime getNgayLapHoaDon() {
        return ngayLapHoaDon;
    }

    public void setNgayLapHoaDon(LocalDateTime ngayLapHoaDon) {
        this.ngayLapHoaDon = ngayLapHoaDon;
    }

    public double getThueVAT() {
        return thueVAT;
    }

    public void setThueVAT(double thueVAT) {
        this.thueVAT = thueVAT;
    }

    public double getThueDichVu() {
        return thueDichVu;
    }

    public void setThueDichVu(double thueDichVu) {
        this.thueDichVu = thueDichVu;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public PhieuDatPhong getPhieuDatPhong() {
        return phieuDatPhong;
    }

    public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
        this.phieuDatPhong = phieuDatPhong;
    }

    public KhuyenMai getKhuyenMai() {
        return khuyenMai;
    }

    public void setKhuyenMai(KhuyenMai khuyenMai) {
        this.khuyenMai = khuyenMai;
    }

    public double tinhTienPhuThu() {
    	//Lấy phụ thu nếu có
    	double tienPhuThu = 0; 
    	try {
			List<PhuThu> phuThuCuaPhong = new DAO_PhuThu().getPhuThuTheoHoaDon(this.maHD);
			for(int i = 0; i < phuThuCuaPhong.size(); i++) {
				tienPhuThu += phuThuCuaPhong.get(i).getTienPhuThu();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tienPhuThu;
    }
    
    public double tinhThanhTien() {
    	//Lấy phụ thu nếu có
    	double tienPhuThu = tinhTienPhuThu(); 
    	
        // Lấy tổng tiền phòng từ phiếu đặt phòng
        double tienPhong = phieuDatPhong.tinhTongTienPhong();
        
        // Lấy tổng tiền dịch vụ từ phiếu đặt phòng
        double tienDichVu = phieuDatPhong.tinhTongTienDichVu();
        
        // Tính tổng tiền trước thuế
        double tongTienTruocThue = tienPhong + tienDichVu;
        
        // Tính tổng thuế
        double tongThue = ((tongTienTruocThue + tienPhuThu) * thueVAT / 100) + 
                         (tongTienTruocThue * thueDichVu / 100);
        
        // Tính tổng tiền sau thuế
        double tongTienSauThue = tongTienTruocThue + tongThue + tienPhuThu;
        
        // Áp dụng khuyến mãi nếu có
        if (khuyenMai != null) {
            double giamGia = khuyenMai.getGiamGia(); // Giả sử getGiamGia() trả về số tiền hoặc %
            // Nếu giảm giá tính theo %
            tongTienSauThue = tongTienSauThue - tongTienTruocThue * giamGia/100;
        } 
        this.thanhTien = tongTienSauThue;
        return this.thanhTien;
    }

    // Getter và Setter (cập nhật setThanhTien)
    public double getThanhTien() {
        return tinhThanhTien();
    }

    public void setThanhTien(double thanhTien) {
        // Chỉ cho phép set giá trị khi đã có đầy đủ thông tin
        if (phieuDatPhong != null) {
            this.thanhTien = thanhTien;
        } else {
            throw new IllegalStateException("Không thể set thành tiền khi chưa có phiếu đặt phòng");
        }
    }


    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    // equals() and hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HoaDon hoaDon = (HoaDon) o;
        return Objects.equals(maHD, hoaDon.maHD);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maHD);
    }

    // toString()
    @Override
    public String toString() {
        return "HoaDon{" +
                "maHD='" + maHD + '\'' +
                ", ngayLapHoaDon=" + ngayLapHoaDon +
                ", thueVAT=" + thueVAT +
                ", thueDichVu=" + thueDichVu +
                ", nhanVien=" + nhanVien +
                ", khachHang=" + khachHang +
                ", phieuDatPhong=" + phieuDatPhong +
                ", khuyenMai=" + khuyenMai +
                ", thanhTien=" + thanhTien +
                ", trangThai='" + trangThai + '\'' +
                '}';
    }
}