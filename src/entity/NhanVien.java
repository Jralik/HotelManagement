package entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

public class NhanVien {
    private String maNhanVien;
    private String tenNhanVien;
    private String loaiNhanVien;
    private LocalDateTime ngayVaoLam;
    private Taikhoan taiKhoan;
    private String sDT;
    private String email;
    private String trangThai;
    
    // Biến static để tự động tăng số thứ tự
    private static int counter = 1;
    
    // Constructor mặc định
    public NhanVien() {
    }
    
    // Constructor đầy đủ
    public NhanVien(String tenNhanVien, String loaiNhanVien, LocalDateTime ngayVaoLam, 
                   Taikhoan taiKhoan, String sDT, String email) {
        setMaNhanVien(generateMaNhanVien(loaiNhanVien, ngayVaoLam));
        setTenNhanVien(tenNhanVien);
        setLoaiNhanVien(loaiNhanVien);
        setNgayVaoLam(ngayVaoLam);
        setTaiKhoan(taiKhoan);
        setSDT(sDT);
        setEmail(email);
    }
    
    // Phương thức tự động tạo mã nhân viên
    private String generateMaNhanVien(String loaiNV, LocalDateTime ngayVL) {
        String yearPart = String.format("%02d", ngayVL.getYear() % 100);
        String sttPart = String.format("%02d", counter++);
        return loaiNV + yearPart + sttPart;
    }
    
    // Getter và Setter
    public String getMaNhanVien() {
        return maNhanVien;
    }
    
    public void setMaNhanVien(String maNhanVien) {
        // Kiểm tra định dạng mã nhân viên: 2 chữ đầu là QL/LT, 2 số năm, 2 số thứ tự
        if (!maNhanVien.matches("^(QL|LT)\\d{4}$")) {
            throw new IllegalArgumentException("Mã nhân viên không hợp lệ");
        }
        this.maNhanVien = maNhanVien;
    }
    
    public String getTenNhanVien() {
        return tenNhanVien;
    }
    
    public void setTenNhanVien(String tenNhanVien) {
        if (tenNhanVien == null || tenNhanVien.trim().isEmpty()) {
            throw new IllegalArgumentException("Họ tên không hợp lệ");
        }
        // In hoa chữ cái đầu mỗi từ
        String[] words = tenNhanVien.trim().split("\\s+");
        StringBuilder formattedName = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                formattedName.append(word.substring(0, 1).toUpperCase())
                           .append(word.substring(1).toLowerCase())
                           .append(" ");
            }
        }
        this.tenNhanVien = formattedName.toString().trim();
    }
    
    public String getLoaiNhanVien() {
        return loaiNhanVien;
    }
    
    public void setLoaiNhanVien(String loaiNhanVien) {
        if (!loaiNhanVien.equals("QL") && !loaiNhanVien.equals("LT")) {
            throw new IllegalArgumentException("Loại nhân viên không hợp lệ");
        }
        this.loaiNhanVien = loaiNhanVien;
    }
    
    public LocalDateTime getNgayVaoLam() {
        return ngayVaoLam;
    }
    
    public void setNgayVaoLam(LocalDateTime ngayVaoLam) {
        if (ngayVaoLam.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Ngày vào làm không được lớn hơn ngày hiện tại");
        }
        this.ngayVaoLam = ngayVaoLam;
    }
    
    public Taikhoan getTaiKhoan() {
        return taiKhoan;
    }
    
    public void setTaiKhoan(Taikhoan taiKhoan) {
        if (taiKhoan == null) {
            throw new IllegalArgumentException("Tài khoản không được rỗng");
        }
        this.taiKhoan = taiKhoan;
    }
    
    public String getSDT() {
        return sDT;
    }
    
    public void setSDT(String sDT) {
        if (sDT == null || sDT.trim().isEmpty()) {
            throw new IllegalArgumentException("Số điện thoại không được rỗng");
        }
        if (!sDT.matches("^(03|05|07|08|09)\\d{8}$")) {
            throw new IllegalArgumentException("Số điện thoại không hợp lệ");
        }
        this.sDT = sDT;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email không được rỗng");
        }
        String emailRegex = "^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!Pattern.matches(emailRegex, email)) {
            throw new IllegalArgumentException("Email không hợp lệ");
        }
        this.email = email;
    }
    
    public String getTrangThai() {
        return trangThai;
    }
    
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("Mã NV: %s - Tên: %s - Loại: %s - Ngày vào làm: %s - SĐT: %s - Email: %s",
                            maNhanVien, tenNhanVien, loaiNhanVien, 
                            ngayVaoLam.format(formatter), sDT, email);
    }
    
    // Reset counter (nếu cần)
    public static void resetCounter() {
        counter = 1;
    }
}