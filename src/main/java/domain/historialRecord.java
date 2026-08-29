package domain;

import java.util.Date;

public class historialrecord {
    // Attributes
    private int idregistre;
    private Date dateOvisit;
    private int reasonofvisit;
    private int appointmentcost;
    // Constructors


    public historialrecord(int idregistre, Date dateOvisit, int reasonofvisit, int appointmentcost) {
        this.idregistre = idregistre;
        this.dateOvisit = dateOvisit;
        this.reasonofvisit = reasonofvisit;
        this.appointmentcost = appointmentcost;
    }
    // Getters and Setters

    public int getIdregistre() {
        return idregistre;
    }

    public void setIdregistre(int idregistre) {
        this.idregistre = idregistre;
    }

    public Date getDateOvisit() {
        return dateOvisit;
    }

    public void setDateOvisit(Date dateOvisit) {
        this.dateOvisit = dateOvisit;
    }

    public int getReasonofvisit() {
        return reasonofvisit;
    }

    public void setReasonofvisit(int reasonofvisit) {
        this.reasonofvisit = reasonofvisit;
    }

    public int getAppointmentcost() {
        return appointmentcost;
    }

    public void setAppointmentcost(int appointmentcost) {
        this.appointmentcost = appointmentcost;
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
