package model;

public class Lecturer extends Person {
    private int lecturerID;
    private String nidn;
    private String bidangKeahlian;

    
    public Lecturer(int lecturerID, String nik, String nidn, String name) {
        super(nik, name);
        this.lecturerID = lecturerID;
        this.nidn = nidn;
    }

    
    public Lecturer(String nik, String nidn, String name) {
        this(0, nik, nidn, name);
    }

    
    public Lecturer(String nik, String name, String nidn, String bidangKeahlian) {
        super(nik, name);
        this.nidn = nidn;
        this.bidangKeahlian = bidangKeahlian;
    }

    @Override
    public String toString() {
        return this.name; 
    }

    
    public int getLecturerID() { return lecturerID; }
    public void setLecturerID(int lecturerID) { this.lecturerID = lecturerID; }

    public String getNidn() { return nidn; }
    public void setNidn(String nidn) { this.nidn = nidn; }

    public String getBidangKeahlian() { return bidangKeahlian; }
    public void setBidangKeahlian(String bidangKeahlian) { this.bidangKeahlian = bidangKeahlian; }

}