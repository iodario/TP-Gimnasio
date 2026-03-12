package controladores;

import Clases.Pago;
import Enumeradores.MedioDePago;
import Excepciones.DatoInvalidoException;
import Gestores.Gestor;
import Gestores.GestorSocios;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.UUID;

public class PagosController {

    private GestorSocios gestorSocios;
    private Gestor<Pago> gestorPagos;

    @FXML
    private TextField txtDniSocio;
    @FXML
    private TextField txtPeriodo;
    @FXML
    private TextField txtMonto;
    @FXML
    private ComboBox<MedioDePago> cbMedioPago;

    @FXML
    private void initialize() {
        cbMedioPago.setItems(FXCollections.observableArrayList(MedioDePago.values()));
    }

    public void setGestores(GestorSocios gestorSocios, Gestor<Pago> gestorPagos) {
        this.gestorSocios = gestorSocios;
        this.gestorPagos = gestorPagos;
    }

    @FXML
    private void registrarPago() {
        String dni = txtDniSocio.getText();
        if (gestorSocios.buscarSocioPorDni(dni) == null) {
            mostrarAlerta("Socio inexistente", "No existe un socio con DNI " + dni, Alert.AlertType.WARNING);
            return;
        }

        try {
            YearMonth.parse(txtPeriodo.getText()); // formato esperado: yyyy-MM
            double monto = Double.parseDouble(txtMonto.getText());
            MedioDePago medio = cbMedioPago.getValue();

            if (medio == null) {
                mostrarAlerta("Dato faltante", "Seleccioná un medio de pago.", Alert.AlertType.WARNING);
                return;
            }

            Pago pago = new Pago(
                    UUID.randomUUID().toString(),
                    medio.name(),
                    monto,
                    txtPeriodo.getText(),
                    dni
            );

            gestorPagos.agregar(pago);
            limpiarFormulario();
            mostrarAlerta("Pago registrado", "El pago fue registrado correctamente.", Alert.AlertType.INFORMATION);

        } catch (DateTimeParseException e) {
            mostrarAlerta("Período inválido", "Usá formato yyyy-MM (ejemplo: 2026-03).", Alert.AlertType.ERROR);
        } catch (NumberFormatException e) {
            mostrarAlerta("Monto inválido", "Ingresá un monto numérico válido.", Alert.AlertType.ERROR);
        } catch (DatoInvalidoException e) {
            mostrarAlerta("No se pudo registrar", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void limpiarFormulario() {
        txtDniSocio.clear();
        txtPeriodo.clear();
        txtMonto.clear();
        cbMedioPago.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
