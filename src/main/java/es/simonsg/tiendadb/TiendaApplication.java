package es.simonsg.tiendadb;

import es.simonsg.tiendadb.controller.SceneManager;
import es.simonsg.tiendadb.model.util.JPAUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;

public class TiendaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/dbTienda",
                "postgres",
                "1234")) {
            System.out.println("Conexión OK");
        } catch (Exception e) {
            e.printStackTrace();
        }


        SceneManager manager = SceneManager.getInstance();
        manager.setPrimaryStage(stage);

        //Registrar las vistas
        manager.addScene("principal", "/es/simonsg/tiendadb/tienda-view.fxml");
        manager.addScene("busqueda", "/es/simonsg/tiendadb/busqueda-view.fxml");

        manager.switchScene("principal");

        stage.setTitle("Gestión de Productos - JPA/Hibernate");
        stage.show();
    }

    @Override
    public void stop() {
        JPAUtil.getInstance().close();
    }

    public static void main(String[] args) {
        launch();
    }
}