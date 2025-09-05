package ma.enset.clinic.controllers;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.stage.Window;

import java.io.IOException;

public class MenuController {
    private void open(String fxml) throws IOException {
        Stage stage = (Stage) javafx.stage.Stage.getWindows().filtered(Window::isShowing).get(0);
        Scene scene = new Scene(new FXMLLoader(getClass().getResource("/ma/enset/clinic/" + fxml)).load());
        stage.setScene(scene);
    }

    @FXML private void openPatients() throws IOException { open("patients-view.fxml"); }
    @FXML private void openMedecins() throws IOException { open("medecins-view.fxml"); }
    @FXML private void openConsultations() throws IOException { open("consultations-view.fxml"); }
}
