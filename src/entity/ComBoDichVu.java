package entity;

import java.util.Objects;

public class ComBoDichVu {

    private String maComBo;
    private String tenComBo;
    private boolean trangThai;
    private String moTa;
    private double giaTien;

    public void setMaComBo(String maComBo) {
        if (maComBo != null && !maComBo.matches("CB\\d{6}")) {
            throw new IllegalArgumentException("Mã combo không hợp lệ. Định dạng đúng: CB + 6 chữ số (VD: CB000123)");
        }
        this.maComBo = maComBo;
    }

    public String getMaComBo() {
        return maComBo;
    }

    public String getTenComBo() {
        return tenComBo;
    }

    public void setTenComBo(String tenComBo) {
        if (tenComBo == null || tenComBo.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên combo không được trống");
        }
        if (tenComBo.length() > 100) {
            throw new IllegalArgumentException("Tên combo không được vượt quá 100 ký tự");
        }
        this.tenComBo = tenComBo;
    }

    public boolean getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        if (moTa == null || moTa.trim().isEmpty()) {
            throw new IllegalArgumentException("Mô tả không được rỗng");
        }
        this.moTa = moTa;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public ComBoDichVu(String maComBo, String tenComBo, boolean trangThai, String moTa, double giaTien) {
        setMaComBo(maComBo);
        setTenComBo(tenComBo);
        setTrangThai(trangThai);
        setMoTa(moTa);
        setGiaTien(giaTien);
    }

    public ComBoDichVu() {
        super();
    }


    @Override
    public String toString() {
        return "ComBoDichVu [maComBo=" + maComBo + ", tenComBo=" + tenComBo + ", trangThai=" + trangThai + ", moTa="
                + moTa + ", giaTien=" + giaTien + "]";
    }
}
