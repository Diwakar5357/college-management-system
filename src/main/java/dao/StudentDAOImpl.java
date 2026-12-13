package dao;

import exception.DAOException;
import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void add(Student e) {
        String sql = "INSERT INTO Student (id, name, department) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getDepartment());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException ex) {
            throw new DAOException("Student with id " + e.getId() + " already exists.", ex);
        } catch (SQLException ex) {
            throw new DAOException("Failed to add Student: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, name, department FROM Student ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("department")));
            }
        } catch (SQLException ex) {
            throw new DAOException("Failed to fetch Student records: " + ex.getMessage(), ex);
        }
        return list;
    }

    @Override
    public Student findById(int id) {
        String sql = "SELECT id, name, department FROM Student WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("department"));
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Failed to find Student: " + ex.getMessage(), ex);
        }
        return null;
    }

    @Override
    public boolean update(Student e) {
        String sql = "UPDATE Student SET name = ?, department = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setInt(3, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DAOException("Failed to update Student: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Student WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DAOException("Failed to delete Student: " + ex.getMessage(), ex);
        }
    }
}
