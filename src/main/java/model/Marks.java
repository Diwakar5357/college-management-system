package model;

public class Marks {
    private int id;
    private int studentId;
    private String subject;
    private int score;

    public Marks(int id, int studentId, String subject, int score) {
        this.id = id;
        this.studentId = studentId;
        this.subject = subject;
        this.score = score;
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public String getSubject() { return subject; }
    public int getScore() { return score; }

    @Override
    public String toString() {
        return String.format("%-5d %-25s %d", id, subject, score);
    }
}
