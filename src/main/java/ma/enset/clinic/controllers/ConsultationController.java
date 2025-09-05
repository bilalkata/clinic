package ma.enset.clinic.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import ma.enset.clinic.models.*;

import java.io.IOException;
import java.time.LocalDate;

public class ConsultationController {

    @FXML private ComboBox<Patient> patientComboBox;
    @FXML private ComboBox<Medecin> medecinComboBox;
    @FXML private DatePicker datePicker;
    @FXML private TextField remarqueField;
    @FXML private ListView<Consultation> consultationsList;

    private static final javafx.collections.ObservableList<Consultation> consultations = Consultation.consultations;

    @FXML
    public void initialize() {
        patientComboBox.setItems(Patient.patients);
        medecinComboBox.setItems(Medecin.medecins);

        consultationsList.setItems(consultations);

        datePicker.setValue(LocalDate.now());
    }

    @FXML
    private void addConsultation() {
        Patient patient = patientComboBox.getSelectionModel().getSelectedItem();
        Medecin medecin = medecinComboBox.getSelectionModel().getSelectedItem();
        LocalDate date = datePicker.getValue();
        String remarque = remarqueField.getText();

        if (patient != null && medecin != null && date != null) {
            Consultation c = new Consultation(patient, medecin, date, remarque);
            consultations.add(c);
            remarqueField.clear();
            patientComboBox.getSelectionModel().clearSelection();
            medecinComboBox.getSelectionModel().clearSelection();
            datePicker.setValue(LocalDate.now());
        }
    }

    @FXML
    private void deleteConsultation() {
        Consultation selected = consultationsList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            consultations.remove(selected);
        }
    }

    @FXML
    private void backToMenu() throws IOException {
        Stage stage = (Stage) consultationsList.getScene().getWindow();
        javafx.scene.Scene scene = new javafx.scene.Scene(
                new javafx.fxml.FXMLLoader(getClass().getResource("/ma/enset/clinic/menu-view.fxml")).load()
        );
        stage.setScene(scene);
    }
}
