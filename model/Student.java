package model;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private int studentID;
    private String nim;
    private String studiProgram;
    private final List<KRS> krsList = new ArrayList<>();

    
    public Student(int studentID, String nik, String nim, String name, String studiProgram) {
        super(nik, name);
        this.studentID = studentID;
        this.nim = nim;
        this.studiProgram = studiProgram;
    }

    
    public Student(String nik, String name, String nim, String studiProgram) {
        this(0, nik, nim, name, studiProgram);
    }

    public void addKRS(KRS krs) {
        krsList.add(krs);
    }

    public List<KRS> getKrsList() {
        return krsList;
    }

    @Override
    public String toString() {
        return this.name;
    }

    
    public int getStudentID() { return studentID; }
    public void setStudentID(int studentID) { this.studentID = studentID; }
    public String getCardID() { return nik; }
    public void setCardID(String nik) { this.nik = nik; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getStudiProgram() { return studiProgram; }
    public void setStudiProgram(String studiProgram) { this.studiProgram = studiProgram; }
    public String getStudyProgram() { return studiProgram; }
}