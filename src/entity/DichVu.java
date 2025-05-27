package entity;
public class DichVu {

	private String maDichVu;
	private String tenDichVu;
	private double giaDichVu;
	private String moTa;
	private boolean trangThai;

    // Getter và Setter cho maDichVu
    public String getMaDichVu() {
        return maDichVu;
    }

    public void setMaDichVu(String maDichVu) {
        if (maDichVu == null || !maDichVu.matches("^DV\\d{3}$")) {
            throw new IllegalArgumentException("Mã dịch vụ không hợp lệ. Định dạng đúng: DV + 3 chữ số");
        }
        this.maDichVu = maDichVu;
    }

    // Getter và Setter cho tenDichVu
    public String getTenDichVu() {
        return tenDichVu;
    }

    public void setTenDichVu(String tenDichVu) {
        if (tenDichVu == null || tenDichVu.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên dịch vụ không được rỗng");
        }
        this.tenDichVu = tenDichVu;
    }

    // Getter và Setter cho moTa
    public String getMota() {
        return moTa;
    }

    public void setMota(String mota) {
        if (mota == null || mota.trim().isEmpty()) {
            throw new IllegalArgumentException("Mô tả không được rỗng");
        }
        this.moTa = mota;
    }

    // Getter và Setter cho giaDichVu
    public double getGiaDichVu() {
        return giaDichVu;
    }

    public void setGiaDichVu(double giaDichVu) {
        if (giaDichVu < 0) {
            throw new IllegalArgumentException("Giá dịch vụ phải >= 0");
        }
        this.giaDichVu = giaDichVu;
    }


    // Getter và Setter cho trangThai
    public boolean getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;  // Sử dụng kiểu boolean
    }

	public DichVu(String maDichVu, String tenDichVu, double giaDichVu, String moTa, boolean trangThai) {
		super();
		setMaDichVu(maDichVu);
		setTenDichVu(tenDichVu);
		setMota(moTa);
		setGiaDichVu(giaDichVu);
		setTrangThai(trangThai);
	}

	public DichVu() {
		super();
	}

	@Override
	public String toString() {
		return "DichVu [maDichVu=" + maDichVu + ", tenDichVu=" + tenDichVu + ", giaDichVu=" + giaDichVu + ", moTa="
				+ moTa + ", comBoDichVu=" +  ", trangThai=" + trangThai + "]";
	}
    
    
    
    
}