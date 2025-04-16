package entity;

public class KhuyenMai {
    private String maKhuyenMai;
    private double giamGia;
    private String trangThai;
    private String tenKhuyenMai;
    
    // Biến static để tự động tăng mã khuyến mãi
    private static int counter = 1;
    
    // Constructor mặc định
    public KhuyenMai() {
        this.maKhuyenMai = generateMaKhuyenMai();
        this.trangThai = "0";
        this.giamGia = 0;
    }
    
    // Constructor đầy đủ
    public KhuyenMai(String tenKhuyenMai, String trangThai, double giamGia) {
        this.maKhuyenMai = generateMaKhuyenMai();
        setTenKhuyenMai(tenKhuyenMai);
        setTrangThai(trangThai);
        setGiamGia(giamGia);
    }
    
    // Phương thức tự động tạo mã khuyến mãi
    private String generateMaKhuyenMai() {
        String ma = String.format("KM%06d", counter++);
        return ma;
    }
    
    // Getter và Setter
    public String getMaKhuyenMai() {
        return maKhuyenMai;
    }
    
    public void setMaKhuyenMai(String maKhuyenMai) {
        // Không cho phép set thủ công, chỉ tự động tạo
        // throw new UnsupportedOperationException("Không được phép set mã khuyến mãi thủ công");
        this.maKhuyenMai = maKhuyenMai;
    }
    
    public double getGiamGia() {
        return giamGia;
    }
    
    public void setGiamGia(double giamGia) {
        if (giamGia < 0 || giamGia > 100) {
            throw new IllegalArgumentException("Giá trị giảm giá phải nằm trong khoảng 0-100%");
        }
        this.giamGia = giamGia;
    }
    
    public String getTrangThai() {
        return trangThai;
    }
    
    public void setTrangThai(String trangThai) {
        if (!trangThai.equals("0") && !trangThai.equals("1")) {
            throw new IllegalArgumentException("Trạng thái phải là 0 hoặc 1");
        }
        this.trangThai = trangThai;
    }
    
    public String getTenKhuyenMai() {
        return tenKhuyenMai;
    }
    
    public void setTenKhuyenMai(String tenKhuyenMai) {
        if (tenKhuyenMai == null || tenKhuyenMai.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên khuyến mãi không được để trống");
        }
        if (tenKhuyenMai.length() > 100) {
            throw new IllegalArgumentException("Tên khuyến mãi không được vượt quá 100 ký tự");
        }
        this.tenKhuyenMai = tenKhuyenMai;
    }
    
    @Override
    public String toString() {
        String trangThaiStr = trangThai.equals("1") ? "Đang diễn ra" : "Ngừng khuyến mãi";
        return String.format("Mã khuyến mãi: %s - Tên khuyến mãi: %s - Trạng thái: %s - Giảm giá: %.1f%%", 
                            maKhuyenMai, tenKhuyenMai, trangThaiStr, giamGia);
    }
    
    // Reset counter (nếu cần)
    public static void resetCounter() {
        counter = 1;
    }
}