package com.example.parque.controller;

import com.example.parque.dao.DinosaurioDAO;
import com.example.parque.dao.RevisionDAO;
import com.example.parque.model.Dinosaurio;
import com.example.parque.model.RevisionMedica;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class RevisionController implements Initializable {

    @FXML private ComboBox<Dinosaurio> cmbRevisiones;
    @FXML private TextField txtMotivo;
    @FXML private TableView<RevisionMedica> tblRevisiones;
    @FXML private TableColumn<RevisionMedica, String> colDinosaurio;
    @FXML private TableColumn<RevisionMedica, String> colMotivo;
    @FXML private TableColumn<RevisionMedica, LocalDate> colFecha;
    @FXML private TableColumn<RevisionMedica, String> colEstado;

    private RevisionDAO revisionDAO = new RevisionDAO();
    private DinosaurioDAO dinosaurioDAO = new DinosaurioDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colDinosaurio.setCellValueFactory(new PropertyValueFactory<>("nombreDinosaurio"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        cmbRevisiones.setItems(FXCollections.observableArrayList(dinosaurioDAO.obtenerTodos()));
        cargarDatos();
    }
    private void cargarDatos() {
        tblRevisiones.setItems(FXCollections.observableArrayList(revisionDAO.obtenerTodos()));
    }

    @FXML
    private void agregarRevision(){
        Dinosaurio d = cmbRevisiones.getSelectionModel().getSelectedItem();
        String motivo = txtMotivo.getText().trim();
        if(d == null || motivo.isEmpty()){
            mostrarMensaje("Seleccione un dinosaurio e ingrese el motivo", Alert.AlertType.WARNING);
            return;
        }
        revisionDAO.insertar(new RevisionMedica(0, d.getId(), "", motivo, LocalDate.now(), false));
        txtMotivo.setText("");
        cargarDatos();
    }

    @FXML
    private void cambiarEstado(){
        RevisionMedica r = tblRevisiones.getSelectionModel().getSelectedItem();
        if(r == null){
            mostrarMensaje("Seleccione una revisión", Alert.AlertType.WARNING);
            return;
        }
        revisionDAO.actualizarEstado(r.getId(), !r.isAtendida());
        cargarDatos();
    }

    @FXML
    private void eliminarRevision(){
        RevisionMedica r = tblRevisiones.getSelectionModel().getSelectedItem();
        if(r == null){
            mostrarMensaje("Seleccione una revisión", Alert.AlertType.WARNING);
            return;
        }
        revisionDAO.eliminar(r.getId());
        cargarDatos();
    }

    private void mostrarMensaje(String titulo, Alert.AlertType tipo){
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(titulo);
        alert.showAndWait();
    }

    @FXML
    private void irADinosaurios(ActionEvent event){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/parque/views/dinosaurios.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e){
            System.err.println("Error: " + e.getMessage());
        }
    }
}
