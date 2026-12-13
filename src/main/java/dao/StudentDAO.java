package dao;

import model.Student;

import java.util.List;

public interface StudentDAO {
    void add(Student e);
    List<Student> getAll();
    Student findById(int id);
    boolean update(Student e);
    boolean delete(int id);
}
