package domain;

public class Patient extends domain.Person {
 private String role;
 private String diagnostic;
 private Integer medicalRecordNumber;

 //Getters

    public String getRole() {
        return role;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public Integer getMedicalRecordNumber() {
        return medicalRecordNumber;
    }
    //Setters

    public void setRole(String role) {
        this.role = role;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public void setMedicalRecordNumber(Integer medicalRecordNumber) {
        this.medicalRecordNumber = medicalRecordNumber;
    }
    //Metodo vacio sin argumentos

    @Override
    public void create() {
        super.create();
    }
    //Metodo vacio con argumentos

    public void selectById(int id){

    }

    public void selectAll(){

    }

    public void update(){

    }

    public void delete(int id ){

    }

}
