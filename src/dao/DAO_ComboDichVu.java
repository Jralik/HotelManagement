package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import entity.ComBoDichVu;
import connectDB.*;

public class DAO_ComboDichVu {


    public List<ComBoDichVu> getAllCombo() {
        List<ComBoDichVu> ds = new ArrayList<>();
        String sql = "SELECT * FROM ComBoDichVu";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ComBoDichVu cb = new ComBoDichVu(
                        rs.getString("maCombo"),
                        rs.getString("tenCombo"),
                        rs.getBoolean("trangThai"),
                        rs.getString("moTa"),
                        rs.getDouble("giaTien")  
                );
                ds.add(cb);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ds;
    }

    public ComBoDichVu timComboTheoMa(String maCombo) {
        String sql = "SELECT * FROM ComBoDichVu WHERE maCombo = ?";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maCombo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ComBoDichVu(
                        rs.getString("maCombo"),
                        rs.getString("tenCombo"),
                        rs.getBoolean("trangThai"),
                        rs.getString("moTa"),
                        rs.getDouble("giaTien")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean themCombo(ComBoDichVu combo) {
        String sql = "INSERT INTO ComBoDichVu(maCombo, tenCombo, trangThai, moTa, giaTien) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, combo.getMaComBo());
            ps.setString(2, combo.getTenComBo());
            ps.setBoolean(3, combo.getTrangThai());
            ps.setString(4, combo.getMoTa());
            ps.setDouble(5, combo.getGiaTien());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public String generateMaCombo() {
        String sql = "SELECT MAX(SUBSTRING(MaCombo, 3, 6)) AS MaxSo FROM ComboDichVu";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int nextSo = 1;
            if (rs.next()) {
                String maxSoStr = rs.getString("MaxSo");
                if (maxSoStr != null) {
                    nextSo = Integer.parseInt(maxSoStr) + 1;
                }
            }

            return String.format("CB%06d", nextSo);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static boolean capNhatCombo(ComBoDichVu cb) {
        String sql = "UPDATE ComboDichVu SET moTa = ?, giaTien = ?, trangThai = ?, tenCombo = ? WHERE maCombo = ?";
        try (Connection con = ConnectDB.getInstance().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, cb.getMoTa());
            stmt.setDouble(2, cb.getGiaTien());
            stmt.setBoolean(3, cb.getTrangThai());
            stmt.setString(4, cb.getTenComBo());
            stmt.setString(5, cb.getMaComBo());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


}


