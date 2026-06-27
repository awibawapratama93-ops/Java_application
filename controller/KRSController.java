package controller;

import dao.KrsDAO;
import java.util.List;
import model.KRS;

public class KRSController {
    private final KrsDAO krsDao = new KrsDAO();

    public int addKRS(KRS krs) {
        
        if (krs.getNim().isEmpty() || krs.getCode().isEmpty()) {
            return -1; 
        }
        
        if (krs.getScore() < 0 || krs.getScore() > 100) {
            return -2; 
        }
       
        String grade = krs.getGrade();
        if (grade == null || grade.isEmpty()) {
            return -3; 
        }
        return krsDao.insertKRS(krs);
    }

    public List<KRS> getKRSList() {
        return krsDao.getKRSList();
    }

    public int deleteKRS(int krsID) {
        
        if (krsID <= 0) {
            return -1; 
        }
        return krsDao.deleteKRS(krsID);
    }
}