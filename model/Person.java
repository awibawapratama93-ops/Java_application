package model;

public class Person {
    protected String nik;
    protected String name;

    public Person(String nik, String name) {
        this.nik = nik;
        this.name = name;
    }

    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}