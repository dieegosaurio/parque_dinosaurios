package com.example.parque;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/parque/views/dinosaurios.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 647, 500);
        stage.setTitle("Jurassic Park");
        stage.setScene(scene);
        stage.show();
    }
}
