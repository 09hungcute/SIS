package model;

public class Score {
    private int studentId;
    private int subjectId;
    private double score1;
    private double score2;

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public double getScore1() { return score1; }
    public void setScore1(double score1) { this.score1 = score1; }

    public double getScore2() { return score2; }
    public void setScore2(double score2) { this.score2 = score2; }

    public double getFinalScore() {
        return 0.3 * score1 + 0.7 * score2;
    }

    public String getGrade() {
        double fs = getFinalScore();
        if (fs >= 8.0) return "A";
        else if (fs >= 6.0) return "B";
        else if (fs >= 4.0) return "D";
        else return "F";
    }
}
