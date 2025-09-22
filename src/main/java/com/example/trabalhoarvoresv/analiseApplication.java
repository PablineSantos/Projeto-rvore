package com.example.trabalhoarvoresv;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

// CLASSE MAIN (QUE RODARÁ O PROGRAMA)
public class analiseApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(analiseApplication.class.getResource("interface.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1350, 720);
        stage.setTitle("Processador de palavras");
        stage.setScene(scene);
        stage.show();
    }
}
