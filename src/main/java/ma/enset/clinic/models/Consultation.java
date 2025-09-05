package ma.enset.clinic.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class Consultation {
    private Patient patient;
    private Medecin medecin;
    private LocalDate date;
    private String remarque;

    public Consultation(Patient patient, Medecin medecin, LocalDate date, String remarque) {
        this.patient = patient;
        this.medecin = medecin;
        this.date = date;
        this.remarque = remarque;
    }

    public Patient getPatient() { return patient; }
    public Medecin getMedecin() { return medecin; }
    public LocalDate getDate() { return date; }
    public String getRemarque() { return remarque; }

    @Override
    public String toString() {
        return "Consultation : " + patient.getNom() +
                " avec Dr. " + medecin.getNom() +
                " le " + date +
                " [" + remarque + "]";
    }

    public static ObservableList<Consultation> consultations = FXCollections.observableArrayList();

}
