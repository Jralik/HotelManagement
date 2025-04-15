package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.ChiTietDichVu;
import entity.ChiTietPhieuDatPhong;
import entity.DichVu;
import entity.HoaDon;

public class DAO_ChiTietDichVu {

    public ArrayList<ChiTietDichVu> getAllChiTietDichVu() {
        ArrayList<ChiTietDichVu> dsChiTietDichVu = new ArrayList<>();
        try {
            ConnectDB.getIntance();
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT * FROM ChiTietDichVu";
            Statement statement = con.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()) {
                //DichVu dV = new DichVu(rs.getString("dichVu"));
                int soLuong = rs.getInt("soLuong");
                //ChiTietPhieuDatPhong cTPDP = new ChiTietPhieuDatPhong(rs.getString("chiTietPhieuDatPhong"));
                Timestamp ngayHetHanTimestamp = rs.getTimestamp("ngayHetHan");
                LocalDateTime ngayHetHan = ngayHetHanTimestamp.toLocalDateTime();
                //HoaDon hD = new HoaDon(rs.getString("hoaDon"));

                //ChiTietDichVu cTDV = new ChiTietDichVu(dV, soLuong, cTPDP, ngayHetHan, hD);
                //dsChiTietDichVu.add(cTDV);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsChiTietDichVu;
    }

    public boolean addChiTietDichVu(ChiTietDichVu ctdv) {
    	try {
    		ConnectDB.getIntance();
    		Connection con = ConnectDB.getConnection();
    		String sql = "INSERT INTO ChiTietDichVu (dichVu, soLuong, chiTietPhieuDatPhong, ngayHetHan, hoaDon) VALUES (?, ?, ?, ?, ?)";
    		PreparedStatement stmt = con.prepareStatement(sql);
    		//stmt.setString(1, ctdv.getDichVu().getMaDichVu());
    		stmt.setInt(2, ctdv.getSoLuong());
    		//stmt.setString(3, ctdv.getChiTietPhieuDatPhong().getMaChiTietPhieuDatPhong());
    		stmt.setTimestamp(4, Timestamp.valueOf(ctdv.getNgayHetHan()));
    		//stmt.setString(5, ctdv.getHoaDon().getMaHoaDon());

    		int rows = stmt.executeUpdate();
    		return rows > 0;
    	} catch (SQLException e) {
    		e.printStackTrace();
    	}
    	return false;
    }


    public boolean deleteChiTietDichVu(String maDichVu, String maChiTietPhieuDatPhong) {
    	try {
    		ConnectDB.getIntance();
    		Connection con = ConnectDB.getConnection();
    		String sql = "DELETE FROM ChiTietDichVu WHERE dichVu = ? AND chiTietPhieuDatPhong = ?";
    		PreparedStatement stmt = con.prepareStatement(sql);
    		stmt.setString(1, maDichVu);
    		stmt.setString(2, maChiTietPhieuDatPhong);

    		int rows = stmt.executeUpdate();
    		return rows > 0;
    	} catch (SQLException e) {
    		e.printStackTrace();
    	}
    	return false;
    }
}
