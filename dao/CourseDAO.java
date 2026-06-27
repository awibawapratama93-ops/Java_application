package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Course;
import util.DBConnection;

public class CourseDAO {
    private Connection connection;

    public CourseDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(CourseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Create
    public int insertCourse(Course course) {
    try {
        String sql = "INSERT INTO courses (code, name, sks, semester, createdAt) VALUES (?,?,?,?,NOW())";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, course.getCode());
        stmt.setString(2, course.getCourseName());
        stmt.setInt(3, course.getSKS());
        stmt.setString(4, course.getSemester());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error insert: " + e.getMessage());
        return 0;
    }
}

    // Read
    public List<Course> getCourses() {
        List<Course> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM courses";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Course c = new Course(
                    rs.getInt("courseID"),
                    rs.getString("code"),
                    rs.getString("name"),
                    rs.getInt("sks"),
                    rs.getString("semester")
                );
                list.add(c);
            }
        } catch (SQLException e) {
            Logger.getLogger(CourseDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    // Update
    public int updateCourse(Course course) {
    try {
        String sql = "UPDATE courses SET code=?, name=?, sks=?, semester=? WHERE courseID=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, course.getCode());
        stmt.setString(2, course.getCourseName());
        stmt.setInt(3, course.getSKS());
        stmt.setString(4, course.getSemester());
        stmt.setInt(5, course.getCourseID());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error update: " + e.getMessage());
        return 0;
    }
}

    // Delete
    public int deleteCourse(int courseID) {
        try {
            String sql = "DELETE FROM courses WHERE courseID=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, courseID);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error delete: " + e.getMessage());
            return 0;
        }
    }
}