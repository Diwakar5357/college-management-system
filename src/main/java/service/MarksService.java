package service;

import dao.MarksDAO;
import dao.MarksDAOImpl;
import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Marks;

import java.util.List;

public class MarksService {

    private final MarksDAO marksDAO = new MarksDAOImpl();
    private final StudentDAO studentDAO = new StudentDAOImpl();

    public void addMarks(int studentId, String subject, int score) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }
        validateScore(score);
        if (studentDAO.findById(studentId) == null) {
            throw new IllegalArgumentException("Student with id " + studentId + " not found.");
        }
        marksDAO.add(new Marks(0, studentId, subject.trim(), score));
    }

    public List<Marks> getMarks(int studentId) {
        return marksDAO.findByStudentId(studentId);
    }

    public void updateScore(int marksId, int score) {
        validateScore(score);
        if (!marksDAO.updateScore(marksId, score)) {
            throw new IllegalArgumentException("Marks record " + marksId + " not found.");
        }
    }

    public void deleteMarks(int marksId) {
        if (!marksDAO.delete(marksId)) {
            throw new IllegalArgumentException("Marks record " + marksId + " not found.");
        }
    }

    public double calculateAverage(int studentId) {
        List<Marks> list = marksDAO.findByStudentId(studentId);
        if (list.isEmpty()) return 0;
        int total = 0;
        for (Marks m : list) total += m.getScore();
        return (double) total / list.size();
    }

    public String grade(double average) {
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }

    private void validateScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
    }
}
