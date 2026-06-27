package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Lecturer;
import util.DBConnection;

public class LecturerDAO {
    private Connection connection;

    public LecturerDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Create
    public int insertLecturer(Lecturer lecturer) {
    try {
        String sql = "INSERT INTO lectures (name, cardID, nidn, expertise, createdAt) VALUES (?,?,?,?,NOW())";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, lecturer.getName());
        stmt.setString(2, lecturer.getNik());
        stmt.setString(3, lecturer.getNidn());
        stmt.setString(4, lecturer.getBidangKeahlian());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error insert: " + e.getMessage());
        return 0;
    }
}

    // Read
    public List<Lecturer> getLecturers() {
        List<Lecturer> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM lectures";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Lecturer l = new Lecturer(
                    rs.getInt("lectureID"),
                    rs.getString("cardID"),
                    rs.getString("nidn"),
                    rs.getString("name")
                );
                l.setBidangKeahlian(rs.getString("expertise"));
                list.add(l);
            }
        } catch (SQLException e) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    // Update
    public int updateLecturer(Lecturer lecturer) {
    try {
        String sql = "UPDATE lectures SET name=?, cardID=?, nidn=?, expertise=?, updatedAt=NOW() WHERE lectureID=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, lecturer.getName());
        stmt.setString(2, lecturer.getNik());
        stmt.setString(3, lecturer.getNidn());
        stmt.setString(4, lecturer.getBidangKeahlian());
        stmt.setInt(5, lecturer.getLecturerID());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error update: " + e.getMessage());
        return 0;
    }
}
  

    // Delete
    public int deleteLecturer(int lectureID) {
        try {
            String sql = "DELETE FROM lectures WHERE lectureID=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, lectureID);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error delete: " + e.getMessage());
            return 0;
        }
    }
}