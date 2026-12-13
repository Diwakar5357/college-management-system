package org.example;

import exception.DAOException;
import model.Faculty;
import model.Marks;
import model.Student;
import service.FacultyService;
import service.MarksService;
import service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final FacultyService facultyService = new FacultyService();
    private static final MarksService marksService = new MarksService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== College Management System =====");
            System.out.println("1. Student Management");
            System.out.println("2. Faculty Management");
            System.out.println("3. Marks Management");
            System.out.println("0. Exit");
            int choice = readInt("Choose: ");
            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> facultyMenu();
                case 3 -> marksMenu();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- Student ----------------
    private static void studentMenu() {
        while (true) {
            System.out.println("\n--- Students ---");
            System.out.println("1. Add  2. View all  3. Find by ID  4. Update  5. Delete  0. Back");
            int c = readInt("Choose: ");
            if (c == 0) return;
            try {
                switch (c) {
                    case 1 -> {
                        int id = readInt("ID: ");
                        String name = readLine("Name: ");
                        String dept = readLine("Department: ");
                        studentService.addStudent(id, name, dept);
                        System.out.println("Student added.");
                    }
                    case 2 -> {
                        List<Student> list = studentService.getAll();
                        if (list.isEmpty()) System.out.println("No students found.");
                        list.forEach(System.out::println);
                    }
                    case 3 -> {
                        Student s = studentService.find(readInt("ID: "));
                        System.out.println(s == null ? "Not found." : s);
                    }
                    case 4 -> {
                        int id = readInt("ID to update: ");
                        String name = readLine("New name: ");
                        String dept = readLine("New department: ");
                        studentService.updateStudent(id, name, dept);
                        System.out.println("Student updated.");
                    }

                case 5 -> {
                        studentService.deleteStudent(readInt("ID to delete: "));
                        System.out.println("Student deleted (their marks were removed too).");
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (DAOException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ---------------- Faculty ----------------
    private static void facultyMenu() {
        while (true) {
            System.out.println("\n--- Faculty ---");
            System.out.println("1. Add  2. View all  3. Find by ID  4. Update  5. Delete  0. Back");
            int c = readInt("Choose: ");
            if (c == 0) return;
            try {
                switch (c) {
                    case 1 -> {
                        int id = readInt("ID: ");
                        String name = readLine("Name: ");
                        String dept = readLine("Department: ");
                        facultyService.addFaculty(id, name, dept);
                        System.out.println("Faculty added.");
                    }
                    case 2 -> {
                        List<Faculty> list = facultyService.getAll();
                        if (list.isEmpty()) System.out.println("No faculty found.");
                        list.forEach(System.out::println);
                    }
                    case 3 -> {
                        Faculty f = facultyService.find(readInt("ID: "));
                        System.out.println(f == null ? "Not found." : f);
                    }
                    case 4 -> {
                        int id = readInt("ID to update: ");
                        String name = readLine("New name: ");
                        String dept = readLine("New department: ");
                        facultyService.updateFaculty(id, name, dept);
                        System.out.println("Faculty updated.");
                    }
                    case 5 -> {
                        facultyService.deleteFaculty(readInt("ID to delete: "));
                        System.out.println("Faculty deleted.");
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (DAOException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ---------------- Marks ----------------
    private static void marksMenu() {
        while (true) {
            System.out.println("\n--- Marks ---");
            System.out.println("1. Add  2. View student's marks  3. Update score  4. Delete  5. Report card  0. Back");
            int c = readInt("Choose: ");
            if (c == 0) return;
            try {
                switch (c) {
                    case 1 -> {
                        int sid = readInt("Student ID: ");
                        String subject = readLine("Subject: ");
                        int score = readInt("Score (0-100): ");
                        marksService.addMarks(sid, subject, score);
                        System.out.println("Marks added.");
                    }
                    case 2 -> printMarks(readInt("Student ID: "));
                    case 3 -> {
                        int mid = readInt("Marks record ID: ");
                        int score = readInt("New score (0-100): ");
                        marksService.updateScore(mid, score);
                        System.out.println("Score updated.");
                    }
                    case 4 -> {
                        marksService.deleteMarks(readInt("Marks record ID: "));
                        System.out.println("Marks deleted.");
                    }
                    case 5 -> {
                        int sid = readInt("Student ID: ");
                        Student s = studentService.find(sid);
                        if (s == null) {
                            System.out.println("Student not found.");
                            break;
                        }
                        System.out.println("\nReport card for " + s.getName());
                        if (printMarks(sid)) {
                            double avg = marksService.calculateAverage(sid);
                            System.out.printf("Average: %.2f | Grade: %s%n", avg, marksService.grade(avg));
                        }
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (DAOException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static boolean printMarks(int studentId) {
        List<Marks> list = marksService.getMarks(studentId);
        if (list.isEmpty()) {
            System.out.println("No marks recorded.");
            return false;
        }
        System.out.printf("%-5s %-25s %s%n", "ID", "Subject", "Score");
        list.forEach(System.out::println);
        return true;
    }

    // ---------------- Input helpers ----------------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
