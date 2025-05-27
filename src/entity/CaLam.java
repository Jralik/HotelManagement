package entity;

import java.time.LocalDateTime;

public class CaLam {
    private String maCaLam;
    private NhanVien nhanVien;
    private String trangThai;
    private double tienQuy;
    private LocalDateTime thoiGianMo;
    private LocalDateTime thoiGianKet;

    public static final String DANG_HOAT_DONG = "Đang mở";
    public static final String DA_KET_THUC = "Đã đóng";

    public CaLam() {
    }

    public CaLam(String maCaLam, NhanVien nhanVien, String trangThai, double tienQuy, LocalDateTime thoiGianMo, LocalDateTime thoiGianKet) {
        setMaCaLam(maCaLam);
        setNhanVien(nhanVien);
        setTrangThai(trangThai);
        setTienQuy(tienQuy);
        setThoiGianMo(thoiGianMo);
        setThoiGianKet(thoiGianKet);
    }

    // Getter và Setter với validation
    public String getMaCaLam() { return maCaLam; }

    public void setMaCaLam(String maCaLam) {
        if (maCaLam == null || !maCaLam.matches("^CL\\d{6}$")) {
            throw new IllegalArgumentException("Mã ca làm không hợp lệ");
        }
        this.maCaLam = maCaLam;
    }

    public NhanVien getNhanVien() { return nhanVien; }

    public void setNhanVien(NhanVien nhanVien) {
        if (nhanVien == null) throw new IllegalArgumentException("Nhân viên không được null");
        this.nhanVien = nhanVien;
    }

    public String getTrangThai() { return trangThai; }

    public void setTrangThai(String trangThai) {
        if (!trangThai.equals(DANG_HOAT_DONG) && !trangThai.equals(DA_KET_THUC)) {
            throw new IllegalArgumentException("Trạng thái không hợp lệ");
        }
        this.trangThai = trangThai;
    }

    public double getTienQuy() { return tienQuy; }

    public void setTienQuy(double tienQuy) {
        if (tienQuy < 0) throw new IllegalArgumentException("Tiền quỹ không được âm");
        this.tienQuy = tienQuy;
    }

    public LocalDateTime getThoiGianMo() { return thoiGianMo; }

    public void setThoiGianMo(LocalDateTime thoiGianMo) {
        if (thoiGianMo == null) throw new IllegalArgumentException("Thời gian mở không được null");
        this.thoiGianMo = thoiGianMo;
    }

    public LocalDateTime getThoiGianKet() { return thoiGianKet; }

    public void setThoiGianKet(LocalDateTime thoiGianKet) {
        if (thoiGianKet != null && thoiGianMo != null && thoiGianKet.isBefore(thoiGianMo)) {
            throw new IllegalArgumentException("Thời gian kết phải sau thời gian mở");
        }
        this.thoiGianKet = thoiGianKet;
    }
}