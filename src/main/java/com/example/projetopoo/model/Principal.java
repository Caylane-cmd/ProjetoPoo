package com.example.projetopoo.model;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class c extends Application {
    Stage janela;

    @Override
    public void start(Stage stage) throws Exception {

        janela=stage;

        Parent T = FXMLLoader.load(getClass().getResource("tela/cybersecurity.fxml"));

        Scene scene =new Scene(T);

        janela.setScene(scene);
        janela.show();
    }
}

