package model;

public class KRS {
    private int krsID;
    private String code;
    private String nim;
    private String nidn;
    private String semester;
    private final double score;
    private final String grade;
    private final Course course;

    // Constructor dari database
    public KRS(int krsID, String code, String nim, String nidn, String semester, double score) {
        this.krsID = krsID;
        this.code = code;
        this.nim = nim;
        this.nidn = nidn;
        this.semester = semester;
        this.score = score;
        this.grade = setGrade();
        this.course = null;
    }

    // Constructor dari InputNilai
    public KRS(Course course, double score) {
        this.course = course;
        this.score = score;
        this.grade = setGrade();
        this.code = course != null ? course.getCode() : "";
    }

    private String setGrade() {
        if (score >= 85) return "A";
        else if (score >= 75) return "B";
        else if (score >= 60) return "C";
        else return "D";
    }

    public int getKrsID() { return krsID; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getNidn() { return nidn; }
    public void setNidn(String nidn) { this.nidn = nidn; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public double getScore() { return score; }
    public String getGrade() { return grade; }
    public Course getCourse() { return course; }
}