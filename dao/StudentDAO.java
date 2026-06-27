package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Student;
import util.DBConnection;

public class StudentDAO {
    private Connection connection;

    public StudentDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // create student
    public int insertStudent(Student student) {
    try {
        String sql = "INSERT INTO students (NIK, NIM, name, studiProgram, CreatedAt) VALUES (?,?,?,?,NOW())";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, student.getNik());
        stmt.setString(2, student.getNim());
        stmt.setString(3, student.getName());
        stmt.setString(4, student.getStudiProgram());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error insert: " + e.getMessage());
        return 0;
    }
}

    // read all students
    public List<Student> getStudents() {
        List<Student> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM students";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("studentsID"),
                    rs.getString("NIK"),
                    rs.getString("NIM"),
                    rs.getString("name"),
                    rs.getString("studiProgram")
                );
                list.add(s);
            }
        } catch (SQLException e) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }
    
    // update student
    public int updateStudent(Student student) {
    try {
        String sql = "UPDATE students SET NIK=?, NIM=?, name=?, studiProgram=?, UpdatedAt=NOW() WHERE studentsID=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, student.getNik());
        stmt.setString(2, student.getNim());
        stmt.setString(3, student.getName());
        stmt.setString(4, student.getStudiProgram());
        stmt.setInt(5, student.getStudentID());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error update: " + e.getMessage());
        return 0;
    }
}
    
    // delete student
    public int deleteStudent(int studentID) {
        try {
        String sql = "DELETE FROM students WHERE studentsID=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, studentID);
        stmt.executeUpdate();
        return 1;
        }   catch (SQLException e) {
                System.out.println("Error delete: " + e.getMessage());
        return 0;
        }
    }
}