package com.example.parque.controller;


import com.example.parque.model.*;
import com.example.parque.repository.DinosaurioRepository;
import com.example.parque.repository.RevisionRepository;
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
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

public class RevisionController implements Initializable {

    @FXML private ComboBox<Dinosaurio> cmbRevisiones;
    @FXML private TextField txtMotivo;
    @FXML private TableView<RevisionMedica> tblRevisiones;
    @FXML private TableColumn<RevisionMedica, String> colDinosaurio;
    @FXML private TableColumn<RevisionMedica, String> colMotivo;
    @FXML private TableColumn<RevisionMedica, LocalDate> colFecha;
    @FXML private TableColumn<RevisionMedica, String> colEstado;

    private RevisionRepository revisionRepo = new RevisionRepository();
    private DinosaurioRepository dinosaurioRepo = new DinosaurioRepository();

    @Override
    public  void initialize(URL location, ResourceBundle resource){
        colDinosaurio.setCellValueFactory(new PropertyValueFactory<>("nombreDinosaurio"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        try {
            cmbRevisiones.setItems(FXCollections.observableArrayList(dinosaurioRepo.obtenerTodos()));
        }catch (SQLException e){
            mostrarMensaje("Error al cargar dinosaurios: " + e.getMessage(), Alert.AlertType.ERROR);
        }
        cargarDatos();
    }
    private void cargarDatos(){
        try {
            tblRevisiones.setItems(FXCollections.observableArrayList(revisionRepo.obtenerTodos()));
        }catch (SQLException e){
            mostrarMensaje("Error al cargar revisiones: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void agregarRevision(){
        Dinosaurio d = cmbRevisiones.getSelectionModel().getSelectedItem();
        String motivo = txtMotivo.getText().trim();
        if(d== null || motivo.isEmpty()){
            mostrarMensaje("Seleccione un dinosaurio e ingrese el motivo", Alert.AlertType.WARNING);
            return;
        }
        try {
            revisionRepo.insertar(new RevisionMedica(0, d.getId(), "", motivo, LocalDate.now(), false));
            txtMotivo.setText("");
            cargarDatos();
        }catch (SQLException e){
            mostrarMensaje("No se pudo guardar la revisión" + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    @FXML
    private void cambiarEstado(){
        RevisionMedica r = tblRevisiones.getSelectionModel().getSelectedItem();
        if(r == null){
            mostrarMensaje("Seleccione una revisión", Alert.AlertType.WARNING);
            return;
        }
        try {
            revisionRepo.actualizarEstado(r.getId(), !r.isAtendida());
            cargarDatos();
        }catch (SQLException e){
            mostrarMensaje("No se pudo cambiar el estado: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarRevision(){
        RevisionMedica r = tblRevisiones.getSelectionModel().getSelectedItem();
        if(r==null){
            mostrarMensaje("Seleccione una revisión", Alert.AlertType.WARNING);
            return;
        }
        if (!confirmar("¿Desea eliminar la revisión de " + r.getNombreDinosaurio() + "?"))
            return;
        try {
            revisionRepo.eliminar(r.getId());
            cargarDatos();
        }catch (SQLException e){
            mostrarMensaje("No se pudo eliminar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void mostrarMensaje(String titulo, Alert.AlertType tipo){
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(titulo);
        alert.showAndWait();
    }
    private boolean confirmar(String mensaje){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        Optional<ButtonType> respuesta = alert.showAndWait();
        return respuesta.isPresent() && respuesta.get() == ButtonType.OK;
    }

    @FXML
    private void irADinosaurios(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/parque/views/dinosaurios.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}