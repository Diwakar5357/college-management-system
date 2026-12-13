package service;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import java.util.List;

public class StudentService {

    private final StudentDAO dao = new StudentDAOImpl();

    public void addStudent(int id, String name, String department) {
        validate(id, name);
        dao.add(new Student(id, name.trim(), clean(department)));
    }

    public List<Student> getAll() {
        return dao.getAll();
    }

    public Student find(int id) {
        return dao.findById(id);
    }

    public void updateStudent(int id, String name, String department) {
        validate(id, name);
        if (!dao.update(new Student(id, name.trim(), clean(department)))) {
            throw new IllegalArgumentException("Student with id " + id + " not found.");
        }
    }

    public void deleteStudent(int id) {
        if (!dao.delete(id)) {
            throw new IllegalArgumentException("Student with id " + id + " not found.");
        }
    }

    private void validate(int id, String name) {
        if (id <= 0) throw new IllegalArgumentException("ID must be a positive number.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
    }

    private String clean(String s) {
        return (s == null || s.isBlank()) ? "N/A" : s.trim();
    }
}
