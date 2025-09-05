package ma.enset.clinic.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ma.enset.clinic.models.Medecin;

public class MedecinController {
    @FXML private TextField nameField;
    @FXML private TextField specialiteField;
    @FXML private ListView<Medecin> medecins;

    @FXML
    public void initialize() {
        medecins.setItems(Medecin.medecins);
    }

    @FXML
    private void addMedecin() {
        String nom = nameField.getText();
        String specialite = specialiteField.getText();
        if (!nom.isEmpty() && !specialite.isEmpty()) {
            Medecin.medecins.add(new Medecin(nom, specialite));
            nameField.clear();
            specialiteField.clear();
        }
    }

    @FXML
    private void deleteMedecin() {
        Medecin selected = medecins.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Medecin.medecins.remove(selected);
        }
    }

    @FXML
    private void backToMenu() throws Exception {
        javafx.stage.Stage stage = (javafx.stage.Stage) medecins.getScene().getWindow();
        javafx.scene.Scene scene = new javafx.scene.Scene(
                new javafx.fxml.FXMLLoader(getClass().getResource("/ma/enset/clinic/menu-view.fxml")).load()
        );
        stage.setScene(scene);
    }
}
