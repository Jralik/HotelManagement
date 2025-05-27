package entity;

public class LoaiPhong {
    private String tenLoaiPhong;
    private String maLoaiPhong;
    private String moTa;
    private Double giaPhong;
    private int soNguoiO;
    
    // Constructor mặc định
    public LoaiPhong() {
    }
    
    // Constructor đầy đủ
    public LoaiPhong(String tenLoaiPhong, String maLoaiPhong, String moTa, double giaPhong, int soNguoiO) {
        setMaLoaiPhong(maLoaiPhong);
        setTenLoaiPhong(tenLoaiPhong);
        setMoTa(moTa);
        setSoNguoiO(soNguoiO);
        setGiaPhong(giaPhong);
    }
    
    // Getter và Setter
    public String getTenLoaiPhong() {
        return tenLoaiPhong;
    }
    
    public void setTenLoaiPhong(String tenLoaiPhong) {
        if (tenLoaiPhong == null || tenLoaiPhong.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên Phòng không được rỗng");
        }
        this.tenLoaiPhong = tenLoaiPhong;
    }
    
    public String getMaLoaiPhong() {
        return maLoaiPhong;
    }
    
    public void setMaLoaiPhong(String maLoaiPhong) {
        if (!maLoaiPhong.matches("^(SP|SR|DR|PS).*")) {
            throw new IllegalArgumentException("Mã loại phòng phải bắt đầu là SP, SR, DR hoặc PS");
        }
        this.maLoaiPhong = maLoaiPhong;
    }
    
    public String getMoTa() {
        return moTa;
    }
    
    public void setMoTa(String moTa) {
        if (moTa == null || moTa.trim().isEmpty()) {
            throw new IllegalArgumentException("Mô tả không được rỗng");
        }
        this.moTa = moTa;
    }
    
    public Double getGiaPhong() {
        return giaPhong;
    }
    
    public void setGiaPhong(Double giaPhong) {
        if (giaPhong < 0) {
            throw new IllegalArgumentException("Giá Phòng >=0");
        }
        this.giaPhong = giaPhong;
    }
    
    public int getSoNguoiO() {
        return soNguoiO;
    }
    
    public void setSoNguoiO(int soNguoiO) {
        if (soNguoiO < 1) {
            throw new IllegalArgumentException("Số người ở >= 1");
        }
        this.soNguoiO = soNguoiO;
    }

    
    
    @Override
    public String toString() {
        return String.format("Loại phòng: %s - Mã: %s - Mô tả: %s - Số người: %d - Số giường: %d - Giá: %.2f",
                            tenLoaiPhong, maLoaiPhong, moTa, soNguoiO, giaPhong);
    }
}