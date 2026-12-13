package dao;

import exception.DAOException;
import model.Marks;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class MarksDAOImpl implements MarksDAO {

    @Override
    public void add(Marks m) {
        String sql = "INSERT INTO Marks (student_id, subject, score) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, m.getStudentId());
            ps.setString(2, m.getSubject());
            ps.setInt(3, m.getScore());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException ex) {
            throw new DAOException("Marks not added: student does not exist or subject already recorded.", ex);
        } catch (SQLException ex) {
            throw new DAOException("Failed to add marks: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Marks> findByStudentId(int studentId) {
        List<Marks> list = new ArrayList<>();
        String sql = "SELECT id, student_id, subject, score FROM Marks WHERE student_id = ? ORDER BY subject";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Marks(rs.getInt("id"), rs.getInt("student_id"),
                            rs.getString("subject"), rs.getInt("score")));
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Failed to fetch marks: " + ex.getMessage(), ex);
        }
        return list;
    }

    @Override
    public Marks findById(int id) {
        String sql = "SELECT id, student_id, subject, score FROM Marks WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Marks(rs.getInt("id"), rs.getInt("student_id"),
                            rs.getString("subject"), rs.getInt("score"));
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Failed to find marks: " + ex.getMessage(), ex);
        }
        return null;
    }

    @Override
    public boolean updateScore(int id, int score) {
        String sql = "UPDATE Marks SET score = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, score);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DAOException("Failed to update marks: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Marks WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DAOException("Failed to delete marks: " + ex.getMessage(), ex);
        }
    }
}
