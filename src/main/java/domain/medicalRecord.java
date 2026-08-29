package domain;

public class medicalRecord extends Person {

    // Attributes
    private int idHc;
    private int idPatient;

    // Constructors
    public medicalRecord() {
        super();
    }

    public medicalRecord(int idHc, int idPatient) {
        this.idHc = idHc;
        this.idPatient = idPatient;
    }

    // Constructor completo (combina los atributos de Person + MedicalRecord)

    public medicalRecord(int id, String docType, String name, String lastName, String phone, String email, String address, String password, String user, Date birthDate, int idHc, int idpacients) {
        super(id, docType, name, lastName, phone, email, address, password, user, birthDate);
        this.idHc = idHc;
        this.idPatient = idPatient;
    }

    // Getters and Setters


    public int getIdHc() {
        return idHc;
    }

    public void setIdHc(int idHc) {
        this.idHc = idHc;
    }

    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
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