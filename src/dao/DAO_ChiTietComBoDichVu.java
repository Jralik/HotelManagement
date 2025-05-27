package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connectDB.ConnectDB;
import entity.ChiTietComBo_DichVu;

public class DAO_ChiTietComBoDichVu {
	public static List<Object[]> getDichVuTheoCombo(String maCombo) {
	    List<Object[]> ds = new ArrayList<>();
	    String sql = "SELECT dv.maDichVu, dv.tenDichVu, dv.giaDichVu, ct.soLuong " +
	                 "FROM ComBo_DichVu ct JOIN DichVu dv ON ct.maDichVu = dv.maDichVu " +
	                 "WHERE ct.maCombo = ?";
	    try (Connection con = ConnectDB.getInstance().getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, maCombo);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            String maDV = rs.getString("maDichVu");
	            String tenDV = rs.getString("tenDichVu");
	            double donGia = rs.getDouble("giaDichVu");
	            int soLuong = rs.getInt("soLuong");
	            ds.add(new Object[]{maDV, tenDV, donGia, soLuong});
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return ds;
	}
	
	public static boolean xoaChiTietTheoMaCombo(String maCombo) {
	    String sql = "DELETE FROM ComBo_DichVu WHERE maCombo = ?";
	    try (Connection con = ConnectDB.getInstance().getConnection();
	         PreparedStatement stmt = con.prepareStatement(sql)) {
	        stmt.setString(1, maCombo);
	        return stmt.executeUpdate() >= 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	public static boolean themChiTietCombo_DichVu(String maCombo, String maDV, int soLuong) {
	    String sql = "INSERT INTO ComBo_DichVu (maCombo, maDichVu, soLuong) VALUES (?, ?, ?)";
	    try (Connection con = ConnectDB.getInstance().getConnection();
	         PreparedStatement stmt = con.prepareStatement(sql)) {
	        stmt.setString(1, maCombo);
	        stmt.setString(2, maDV);
	        stmt.setInt(3, soLuong);
	        return stmt.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}





}
