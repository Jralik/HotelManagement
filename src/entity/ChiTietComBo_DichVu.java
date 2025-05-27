package entity;

public class ChiTietComBo_DichVu {
    private ComBoDichVu Combo;
    private DichVu DichVu;
    private int soLuong;
    
    
    
	public ComBoDichVu getCombo() {
		return Combo;
	}
	public void setCombo(ComBoDichVu combo) {
		Combo = combo;
	}
	public DichVu getMaDichVu() {
		return DichVu;
	}
	public void setMaDichVu(DichVu DichVu) {
		this.DichVu = DichVu;
	}
	public int getSoLuong() {
		return soLuong;
	}
	public void setSoLuong(int soLuong) {
	    if (soLuong > 0) {
	        this.soLuong = soLuong;
	    } else {
	        throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
	    }
	}
	public ChiTietComBo_DichVu() {
		super();
	}
	public ChiTietComBo_DichVu(ComBoDichVu Combo, DichVu DichVu, int soLuong) {
		super();
		setCombo(Combo);
		setMaDichVu(DichVu);
		setSoLuong(soLuong);
	}
	@Override
	public String toString() {
		return "ChiTietComBoDichVu [maCombo=" + Combo + ", maDichVu=" + DichVu + ", soLuong=" + soLuong + "]";
	}
	
	
	
    
    
}
