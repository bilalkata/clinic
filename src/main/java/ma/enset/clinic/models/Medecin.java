package ma.enset.clinic.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Medecin {
    private String nom;
    private String specialite;

    public Medecin(String nom, String specialite) {
        this.nom = nom;
        this.specialite = specialite;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    @Override
    public String toString() {
        return nom + " - " + specialite;
    }

    public static ObservableList<Medecin> medecins = FXCollections.observableArrayList();

}
