package entity;

public class PhuThu {
    private String maPhuThu;
    private String tenPhuThu;
    private double tienPhuThu;
    private HoaDon hoaDon;
    
    // Constructors
    public PhuThu() {}
    
    public PhuThu(String maPhuThu, String tenPhuThu, double tienPhuThu, HoaDon hoaDon) {
        this.maPhuThu = maPhuThu;
        this.tenPhuThu = tenPhuThu;
        this.tienPhuThu = tienPhuThu;
        this.hoaDon = hoaDon;
    }
    
    // Getters and Setters
    public String getMaPhuThu() {
        return maPhuThu;
    }
    
    public void setMaPhuThu(String maPhuThu) {
        this.maPhuThu = maPhuThu;
    }
    
    public String getTenPhuThu() {
        return tenPhuThu;
    }
    
    public void setTenPhuThu(String tenPhuThu) {
        this.tenPhuThu = tenPhuThu;
    }
    
    public double getTienPhuThu() {
        return tienPhuThu;
    }
    
    public void setTienPhuThu(double tienPhuThu) {
        this.tienPhuThu = tienPhuThu;
    }
    
    public HoaDon getHoaDon() {
        return hoaDon;
    }
    
    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }
}