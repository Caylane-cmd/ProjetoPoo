package com.example.projetopoo.model.dao;

import com.example.projetopoo.model.dao.impl.ClienteDAOJDBC;
import com.example.projetopoo.model.entities.Cliente;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class TextDB {
    public static void main(String[] args) {
        ClienteDAOJDBC dao = new ClienteDAOJDBC();

      //  Cliente c = new Cliente(1000,"Maria","Maria@gmail.com","985643211","Rua da Felicidade","753.344.6-01");

//dao.inserir(c);


        System.out.println(dao.listar());

    }
}
