package entity;

public class ComBoDichVu {

	private String maComBo;
	private String tenComBo;
	private String trangThai;
	private String moTa;

	public ComBoDichVu(String maComBo, String tenComBo, String trangThai, String moTa) {
		super();
		setMaComBo(maComBo);
		setTenComBo(tenComBo);
		setTrangThai(trangThai);
		setMoTa(moTa);
	}

	public ComBoDichVu(String maComBo) {
		setMaComBo(maComBo);
	}

	public ComBoDichVu() {
		super();
	}

	public String getMaComBo() {
		return maComBo;
	}

	public void setMaComBo(String maComBo) {
		if (maComBo == null || !maComBo.matches("^CB\\d{6}$")) {
			throw new IllegalArgumentException("Mã combo phải có định dạng 'CB' + 6 chữ số, ví dụ: CB000123");
		}
		this.maComBo = maComBo;
	}

	public String getTenComBo() {
		return tenComBo;
	}

	public void setTenComBo(String tenComBo) {
		if (tenComBo == null || tenComBo.trim().isEmpty()) {
			throw new IllegalArgumentException("Tên combo không được để trống");
		}
		this.tenComBo = tenComBo;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	@Override
	public String toString() {
		return "ComBoDichVu [maComBo=" + maComBo + ", tenComBo=" + tenComBo + ", trangThai=" + trangThai + ", moTa="
				+ moTa + "]";
	}

}