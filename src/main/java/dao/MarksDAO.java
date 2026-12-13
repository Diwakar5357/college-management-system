package dao;

import model.Marks;

import java.util.List;

public interface MarksDAO {
    void add(Marks m);
    List<Marks> findByStudentId(int studentId);
    Marks findById(int id);
    boolean updateScore(int id, int score);
    boolean delete(int id);
}
