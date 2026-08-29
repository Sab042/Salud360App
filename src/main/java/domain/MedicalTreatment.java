package domain;

import java.util.Date;

public class MedicalTreatment {
    private Integer idTreatment;
    private String medications;
    private Integer idMedications;
    private Date startdate;
    private Date enddate;
    private String posology;
    private String prescription;


    public MedicalTreatment(Integer idTreatment, String medications, Integer idMedications, Date startdate, Date enddate, String posology, String prescription) {
        this.idTreatment = idTreatment;
        this.medications = medications;
        this.idMedications = idMedications;
        this.startdate = startdate;
        this.enddate = enddate;
        this.posology = posology;
        this.prescription = prescription;
    }

    public Integer getIdTreatment() {
        return idTreatment;
    }

    public void setIdTreatment(Integer idTreatment) {
        this.idTreatment = idTreatment;
    }

    public String getMedications() {
        return medications;
    }

    public void setMedications(String medications) {
        this.medications = medications;
    }

    public Integer getIdMedications() {
        return idMedications;
    }

    public void setIdMedications(Integer idMedications) {
        this.idMedications = idMedications;
    }

    public Date getStartdate() {
        return startdate;
    }

    public void setStartdate(Date startdate) {
        this.startdate = startdate;
    }

    public Date getEnddate() {
        return enddate;
    }

    public void setEnddate(Date enddate) {
        this.enddate = enddate;
    }

    public String getPosology() {
        return posology;
    }

    public void setPosology(String posology) {
        this.posology = posology;
    }

    public String getPrescription() {
        return prescription;
    }

    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }
    // Methods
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
