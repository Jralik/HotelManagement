package entity;
public class DichVu {

	private String maDichVu;
	private String tenDichVu;
	private double giaDichVu;
	private String moTa;
	private ComBoDichVu comBoDichVu;
	private String trangThai;

	public void setMaDichVu(String maDichVu) {
        if (maDichVu == null || !maDichVu.matches("^DV\\d{3}$")) {
            throw new IllegalArgumentException("Mã dịch vụ không hợp lệ. Định dạng đúng: DV + 3 chữ số");
        }
        this.maDichVu = maDichVu;
    }

    public String getMaDichVu() {
        return maDichVu;
    }

    public String getTenDichVu() {
        return tenDichVu;
    }

    public void setTenDichVu(String tenDichVu) {
        if (tenDichVu == null || tenDichVu.trim().isEmpty()) {
            throw new IllegalArgumentException("Dịch vụ không được rỗng");
        }
        this.tenDichVu = tenDichVu;
    }

    public String getMota() {
        return moTa;
    }

    public void setMota(String mota) {
        if (mota == null || mota.trim().isEmpty()) {
            throw new IllegalArgumentException("Mô tả không được rỗng");
        }
        this.moTa = mota;
    }

    public double getGiaDichVu() {
        return giaDichVu;
    }

    public void setGiaDichVu(double giaDichVu) {
        if (giaDichVu < 0) {
            throw new IllegalArgumentException("Giá Dịch vụ >=0");
        }
        this.giaDichVu = giaDichVu;
    }

    public ComBoDichVu getComBoDichVu() {
        return comBoDichVu;
    }

    public void setComBoDichVu(ComBoDichVu comBoDichVu) {
        if (comBoDichVu == null) {
            throw new IllegalArgumentException("Combo dịch vụ không hợp lệ");
        }
        this.comBoDichVu = comBoDichVu;
    }

	public DichVu(String maDichVu, String tenDichVu, double giaDichVu, String moTa, ComBoDichVu comBoDichVu,
			String trangThai) {
		super();
		this.maDichVu = maDichVu;
		this.tenDichVu = tenDichVu;
		this.giaDichVu = giaDichVu;
		this.moTa = moTa;
		this.comBoDichVu = comBoDichVu;
		this.trangThai = trangThai;
	}

	public DichVu() {
		super();
	}

	@Override
	public String toString() {
		return "DichVu [maDichVu=" + maDichVu + ", tenDichVu=" + tenDichVu + ", giaDichVu=" + giaDichVu + ", moTa="
				+ moTa + ", comBoDichVu=" + comBoDichVu + ", trangThai=" + trangThai + "]";
	}
    
    
    
    
}