package es.simonsg.tiendadb.service;

import es.simonsg.tiendadb.model.dao.ProductoDAO;
import es.simonsg.tiendadb.model.entity.Producto;

import java.util.List;

public class ProductoService {
    private final ProductoDAO dao = new ProductoDAO();

    public List<Producto> obtenerProductos() {
        return dao.listarTodos();
    }

    public List<Producto> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return obtenerProductos();
        }
        return dao.buscarPorNombre(nombre);
    }

    public List<Producto> obtenerStockBajo(int umbral) {
        return dao.stockBajo(umbral);
    }

    public Producto obtenerPorId(int id) {
        return dao.find(id);
    }

    //Validaciones y logica de negocio
    public boolean guardarProducto(Producto p) {
        if (p.getNombre() == null || p.getNombre().isEmpty()) {
            return false;
        }
        if (p.getPrecio() < 0 || p.getStock() < 0) {
            return false;
        }

        // Si tiene ID, actualizar, si no, crear
        if (p.getId() > 0) {
            return dao.merge(p);
        } else {
            return dao.persist(p);
        }
    }

    public boolean eliminarProducto(int id) {
        return dao.delete(id);
    }

    public boolean actualizarProducto(Producto p) {
        if (p.getId() <= 0) {
            return false;
        }
        return dao.merge(p);
    }
}
