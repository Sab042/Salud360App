package domain;

public class DoctorOffice {

    // Attributes

    private Integer officeNumber;
    private Integer professionalCard;
    private Integer idPatient;

    // Constructors
    public DoctorOffice() {
        super();
    }

    public DoctorOffice(Integer officeNumber, Integer professionalCard, Integer idPatient) {
        this.officeNumber = officeNumber;
        this.professionalCard = professionalCard;
        this.idPatient = idPatient;
    }

    // Getters and Setters

    public Integer getOfficeNumber() {
        return officeNumber;
    }

    public void setOfficeNumber(Integer officeNumber) {
        this.officeNumber = officeNumber;
    }

    public Integer getProfessionalCard() {
        return professionalCard;
    }

    public void setProfessionalCard(Integer professionalCard) {
        this.professionalCard = professionalCard;
    }

    public Integer getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(Integer idPatient) {
        this.idPatient = idPatient;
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
