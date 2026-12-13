module com.example.parque {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.parque.model to javafx.base;
    opens com.example.parque.controller to javafx.fxml;
    opens com.example.parque.views to javafx.fxml;
    opens com.example.parque to javafx.fxml;
    exports com.example.parque;
}