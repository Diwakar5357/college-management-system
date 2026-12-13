package dao;

import model.Faculty;

import java.util.List;

public interface FacultyDAO {
    void add(Faculty e);
    List<Faculty> getAll();
    Faculty findById(int id);
    boolean update(Faculty e);
    boolean delete(int id);
}
