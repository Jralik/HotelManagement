package entity;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ChiTietPhieuDatPhong {

	private PhieuDatPhong phieuDatPhong;
	private Phong phong;
	private LocalDateTime ngayDen;
	private LocalDateTime ngayDi;
	private double tienDatCoc;
	private String moTa;

	public ChiTietPhieuDatPhong(PhieuDatPhong phieuDatPhong, Phong phong, LocalDateTime ngayDen, LocalDateTime ngayDi,
		 double tienDatCoc, String moTa) {
		setPhieuDatPhong(phieuDatPhong);
		setPhong(phong);
		setNgayDen(ngayDen);
		setNgayDi(ngayDi);
		setTienDatCoc(tienDatCoc);
		setMoTa(moTa);
	}
	
	
	
	public ChiTietPhieuDatPhong(PhieuDatPhong phieuDatPhong, Phong phong) {
		setPhieuDatPhong(phieuDatPhong);
		setPhong(phong);
	}



	public ChiTietPhieuDatPhong() {
		super();
	}



	public PhieuDatPhong getPhieuDatPhong() {
		return phieuDatPhong;
	}

	public void setPhieuDatPhong(PhieuDatPhong phieuDatPhong) {
	    if (phieuDatPhong == null) {
	        throw new IllegalArgumentException("Phiếu đặt phòng không được rỗng");
	    }
	    this.phieuDatPhong = phieuDatPhong;
	}


	public Phong getPhong() {
		return phong;
	}

	public void setPhong(Phong phong) {
	    if (phong == null) {
	        throw new IllegalArgumentException("Phòng không được rỗng");
	    }
	    this.phong = phong;
	}

	public LocalDateTime getNgayDen() {
		return ngayDen;
	}

	public void setNgayDen(LocalDateTime ngayDen) {
	    this.ngayDen = ngayDen;
	}

	public LocalDateTime getNgayDi() {
		return ngayDi;
	}

	public void setNgayDi(LocalDateTime ngayDi) {
	    if (ngayDi == null) {
	        throw new IllegalArgumentException("Ngày đi không được rỗng");
	    }
	    if (this.ngayDen == null) {
	        throw new IllegalStateException("Ngày đến phải được thiết lập trước khi đặt ngày đi");
	    }
//	    if (!ngayDi.isAfter(this.ngayDen)) {
//	        throw new IllegalArgumentException("Ngày đi phải lớn hơn ngày đến");
//	    }
	    this.ngayDi = ngayDi;
	}


	public double getTienDatCoc() {
		return tienDatCoc;
	}

	public void setTienDatCoc(double tienDatCoc) {
	    if (this.phong == null) {
	        throw new IllegalStateException("Phòng phải được thiết lập trước khi đặt cọc");
	    }

	    //double tienPhong = this.phong.getLoaiPhong().getGiaPhong(); // giả sử có phương thức getGiaTien()

	    //if (tienDatCoc < (tienPhong * 0.5)) {
	        //throw new IllegalArgumentException("Số tiền cọc tối thiểu là 50% tiền phòng");
	    //}

	    this.tienDatCoc = tienDatCoc;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public long tinhDemO() {
		long soNgayThue =  ChronoUnit.DAYS.between(
        		this.getNgayDen().toLocalDate(), 
        		this.getNgayDi().toLocalDate()
        	);
        if(this.getNgayDen().getHour()<4) {
        	soNgayThue++;
        }return soNgayThue;
	}
	
	@Override
	public String toString() {
		return "ChiTietPhieuDatPhong [phieuDatPhong=" + phieuDatPhong + ", phong=" + phong + ", ngayDen=" + ngayDen
				+ ", ngayDi=" + ngayDi + ", tienDatCoc=" + tienDatCoc + ", moTa=" + moTa + "]";
	}

}