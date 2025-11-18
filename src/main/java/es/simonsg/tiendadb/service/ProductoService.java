package es.simonsg.tiendadb.service;

import es.simonsg.tiendadb.model.dao.ProductoDAO;
import es.simonsg.tiendadb.model.entity.Producto;

import java.util.List;

public class ProductoService {

    private final ProductoDAO dao = new ProductoDAO();

    public List<Producto> obtenerProductos() {
        return dao.listarTodos();
    }

    public boolean guardarProducto(Producto p) {
        if (p.getNombre() == null || p.getNombre().isBlank()) return false;
        if (p.getPrecio() < 0 || p.getStock() < 0) return false;
        return dao.save(p);
    }

    public boolean eliminarProducto(Producto p) {
        return dao.delete(p.getId());
    }
}
