package domain;

import java.util.Date;

public class Professional extends Person {
    // Attributes
    private int professionalCard;
    private String medicalSpeciality;
    private String medicalAgenda;
    private String role;

    // Constructors
    public Professional() {
        super();
    }

    public Professional(int professionalCard, String medicalSpeciality, String medicalAgenda, String role) {
        this.professionalCard = professionalCard;
        this.medicalSpeciality = medicalSpeciality;
        this.medicalAgenda = medicalAgenda;
        this.role = role;
    }

    public Professional(String name, String email, int professionalCard, String medicalSpeciality, String medicalAgenda, String role) {
        super(name, email);
        this.professionalCard = professionalCard;
        this.medicalSpeciality = medicalSpeciality;
        this.medicalAgenda = medicalAgenda;
        this.role = role;
    }

    public Professional(int id, String docType, String name, String lastName, String phone, String email, String address, String password, String user, Date birthDate, int professionalCard, String medicalSpeciality, String medicalAgenda, String role) {
        super(id, docType, name, lastName, phone, email, address, password, user, birthDate);
        this.professionalCard = professionalCard;
        this.medicalSpeciality = medicalSpeciality;
        this.medicalAgenda = medicalAgenda;
        this.role = role;
    }

    // Getters and Setters
    public int getProfessionalCard() {
        return professionalCard;
    }

    public void setProfessionalCard(int professionalCard) {
        this.professionalCard = professionalCard;
    }

    public String getMedicalSpeciality() {
        return medicalSpeciality;
    }

    public void setMedicalSpeciality(String medicalSpeciality) {
        this.medicalSpeciality = medicalSpeciality;
    }

    public String getMedicalAgenda() {
        return medicalAgenda;
    }

    public void setMedicalAgenda(String medicalAgenda) {
        this.medicalAgenda = medicalAgenda;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // Methods (CRUD Stubs)
    @Override
    public void create() {
        super.create();
    }

    @Override
    public void selectById(int id) {
        super.selectById(id);
    }

    @Override
    public void selectAll() {
        super.selectAll();
    }

    @Override
    public void update() {
        super.update();
    }

    @Override
    public void delete(int id) {
        super.delete(id);
    }
}
