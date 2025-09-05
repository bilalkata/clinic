package ma.enset.clinic;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Clinic extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(Clinic.class.getResource("/ma/enset/clinic/menu-view.fxml"));
        Scene scene = new Scene(loader.load(), 600, 400);
        stage.setTitle("Application de gestion des consultations");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
