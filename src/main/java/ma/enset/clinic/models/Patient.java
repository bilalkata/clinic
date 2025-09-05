package ma.enset.clinic.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Patient {
    private String nom;
    private int age;

    public Patient(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return nom + " (" + age + " ans)";
    }

    public static ObservableList<Patient> patients = FXCollections.observableArrayList();

}
