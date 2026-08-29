package domain;

public class medicalConsultation {
    // Attributes
    private Integer idAppointment;
    private String reasonOfAppointment;
    private Integer medicalRecordNumber;
    private String diagnostic;
    private Integer idDiagnostic;

    // Constructors
    public medicalConsultation() {
    }

    public medicalConsultation(Integer idAppointment, String reasonOfAppointment, Integer medicalRecordNumber, String diagnostic, Integer idDiagnostic) {
        this.idAppointment = idAppointment;
        this.reasonOfAppointment = reasonOfAppointment;
        this.medicalRecordNumber = medicalRecordNumber;
        this.diagnostic = diagnostic;
        this.idDiagnostic = idDiagnostic;
    }

    // Getters and Setters
    public Integer getIdAppointment() {
        return idAppointment;
    }

    public void setIdAppointment(Integer idAppointment) {
        this.idAppointment = idAppointment;
    }

    public String getReasonOfAppointment() {
        return reasonOfAppointment;
    }

    public void setReasonOfAppointment(String reasonOfAppointment) {
        this.reasonOfAppointment = reasonOfAppointment;
    }

    public Integer getMedicalRecordNumber() {
        return medicalRecordNumber;
    }

    public void setMedicalRecordNumber(Integer medicalRecordNumber) {
        this.medicalRecordNumber = medicalRecordNumber;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public Integer getIdDiagnostic() {
        return idDiagnostic;
    }

    public void setIdDiagnostic(Integer idDiagnostic) {
        this.idDiagnostic = idDiagnostic;
    }

    // Methods (CRUD Stubs)
    public void create() {
    }

    public void selectById(int id) {
    }

    public void selectAll() {
    }

    public void update() {
    }

    public void delete(int id) {
    }
}