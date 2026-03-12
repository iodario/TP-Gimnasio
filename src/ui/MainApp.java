package ui;

import Clases.ClaseGrupal;
import Clases.Pago;
import Clases.Reserva;
import Clases.Rutina;
import Gestores.Gestor;
import Gestores.GestorEmpleados;
import Gestores.GestorSocios;
import ManejoJSON.GestionJSON;
import controladores.DashboardController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    private final GestorSocios gestorSocios = new GestorSocios();
    private final GestorEmpleados gestorEmpleados = new GestorEmpleados();
    private final Gestor<ClaseGrupal> gestorClases = new Gestor<>();
    private final Gestor<Reserva> gestorReservas = new Gestor<>();
    private final Gestor<Pago> gestorPagos = new Gestor<>();
    private final Gestor<Rutina> gestorRutinas = new Gestor<>();

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/dashboard-view.fxml"));
        Parent root = loader.load();

        DashboardController controller = loader.getController();
        controller.setGestores(gestorSocios, gestorPagos);

        Scene scene = new Scene(root, 1200, 760);
        scene.getStylesheets().add(getClass().getResource("/vistas/app.css").toExternalForm());

        stage.setTitle("TP-GIMNASIO | Gestión");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        gestorSocios.guardarSociosEnJSON();
        gestorEmpleados.guardarEmpleadosEnJSON();

        GestionJSON.guardarGimnasio(
                "gimnasio.json",
                "FitLife",
                "Sin dirección",
                "Sin teléfono",
                gestorSocios,
                gestorEmpleados,
                gestorClases,
                gestorReservas,
                gestorPagos,
                gestorRutinas
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}
