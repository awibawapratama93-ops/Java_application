package controller;

import dao.StudentDAO;
import java.util.List;
import model.Student;

public class StudentController {
    private final StudentDAO studentDao = new StudentDAO();

    public int addStudent(Student student) {
        
        if (student.getName().isEmpty() || student.getNim().isEmpty() || student.getNik().isEmpty()) {
            return -1; 
        }
        
        List<Student> existing = studentDao.getStudents();
        for (Student s : existing) {
            if (s.getNim().equalsIgnoreCase(student.getNim())) {
                return -2; 
            }
        }
        return studentDao.insertStudent(student);
    }

    public List<Student> getStudents() {
        return studentDao.getStudents();
    }

    public int updateStudent(Student student) {
        
        if (student.getName().isEmpty() || student.getNim().isEmpty() || student.getNik().isEmpty()) {
            return -1; 
        }
        return studentDao.updateStudent(student);
    }

    public int deleteStudent(int studentID) {
        
        if (studentID <= 0) {
            return -1; 
        }
        return studentDao.deleteStudent(studentID);
    }
}