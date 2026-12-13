package dao;

import exception.DAOException;
import model.Faculty;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class FacultyDAOImpl implements FacultyDAO {

    @Override
    public void add(Faculty e) {
        String sql = "INSERT INTO Faculty (id, name, department) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getDepartment());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException ex) {
            throw new DAOException("Faculty with id " + e.getId() + " already exists.", ex);
        } catch (SQLException ex) {
            throw new DAOException("Failed to add Faculty: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Faculty> getAll() {
        List<Faculty> list = new ArrayList<>();
        String sql = "SELECT id, name, department FROM Faculty ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Faculty(rs.getInt("id"), rs.getString("name"), rs.getString("department")));
            }
        } catch (SQLException ex) {
            throw new DAOException("Failed to fetch Faculty records: " + ex.getMessage(), ex);
        }
        return list;
    }

    @Override
    public Faculty findById(int id) {
        String sql = "SELECT id, name, department FROM Faculty WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Faculty(rs.getInt("id"), rs.getString("name"), rs.getString("department"));
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Failed to find Faculty: " + ex.getMessage(), ex);
        }
        return null;
    }

    @Override
    public boolean update(Faculty e) {
        String sql = "UPDATE Faculty SET name = ?, department = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setInt(3, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DAOException("Failed to update Faculty: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Faculty WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DAOException("Failed to delete Faculty: " + ex.getMessage(), ex);
        }
    }
}
