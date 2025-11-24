package es.simonsg.tiendadb.controller;

import es.simonsg.tiendadb.model.entity.Producto;
import es.simonsg.tiendadb.service.ProductoService;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.NumberStringConverter;

public class TiendaController {

    @FXML
    private TableColumn<Producto, Number> colId;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Number> colPrecio;

    @FXML
    private TableColumn<Producto, Number> colStock;

    @FXML
    private TableView<Producto> tablaProductos;

    @FXML private TextField txtNombre, txtPrecio, txtStock;

    private final ProductoService service = new ProductoService();
    private ObservableList<Producto> lista;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c -> c.getValue().idProperty());
        colNombre.setCellValueFactory(c -> c.getValue().nombreProperty());
        colPrecio.setCellValueFactory(c -> c.getValue().precioProperty());
        colStock.setCellValueFactory(c -> c.getValue().stockProperty());

        colId.setCellFactory(TextFieldTableCell.forTableColumn( new NumberStringConverter()));
        colNombre.setCellFactory(TextFieldTableCell.forTableColumn());
        colPrecio.setCellFactory(TextFieldTableCell.forTableColumn(new NumberStringConverter()));
        colStock.setCellFactory(TextFieldTableCell.forTableColumn(new NumberStringConverter()));

        tablaProductos.setEditable(true);

        onRecargar();

        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (oldSel != null) {
                txtNombre.textProperty().unbindBidirectional(oldSel.nombreProperty());
                txtPrecio.textProperty().unbindBidirectional(oldSel.precioProperty());
                txtStock.textProperty().unbindBidirectional(oldSel.stockProperty());
            }
            if (newSel != null) {
                txtNombre.textProperty().bindBidirectional(newSel.nombreProperty());
                Bindings.bindBidirectional(txtPrecio.textProperty(), newSel.precioProperty(), new NumberStringConverter());
                Bindings.bindBidirectional(txtStock.textProperty(), newSel.stockProperty(), new NumberStringConverter());
            }
        });
    }


    @FXML
    public void onGuardar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            seleccionado = new Producto(
                    0,
                    txtNombre.getText(),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtStock.getText())
            );
        }

        if (service.guardarProducto(seleccionado)) {
            new Alert(Alert.AlertType.INFORMATION, "Producto guardado correctamente").show();
            onRecargar();
        } else {
            new Alert(Alert.AlertType.ERROR, "Error al guardar el producto").show();
        }
    }


    @FXML
    public void onRecargar() {
        lista = FXCollections.observableArrayList(service.obtenerProductos());
        tablaProductos.setItems(lista);
    }

    @FXML
    public void onIrBusqueda() {
        SceneManager.getInstance().switchScene("busqueda");
    }

    @FXML
    private void onEliminar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            System.out.println("No hay producto seleccionado");
            mostrarError("Error", "Selecciona un producto para eliminar");
            return;
        }

        // Confirmación
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar producto?");
        confirmacion.setContentText("¿Estás seguro de eliminar: " + seleccionado.getNombre() + "?");

        if (confirmacion.showAndWait().get() == ButtonType.OK) {
            boolean exito = service.eliminarProducto(seleccionado.getId());
            if (exito) {
                System.out.println("✓ Producto eliminado");
                mostrarInfo("Éxito", "Producto eliminado correctamente");
                onRecargar();
                limpiar();

            } else {
                System.err.println("✗ No se pudo eliminar");
                mostrarError("Error", "No se pudo eliminar el producto");
            }
        } else {
            System.out.println("Eliminación cancelada");
        }
    }

    private void mostrarError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void mostrarInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void limpiar() {
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();

        tablaProductos.getSelectionModel().clearSelection();
        txtNombre.requestFocus();
    }
}