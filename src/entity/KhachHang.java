package entity;
public class KhachHang {

	private String maKhachHang;
	private String tenKhachHang;
	private String diaChi;
	private String soDienThoai;
	private String soCMND_Visa;
	
	 public String getMaKhachHang() {
	        return maKhachHang;
	    }

	    public void setMaKhachHang(String maKhachHang) {
	        if (maKhachHang == null || !maKhachHang.matches("^KH\\d{6}$")) {
	            throw new IllegalArgumentException("Mã khách hàng không hợp lệ");
	        }
	        this.maKhachHang = maKhachHang;
	    }

	    public String getTenKhachHang() {
	        return tenKhachHang;
	    }

	    public void setTenKhachHang(String tenKhachHang) {
	        if (tenKhachHang == null || tenKhachHang.trim().isEmpty()) {
	            throw new IllegalArgumentException("Tên khách hàng không hợp lệ");
	        }
	        this.tenKhachHang = tenKhachHang;
	    }

	    public String getDiaChi() {
	        return diaChi;
	    }

	    public void setDiaChi(String diaChi) {
	        this.diaChi = diaChi; 
	    }

	    public String getSoDienThoai() {
	        return soDienThoai;
	    }

	    public void setSoDienThoai(String soDienThoai) {
	        if (soDienThoai == null || !soDienThoai.matches("^(03|05|07|08|09)\\d{8}$")) {
	            throw new IllegalArgumentException("Số điện thoại không hợp lệ");
	        }
	        this.soDienThoai = soDienThoai;
	    }

	    public String getSoCMND_Visa() {
	        return soCMND_Visa;
	    }

	    public void setSoCMND_Visa(String soCMND_Visa) {
	        if (soCMND_Visa == null || !soCMND_Visa.matches("^\\d{9,12}$")) {
	            throw new IllegalArgumentException("Số căn cước công dân không hợp lệ");
	        }
	        this.soCMND_Visa = soCMND_Visa;
	    }

		public KhachHang(String maKhachHang, String tenKhachHang, String diaChi, String soDienThoai,
				String soCMND_Visa) {
			super();
			this.maKhachHang = maKhachHang;
			this.tenKhachHang = tenKhachHang;
			this.diaChi = diaChi;
			this.soDienThoai = soDienThoai;
			this.soCMND_Visa = soCMND_Visa;
		}

		public KhachHang() {
			super();
		}

		@Override
		public String toString() {
			return "KhachHang [maKhachHang=" + maKhachHang + ", tenKhachHang=" + tenKhachHang + ", diaChi=" + diaChi
					+ ", soDienThoai=" + soDienThoai + ", soCMND_Visa=" + soCMND_Visa + "]";
		}
	    
	    
}