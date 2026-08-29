package domain;

import java.util.Date;

public class Patient extends Person {

    // Atributos
    private String role;
    private String diagnostic;
    private Integer medicalRecordNumber;

    // Constructores
    public Patient() {
        super();
    }

    // Constructor completo (combina los atributos de Person + Patient)
    public Patient(int id, String docType, String name, String lastName, String phone, String email, String address, String password, String user, Date birthDate, String role, String diagnostic, Integer medicalRecordNumber) {
        super(id, docType, name, lastName, phone, email, address, password, user, birthDate);
        this.role = role;
        this.diagnostic = diagnostic;
        this.medicalRecordNumber = medicalRecordNumber;
    }

    // Getters y Setters
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public Integer getMedicalRecordNumber() {
        return medicalRecordNumber;
    }

    public void setMedicalRecordNumber(Integer medicalRecordNumber) {
        this.medicalRecordNumber = medicalRecordNumber;
    }

    // Métodos sobrescritos (CRUD)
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