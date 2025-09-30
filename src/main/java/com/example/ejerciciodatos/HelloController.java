package com.example.ejerciciodatos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Persona;

import javax.swing.*;
import java.util.ArrayList;

public class HelloController {

    ArrayList<Persona> personas = new ArrayList<>();

    @FXML
    private Label welcomeText;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtSex;
    @FXML
    private TextField txtCity;
    @FXML
    private Button btnSave;
    @FXML
    private TableView<Persona> tblPersonas;
    @FXML
    private TableColumn<Persona, String> colName;
    @FXML
    private TableColumn<Persona, String> colSex;
    @FXML
    private TableColumn<Persona, String> colCity;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onbtnSaveClick(){
        personas.add(new Persona(txtName.getText(), txtSex.getText(), txtCity.getText()));
    }

    @FXML
    protected void onbtnViewDataClick() {

        ObservableList<Persona> data= FXCollections.observableArrayList(personas);
        tblPersonas.setItems(data);


//        String lista = "";
//
//        for(Persona persona : personas){
//            lista += persona.toString();
//        }
//
//        JOptionPane.showMessageDialog(null, lista);
    }

    @FXML
    public void initialize(){
        colName.setCellValueFactory(new PropertyValueFactory<>( "name"));
        colSex.setCellValueFactory(new PropertyValueFactory<>("sex"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
    }
}
