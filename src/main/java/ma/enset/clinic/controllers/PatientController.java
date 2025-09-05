package ma.enset.clinic.controllers;

import ma.enset.clinic.models.Patient;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;

public class PatientController {
    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private ListView<Patient> patients;

    @FXML
    public void initialize() {
        patients.setItems(Patient.patients);
    }

    @FXML
    private void addPatient() {
        String nom = nameField.getText();
        String ageTxt = ageField.getText();
        if (!nom.isEmpty() && !ageTxt.isEmpty()) {
            try {
                int age = Integer.parseInt(ageTxt);
                Patient.patients.add(new Patient(nom, age));
                nameField.clear();
                ageField.clear();
            } catch (NumberFormatException e) {
                System.err.println("Âge invalide !");
            }
        }
    }

    @FXML
    private void deletePatient() {
        Patient selected = patients.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Patient.patients.remove(selected);
        }
    }

    @FXML
    private void backToMenu() throws Exception {
        javafx.stage.Stage stage = (javafx.stage.Stage) patients.getScene().getWindow();
        javafx.scene.Scene scene = new javafx.scene.Scene(
                new javafx.fxml.FXMLLoader(getClass().getResource("/ma/enset/clinic/menu-view.fxml")).load()
        );
        stage.setScene(scene);
    }
}
