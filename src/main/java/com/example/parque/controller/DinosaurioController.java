package com.example.parque.controller;

import com.example.parque.model.*;
import com.example.parque.repository.DinosaurioRepository;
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
import java.util.Optional;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class DinosaurioController implements Initializable {
    @FXML private TextField txtName;
    @FXML private TextField txtEspecie;
    @FXML private TextField txtPeso;
    @FXML private  ComboBox<String> cmbDieta;
    @FXML private TableView<Dinosaurio> tblDinosaurio;
    @FXML private TableColumn<Dinosaurio, String> colName;
    @FXML private TableColumn<Dinosaurio, String> colEspecie;
    @FXML private TableColumn<Dinosaurio, Double> colPeso;
    @FXML private TableColumn<Dinosaurio, String> colDieta;
    @FXML private TableColumn<Dinosaurio, Double> colRacion;
    @FXML private TableColumn<Dinosaurio, String> colEstado;
    @FXML private TableColumn<Dinosaurio, LocalDate> colFechaIngreso;

    private DinosaurioRepository repo = new DinosaurioRepository();

    @Override
    public void initialize(URL location, ResourceBundle resource){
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
    private void cargarDatos(){
        try{
            tblDinosaurio.setItems(FXCollections.observableArrayList(repo.obtenerTodos()));
        } catch (SQLException e) {
            mostrarMensaje("Error al cargar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    @FXML private void agregarDinosaurio(){
        String nombre = txtName.getText().trim();
        String especie = txtEspecie.getText().trim();
        int dieta = cmbDieta.getSelectionModel().getSelectedIndex() + 1;

        if(nombre.isEmpty() || especie.isEmpty() || dieta == 0){
            mostrarMensaje("Complete todos los campos", Alert.AlertType.ERROR);
            return;
        }

        double peso;
        try {
            peso = Double.parseDouble(txtPeso.getText().trim());
        }catch (NumberFormatException e){
            mostrarMensaje("Ingrese un número", Alert.AlertType.WARNING);
            return;
        }
        if (peso <= 0){
            mostrarMensaje("El peso debe ser mayor a 0", Alert.AlertType.WARNING);
            return;
        }
        LocalDate hoy = LocalDate.now();
        Dinosaurio d;
        if(dieta == 1) d= new Carnivoro(0, nombre,especie,peso,hoy);
        else if(dieta == 2) d = new Herbivoro(0, nombre,especie,peso,hoy);
        else if(dieta == 3) d = new Omnivoro(0, nombre,especie,peso,hoy);
        else d = new Pescivoro(0, nombre,especie,peso,hoy);

        try {
            repo.guardar(d);
            limpiarCampo();
            cargarDatos();

        }catch (SQLException e){
            mostrarMensaje("No se pudo guardar: " + e.getMessage(), Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void editarDinosaurio(){
        Dinosaurio d = tblDinosaurio.getSelectionModel().getSelectedItem();
        if (d == null){
            mostrarMensaje("Seleccione un dinosurio", Alert.AlertType.WARNING);
            return;
        }

        String nombre = txtName.getText().trim();
        String especie = txtEspecie.getText().trim();
        if (nombre.isEmpty() || especie.isEmpty()){
            mostrarMensaje("Complete nombre y especie", Alert.AlertType.WARNING);
            return;
        }

        double peso;
        try {
            peso = Double.parseDouble(txtPeso.getText().trim());
        } catch (NumberFormatException e) {
            mostrarMensaje("El peso dbe ser un número real", Alert.AlertType.WARNING);
            return;
        }
        if (peso <= 0){
            mostrarMensaje("El peso debe ser mayor a 0", Alert.AlertType.WARNING);
            return;
        }

        d.setName(nombre);
        d.setEspecie(especie);
        d.setPesoKg(peso);

        try {
            repo.actualizar(d);
            limpiarCampo();
            cargarDatos();
        } catch (SQLException e) {
            mostrarMensaje("No se puede actualizar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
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
        if (!confirmar("¿Desea eliminar a " + d.getName() + "?")){
                return;
        }
        try {
            repo.eliminar(d.getId());
            limpiarCampo();
            cargarDatos();
        }catch (SQLException e){
            mostrarMensaje("No se pudo eliminar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void limpiarCampo(){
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
    private boolean confirmar(String mensaje){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        Optional<ButtonType> respuesta = alert.showAndWait();
        return respuesta.isPresent() && respuesta.get() == ButtonType.OK;
    }

    @FXML
    private void irARevisiones(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/parque/views/revisiones.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}
