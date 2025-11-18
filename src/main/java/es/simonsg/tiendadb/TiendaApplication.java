package es.simonsg.tiendadb;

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
        FXMLLoader fxmlLoader = new FXMLLoader(TiendaApplication.class.getResource("tienda-view.fxml"));
        stage.setScene(new Scene(fxmlLoader.load(), 981, 576));
        stage.setTitle("Gestion de productos");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}