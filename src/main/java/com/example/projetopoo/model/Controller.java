package com.example.projetopoo.model;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

    public class Controller {

        @FXML
        private Button bt_deletar;

        @FXML
        private Button bt_editar;

        @FXML
        private Button bt_salvar;

        @FXML
        private TableColumn<?, ?> coluna_contrato;

        @FXML
        private TableColumn<?, ?> coluna_email;

        @FXML
        private TableColumn<?, ?> coluna_id;

        @FXML
        private TableColumn<?, ?> coluna_nome;

        @FXML
        private TableColumn<?, ?> coluna_servico;

        @FXML
        private TableColumn<?, ?> coluna_telefone;

        @FXML
        private TextField contrato;

        @FXML
        private TextField email;

        @FXML
        private TextField nome;

        @FXML
        private TextField servico;

        @FXML
        private TextField telefone;

    }
