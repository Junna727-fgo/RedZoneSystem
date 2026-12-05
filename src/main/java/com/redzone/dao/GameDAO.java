package com.redzone.dao;

import com.redzone.model.Game;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GameDAO {

    public List<Game> getAllGames() {
        List<Game> list = new ArrayList<>();
        String sql = "SELECT MaGame, TenGame, NhaPhatHanh, TheLoai, Tag, HinhAnh FROM KHO_GAME ORDER BY MaGame DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Game(
                        rs.getInt("MaGame"),
                        rs.getString("TenGame"),
                        rs.getString("NhaPhatHanh"),
                        rs.getString("TheLoai"),
                        rs.getString("Tag"),
                        rs.getString("HinhAnh")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addGame(Game g) {
        String sql = "INSERT INTO KHO_GAME (TenGame, NhaPhatHanh, TheLoai, Tag, HinhAnh) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setNString(1, g.getTenGame());
            ps.setNString(2, g.getNhaPhatHanh());
            ps.setString(3, g.getTheLoai());
            ps.setString(4, g.getTag());
            ps.setNString(5, g.getHinhAnh());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateGame(Game g) {
        String sql = "UPDATE KHO_GAME SET TenGame = ?, NhaPhatHanh = ?, TheLoai = ?, Tag = ?, HinhAnh = ? WHERE MaGame = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setNString(1, g.getTenGame());
            ps.setNString(2, g.getNhaPhatHanh());
            ps.setString(3, g.getTheLoai());
            ps.setString(4, g.getTag());
            ps.setNString(5, g.getHinhAnh());
            ps.setInt(6, g.getMaGame());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteGame(int maGame) {
        String sql = "DELETE FROM KHO_GAME WHERE MaGame = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGame);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}