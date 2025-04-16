package entity;

public class LoaiPhong {
    private String tenLoaiPhong;
    private String maLoaiPhong;
    private String moTa;
    private Double giaPhong;
    private int soNguoiO;
    private int soGiuong;
    
    // Constructor mặc định
    public LoaiPhong() {
    }
    
    // Constructor đầy đủ
    public LoaiPhong(String tenLoaiPhong, String maLoaiPhong, String moTa, int soNguoiO, int soGiuong, double giaPhong) {
        setMaLoaiPhong(maLoaiPhong);
        setTenLoaiPhong(tenLoaiPhong);
        setMoTa(moTa);
        setSoNguoiO(soNguoiO);
        setSoGiuong(soGiuong);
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
        if (!maLoaiPhong.matches("^(SP|SR|DR|PS)$")) {
            throw new IllegalArgumentException("Mã loại phòng phải là SP, SR, DR hoặc PS");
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
        switch (this.maLoaiPhong) {
            case "SP":
                if (soNguoiO != 2 && soNguoiO != 3) {
                    throw new IllegalArgumentException("Số người ở phải là 2 hoặc 3 cho loại phòng SP");
                }
                break;
            case "SR":
                // Theo yêu cầu không có SR, nhưng thêm vào phòng trường hợp
                break;
            case "DR":
                if (soNguoiO != 4) {
                    throw new IllegalArgumentException("Số người ở phải là 4 cho loại phòng DR");
                }
                break;
            case "PS":
                if (soNguoiO != 5) {
                    throw new IllegalArgumentException("Số người ở phải là 5 cho loại phòng PS");
                }
                break;
            default:
                throw new IllegalStateException("Mã loại phòng chưa được thiết lập");
        }
        this.soNguoiO = soNguoiO;
    }
    
    public int getSoGiuong() {
        return soGiuong;
    }
    
    public void setSoGiuong(int soGiuong) {
        switch (this.maLoaiPhong) {
            case "SP":
                if (soGiuong != 1 && soGiuong != 2) {
                    throw new IllegalArgumentException("Số giường phải là 1 hoặc 2 cho loại phòng SP");
                }
                break;
            case "SR":
                // Theo yêu cầu không có SR, nhưng thêm vào phòng trường hợp
                break;
            case "DR":
                if (soGiuong != 2) {
                    throw new IllegalArgumentException("Số giường phải là 2 cho loại phòng DR");
                }
                break;
            case "PS":
                if (soGiuong != 1) {
                    throw new IllegalArgumentException("Số giường phải là 1 cho loại phòng PS");
                }
                break;
            default:
                throw new IllegalStateException("Mã loại phòng chưa được thiết lập");
        }
        this.soGiuong = soGiuong;
    }
    
    @Override
    public String toString() {
        return String.format("Loại phòng: %s - Mã: %s - Mô tả: %s - Số người: %d - Số giường: %d - Giá: %.2f",
                            tenLoaiPhong, maLoaiPhong, moTa, soNguoiO, soGiuong, giaPhong);
    }
}