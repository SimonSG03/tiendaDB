package es.simonsg.tiendadb.model.entity;

import javafx.beans.property.*;
import javax.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nombre", length = 50)
    private String nombre;

    @Column(name = "precio", precision = 10, scale = 2)
    private double precio;

    @Column(name = "stock")
    private int stock;

    @Transient
    private IntegerProperty idProperty;
    @Transient
    private StringProperty nombreProperty;
    @Transient
    private DoubleProperty precioProperty;
    @Transient
    private IntegerProperty stockProperty;

    // Contructor vacio requerido por JPA
    public Producto() {
        this(0,"",0.0,0);
    }

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public void setId(int id) {
        this.id = id;
        if (idProperty != null) idProperty.set(id);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        this.nombre = nombre;
        if (nombreProperty != null) nombreProperty.set(nombre);
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        this.precio = precio;
        if (precioProperty != null) precioProperty.set(precio);
    }

    public int getStock() { return stock; }
    public void setStock(int stock) {
        this.stock = stock;
        if (stockProperty != null) stockProperty.set(stock);
    }

    public IntegerProperty idProperty() {
        if (idProperty == null) {
            idProperty = new SimpleIntegerProperty(id);
        }
        return idProperty;
    }

    public StringProperty nombreProperty() {
        if (nombreProperty == null) {
            nombreProperty = new SimpleStringProperty(nombre);
        }
        return nombreProperty;
    }

    public DoubleProperty precioProperty() {
        if (precioProperty == null) {
            precioProperty = new SimpleDoubleProperty(precio);
        }
        return precioProperty;
    }

    public IntegerProperty stockProperty() {
        if (stockProperty == null) {
            stockProperty = new SimpleIntegerProperty(stock);
        }
        return stockProperty;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}

