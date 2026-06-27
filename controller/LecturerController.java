package controller;

import dao.LecturerDAO;
import java.util.List;
import model.Lecturer;

public class LecturerController {
    private final LecturerDAO lecturerDao = new LecturerDAO();

    public int addLecturer(Lecturer lecturer) {
        
        if (lecturer.getName().isEmpty() || lecturer.getNik().isEmpty() || lecturer.getNidn().isEmpty()) {
            return -1;
        }
        
        List<Lecturer> existing = lecturerDao.getLecturers();
        for (Lecturer l : existing) {
            if (l.getNidn().equalsIgnoreCase(lecturer.getNidn())) {
                return -2; 
            }
        }
        return lecturerDao.insertLecturer(lecturer);
    }

    public List<Lecturer> getLecturers() {
        return lecturerDao.getLecturers();
    }

    public int updateLecturer(Lecturer lecturer) {
        
        if (lecturer.getName().isEmpty() || lecturer.getNik().isEmpty() || lecturer.getNidn().isEmpty()) {
            return -1;
        }
        return lecturerDao.updateLecturer(lecturer);
    }

    public int deleteLecturer(int lectureID) {
        
        if (lectureID <= 0) {
            return -1; 
        }
        return lecturerDao.deleteLecturer(lectureID);
    }
}