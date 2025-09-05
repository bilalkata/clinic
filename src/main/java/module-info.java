module ma.enset.clinic {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;


    opens ma.enset.clinic to javafx.fxml;
    exports ma.enset.clinic;
    exports ma.enset.clinic.controllers;

    opens ma.enset.clinic.controllers to javafx.fxml;
}