package entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PhieuDatPhong {
    private String maPhieuDatPhong;
    private NhanVien nhanVien;
    private KhachHang khachHang;
    private LocalDateTime ngayDat;
    private int trangThai;
    private int tongSoNguoiO;
    
    // Biến static để tự động tăng số thứ tự
    private static int counter = 1;
    
    // Constructor mặc định
    public PhieuDatPhong() {
        this.ngayDat = LocalDateTime.now();
        this.trangThai = 0; // Mặc định là trạng thái đặt
    }
    
    // Constructor đầy đủ
    public PhieuDatPhong(String loaiPhong, NhanVien nhanVien, KhachHang khachHang, 
                        int trangThai, int tongSoNguoiO) {
        setMaPhieuDatPhong(generateMaPhieuDatPhong(loaiPhong));
        setNhanVien(nhanVien);
        setKhachHang(khachHang);
        setNgayDat(LocalDateTime.now());
        setTrangThai(trangThai);
        setTongSoNguoiO(tongSoNguoiO);
    }
    
    // Phương thức tự động tạo mã phiếu đặt phòng
    private String generateMaPhieuDatPhong(String loaiPhong) {
        if (!loaiPhong.matches("^(SP|SR|DR|PS)$")) {
            throw new IllegalArgumentException("Loại phòng không hợp lệ");
        }
        String sttPart = String.format("%06d", counter++);
        return loaiPhong + sttPart;
    }
    
    // Getter và Setter
    public String getMaPhieuDatPhong() {
        return maPhieuDatPhong;
    }
    
    public void setMaPhieuDatPhong(String maPhieuDatPhong) {
        if (!maPhieuDatPhong.matches("^(SP|SR|DR|PS)\\d{6}$")) {
            throw new IllegalArgumentException("Mã phiếu đặt phòng không hợp lệ");
        }
        this.maPhieuDatPhong = maPhieuDatPhong;
    }
    
    public NhanVien getNhanVien() {
        return nhanVien;
    }
    
    public void setNhanVien(NhanVien nhanVien) {
        if (nhanVien == null) {
            throw new IllegalArgumentException("Nhân viên không hợp lệ");
        }
        this.nhanVien = nhanVien;
    }
    
    public KhachHang getKhachHang() {
        return khachHang;
    }
    
    public void setKhachHang(KhachHang khachHang) {
        if (khachHang == null) {
            throw new IllegalArgumentException("Khách hàng không hợp lệ");
        }
        this.khachHang = khachHang;
    }
    
    public LocalDateTime getNgayDat() {
        return ngayDat;
    }
    
    public void setNgayDat(LocalDateTime ngayDat) {
        if (ngayDat == null || ngayDat.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Ngày chọn không hợp lệ");
        }
        this.ngayDat = ngayDat;
    }
    
    public int getTrangThai() {
        return trangThai;
    }
    
    public void setTrangThai(int trangThai) {
        if (trangThai < 0 || trangThai > 3) {
            throw new IllegalArgumentException("Trạng thái không hợp lệ");
        }
        this.trangThai = trangThai;
    }
    
    public String getTrangThaiAsString() {
        switch (trangThai) {
            case 0: return "Đã đặt";
            case 1: return "Check-in";
            case 2: return "Check-out";
            case 3: return "Đã hủy";
            default: return "Không xác định";
        }
    }
    
    public int getTongSoNguoiO() {
        return tongSoNguoiO;
    }
    
    public void setTongSoNguoiO(int tongSoNguoiO) {
        if (tongSoNguoiO < 1) {
            throw new IllegalArgumentException("Tổng số người ở phải >= 1");
        }
        this.tongSoNguoiO = tongSoNguoiO;
    }
    
    // Phương thức tính tổng tiền đặt cọc
    public double getTongTienDatCoc() {
        // Cần triển khai logic tính toán dựa trên chi tiết phiếu đặt phòng
        // Hiện tại trả về 0, cần bổ sung sau khi có lớp ChiTietPhieuDatPhong
        return 0;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("Mã phiếu: %s - NV: %s - KH: %s - Ngày đặt: %s - Trạng thái: %s - Số người: %d",
                            maPhieuDatPhong, 
                            nhanVien != null ? nhanVien.getTenNhanVien() : "null",
                            khachHang != null ? khachHang.getTenKhachHang() : "null",
                            ngayDat.format(formatter),
                            getTrangThaiAsString(),
                            tongSoNguoiO);
    }
    
    // Reset counter (nếu cần)
    public static void resetCounter() {
        counter = 1;
    }
}