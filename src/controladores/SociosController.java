package controladores;

import Clases.Socio;
import Enumeradores.TipoMembresia;
import Gestores.GestorSocios;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class SociosController {

    // Se inicializa por defecto para respetar la arquitectura actual.
    private GestorSocios miGestor = new GestorSocios();

    @FXML
    private TableView<Socio> tablaSocios;
    @FXML
    private TableColumn<Socio, String> colNombre;
    @FXML
    private TableColumn<Socio, TipoMembresia> colMembresia;
    @FXML
    private TableColumn<Socio, Void> colAcciones;

    @FXML
    private TextField txtDniBuscar;

    private final ObservableList<Socio> sociosData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colMembresia.setCellValueFactory(new PropertyValueFactory<>("membresia"));
        configurarBotonAsignarRutina();
        tablaSocios.setItems(sociosData);
    }

    public void setGestorSocios(GestorSocios gestorSocios) {
        this.miGestor = gestorSocios;
    }

    public void cargarSocios() {
        sociosData.setAll(miGestor.listarSocios());
    }

    @FXML
    private void buscarPorDni() {
        String dni = txtDniBuscar.getText();
        if (dni == null || dni.isBlank()) {
            cargarSocios();
            return;
        }

        Socio encontrado = miGestor.buscarSocioPorDni(dni);
        sociosData.clear();
        if (encontrado != null) {
            sociosData.add(encontrado);
        }
    }

    @FXML
    private void guardarCambios() {
        miGestor.guardarSociosEnJSON();
    }

    private void configurarBotonAsignarRutina() {
        colAcciones.setCellFactory(param -> new TableCell<>() {
            private final Button btnAsignar = new Button("Asignar Rutina");

            {
                btnAsignar.getStyleClass().add("btn-primary");
                btnAsignar.setOnAction(event -> {
                    Socio socio = getTableView().getItems().get(getIndex());
                    mostrarMensaje("Rutinas", "Aquí podés conectar GestorRutinas para: " + socio.getNombre());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnAsignar);
            }
        });
    }

    private void mostrarMensaje(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
