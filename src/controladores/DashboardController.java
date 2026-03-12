package controladores;

import Clases.Pago;
import Gestores.Gestor;
import Gestores.GestorSocios;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private StackPane contentPane;

    private GestorSocios gestorSocios;
    private Gestor<Pago> gestorPagos;

    public void setGestores(GestorSocios gestorSocios, Gestor<Pago> gestorPagos) {
        this.gestorSocios = gestorSocios;
        this.gestorPagos = gestorPagos;
        mostrarSocios();
    }

    @FXML
    private void mostrarDashboard() {
        contentPane.getChildren().clear();
    }

    @FXML
    private void mostrarSocios() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/socios-view.fxml"));
            Node vista = loader.load();
            SociosController controller = loader.getController();
            controller.setGestorSocios(gestorSocios);
            controller.cargarSocios();
            contentPane.getChildren().setAll(vista);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar la vista de socios", e);
        }
    }

    @FXML
    private void mostrarPagos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/pagos-view.fxml"));
            Node vista = loader.load();
            PagosController controller = loader.getController();
            controller.setGestores(gestorSocios, gestorPagos);
            contentPane.getChildren().setAll(vista);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo cargar la vista de pagos", e);
        }
    }
}
