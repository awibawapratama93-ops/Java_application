package model;

public class Course {
    private int courseID;
    private String code;
    private String courseName;
    private int sks;
    private String semester;

    // Constructor dari database
    public Course(int courseID, String code, String courseName, int sks, String semester) {
        this.courseID = courseID;
        this.code = code;
        this.courseName = courseName;
        this.sks = sks;
        this.semester = semester;
    }

    // Constructor lama (dipakai InputNilai)
    public Course(String code, String courseName, int sks) {
        this(0, code, courseName, sks, "");
    }

    @Override
    public String toString() {
        return this.courseName;
    }

    public int getCourseID() { return courseID; }
    public void setCourseID(int courseID) { this.courseID = courseID; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public int getSKS() { return sks; }
    public void setSKS(int sks) { this.sks = sks; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
}