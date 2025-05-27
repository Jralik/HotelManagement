package entity;

public class KhuyenMai {
    private String maKhuyenMai;
    private double giamGia;
    private String trangThai;
    private String tenKhuyenMai;
    private String moTa;
    
    public KhuyenMai(String maKhuyenMai, double giamGia, String trangThai, String tenKhuyenMai) {
        this.maKhuyenMai = maKhuyenMai;
        this.giamGia = giamGia;
        this.trangThai = trangThai;
        this.tenKhuyenMai = tenKhuyenMai;
    }
    
    public KhuyenMai(String maKhuyenMai) {
        this.maKhuyenMai = maKhuyenMai;
    }
    
    public KhuyenMai() {
    }
    
    // Getter và Setter
    public String getMaKhuyenMai() {
        return maKhuyenMai;
    }
    
    public void setMaKhuyenMai(String maKhuyenMai) {
        this.maKhuyenMai = maKhuyenMai;
    }
    
    public double getGiamGia() {
        return giamGia;
    }
    
    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    
    public String getTrangThai() {
        return this.trangThai;
    }
    
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    
    public String getTenKhuyenMai() {
        return tenKhuyenMai;
    }
    
    public void setTenKhuyenMai(String tenKhuyenMai) {
        this.tenKhuyenMai = tenKhuyenMai;
    }
    
    public String getMoTa() {
        return this.moTa;
    }
    
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    
    @Override
    public String toString() {
        return "KhuyenMai [maKhuyenMai=" + maKhuyenMai + ", tenKhuyenMai=" + tenKhuyenMai 
                + ", giamGia=" + giamGia + "%, trangThai=" + trangThai + ", moTa=" + moTa + "]";
    }
}