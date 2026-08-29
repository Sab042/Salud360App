package domain;

public class allergies {

    // Attributes

    private int idAllergies;
    private int idPatient;
    private String description;

    // constructor
    // s
    public allergies() {

    }

    public allergies(int idAllergies, int idPatient, String description) {
        this.idAllergies = idAllergies;
        this.idPatient = idPatient;
        this.description = description;
    }

    // Getters and Setters

    public int getIdAllergies() {
        return idAllergies;
    }

    public void setIdAllergies(int idAllergies) {
        this.idAllergies = idAllergies;
    }

    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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