package es.simonsg.tiendadb.controller;

import es.simonsg.tiendadb.model.entity.Producto;
import es.simonsg.tiendadb.service.ProductoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class BusquedaController {
    @FXML
    private TextField txtBusqueda;
    @FXML private TableView<Producto> tablaResultados;
    @FXML private TableColumn<Producto, Number> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Number> colPrecio;
    @FXML private TableColumn<Producto, Number> colStock;

    private final ProductoService service = new ProductoService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c -> c.getValue().idProperty());
        colNombre.setCellValueFactory(c -> c.getValue().nombreProperty());
        colPrecio.setCellValueFactory(c -> c.getValue().precioProperty());
        colStock.setCellValueFactory(c -> c.getValue().stockProperty());
    }

    @FXML
    public void onBuscar() {
        String termino = txtBusqueda.getText();
        var resultados = service.buscarPorNombre(termino);
        tablaResultados.setItems(FXCollections.observableArrayList(resultados));
    }

    @FXML
    public void onVolver() {
        SceneManager.getInstance().switchScene("principal");
    }
}
