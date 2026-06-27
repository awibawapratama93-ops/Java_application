package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.KRS;
import util.DBConnection;

public class KrsDAO {
    private Connection connection;

    public KrsDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(KrsDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Create
    public int insertKRS(KRS krs) {
    try {
        String sql = "INSERT INTO krs (code, nim, nidn, semester, score, grade, createdAt) VALUES (?,?,?,?,?,?,NOW())";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, krs.getCode());
        stmt.setString(2, krs.getNim());
        stmt.setString(3, krs.getNidn());
        stmt.setString(4, krs.getSemester());
        stmt.setDouble(5, krs.getScore());
        stmt.setString(6, krs.getGrade());
        stmt.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error insert KRS: " + e.getMessage());
        return 0;
    }
}

    // Read
    public List<KRS> getKRSList() {
        List<KRS> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM krs";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                KRS k = new KRS(
                    rs.getInt("krsID"),
                    rs.getString("code"),
                    rs.getString("nim"),
                    rs.getString("nidn"),
                    rs.getString("semester"),
                    rs.getDouble("score")
                );
                list.add(k);
            }
        } catch (SQLException e) {
            Logger.getLogger(KrsDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    // Delete
    public int deleteKRS(int krsID) {
        try {
            String sql = "DELETE FROM krs WHERE krsID=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, krsID);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error delete KRS: " + e.getMessage());
            return 0;
        }
    }
}