package service;

import dao.FacultyDAO;
import dao.FacultyDAOImpl;
import model.Faculty;

import java.util.List;

public class FacultyService {

    private final FacultyDAO dao = new FacultyDAOImpl();

    public void addFaculty(int id, String name, String department) {
        validate(id, name);
        dao.add(new Faculty(id, name.trim(), clean(department)));
    }

    public List<Faculty> getAll() {
        return dao.getAll();
    }

    public Faculty find(int id) {
        return dao.findById(id);
    }

    public void updateFaculty(int id, String name, String department) {
        validate(id, name);
        if (!dao.update(new Faculty(id, name.trim(), clean(department)))) {
            throw new IllegalArgumentException("Faculty with id " + id + " not found.");
        }
    }

    public void deleteFaculty(int id) {
        if (!dao.delete(id)) {
            throw new IllegalArgumentException("Faculty with id " + id + " not found.");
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
