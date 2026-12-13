package com.example.parque.controller;

import com.example.parque.dao.DinosaurioDAO;
import com.example.parque.model.*;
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

public class DinosaurioController implements Initializable {
    @FXML private TextField txtName;
    @FXML private TextField txtEspecie;
    @FXML private TextField txtPeso;
    @FXML private ComboBox<String> cmbDieta;
    @FXML private TableView<Dinosaurio> tblDinosaurio;
    @FXML private TableColumn<Dinosaurio, String> colName;
    @FXML private TableColumn<Dinosaurio, String> colEspecie;
    @FXML private TableColumn<Dinosaurio, Double> colPeso;
    @FXML private TableColumn<Dinosaurio, String> colDieta;
    @FXML private TableColumn<Dinosaurio, Double> colRacion;
    @FXML private TableColumn<Dinosaurio, String> colEstado;
    @FXML private TableColumn<Dinosaurio, LocalDate> colFechaIngreso;

    private DinosaurioDAO dao = new DinosaurioDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDieta.setCellValueFactory(new PropertyValueFactory<>("dieta"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("pesoKg"));
        colRacion.setCellValueFactory(new PropertyValueFactory<>("racionKg"));
        cmbDieta.getItems().addAll("Carnívoro", "Herbívoro", "Omnívoro", "Piscívoro");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        cargarDatos();
    }

    private void cargarDatos() {
        tblDinosaurio.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
    }

    @FXML
    private void agregarDinosaurio(){
        String nombre = txtName.getText().trim();
        String especie = txtEspecie.getText().trim();
        int dieta = cmbDieta.getSelectionModel().getSelectedIndex() + 1;

        if (nombre.isEmpty() || especie.isEmpty() || dieta ==0) {
            mostrarMensaje("Complete todos los campos", Alert.AlertType.WARNING);
            return;
        }

        double peso;
        try{
            peso = Double.parseDouble(txtPeso.getText().trim());
        }catch(NumberFormatException e){
            mostrarMensaje("Ingrese un número", Alert.AlertType.WARNING );
            return;
        }
        if (peso <= 0){
            mostrarMensaje("El peso debe ser mayor a 0", Alert.AlertType.WARNING);
            return;
        }

        LocalDate hoy = LocalDate.now();
        Dinosaurio d;
        if (dieta == 1) d = new Carnivoro(0, nombre,especie,peso,hoy);
        else if (dieta == 2) d = new Herbivoro(0, nombre,especie,peso,hoy);
        else if (dieta == 3) d = new Omnivoro(0, nombre,especie,peso,hoy);
        else  d = new Pescivoro(0, nombre,especie,peso,hoy);

        dao.insertar(d);
        limpiarCampos();
        cargarDatos();
    }

    @FXML
    private void editarDinosaurio(){
        Dinosaurio d = tblDinosaurio.getSelectionModel().getSelectedItem();
        if (d == null){
            mostrarMensaje("Seleccione un dinosaurio", Alert.AlertType.WARNING);
            return;
        }
        try{
            d.setName(txtName.getText());
            d.setEspecie(txtEspecie.getText());
            d.setPesoKg(Double.parseDouble(txtPeso.getText()));
        }catch(NumberFormatException e){
            mostrarMensaje("El peso debe ser un número", Alert.AlertType.WARNING);
            return;
        }
        dao.actualizar(d);
        limpiarCampos();
        cargarDatos();
    }

    @FXML
    private void seleccionarDinosaurio(){
        Dinosaurio d = tblDinosaurio.getSelectionModel().getSelectedItem();
        if (d != null){
            txtName.setText(d.getName());
            txtEspecie.setText(d.getEspecie());
            txtPeso.setText(Double.toString(d.getPesoKg()));
        }
    }

    @FXML
    private void eliminarDinosaurio(){
        Dinosaurio d = tblDinosaurio.getSelectionModel().getSelectedItem();
        if (d == null){
            mostrarMensaje("Seleccione un dinosaurio", Alert.AlertType.WARNING);
            return;
        }
        dao.eliminar(d.getId());
        cargarDatos();

    }
    private void limpiarCampos(){
        txtName.clear();
        txtEspecie.clear();
        txtPeso.clear();
        cmbDieta.getSelectionModel().clearSelection();
    }

    private void mostrarMensaje(String titulo, Alert.AlertType tipo){
        Alert alert = new Alert(tipo);
        alert.setHeaderText(null);
        alert.setContentText(titulo);
        alert.showAndWait();
    }

    @FXML
    private void irARevisiones(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/parque/views/revisiones.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e){
            System.err.println("Error: " + e.getMessage());
        }
    }
}
