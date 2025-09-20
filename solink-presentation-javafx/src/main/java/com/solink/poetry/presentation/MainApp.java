package com.solink.poetry.presentation;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/solink/poetry/presentation/main.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        stage.setTitle("Solink Poetry Workspace");
        stage.setScene(scene);
        stage.show();
    }
}
