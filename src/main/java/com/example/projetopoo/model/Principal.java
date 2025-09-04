package com.example.projetopoo.model;

import com.example.projetopoo.model.dao.TextDB;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Principal extends Application {
    Stage janela;

    @Override
    public void start(Stage stage) throws Exception {
        TextDB textDB=new TextDB();

        Parent root = FXMLLoader.load(getClass().getResource("tela/cybersecurity.fxml"));
        Scene scene= new Scene(root);
        stage.show();

        janela=stage;

        Parent T = FXMLLoader.load(getClass().getResource("tela/cybersecurity.fxml"));

        Scene ascene =new Scene(T);

        janela.setScene(ascene);
        janela.show();
    }
}

