# Gestión de Inventario Informático (JavaFX + Hibernate/JPA)

Esta aplicación de escritorio en **JavaFX** gestiona el inventario de una tienda de productos informáticos (monitores, ratones, teclados, etc.). El acceso a datos se realiza utilizando el estándar **JPA** con **Hibernate** como motor de persistencia, siguiendo una arquitectura de tres capas.

---

## 1. Tema Elegido y Descripción

### Tema Elegido (Qué gestiona tu app)
Gestión del **Inventario de Productos Informáticos** (Hardware y Periféricos). La entidad principal `Producto` solo gestiona los atributos: **ID, Nombre, Precio, y Stock**.

### Descripción Breve (Qué hace el usuario)
El usuario puede **visualizar** la lista completa de productos disponibles. La aplicación le permite realizar las operaciones **CRUD** básicas: **crear** nuevos productos, **modificar** el nombre, precio o stock de un producto existente y **eliminar** productos del inventario. Todas las operaciones de datos son gestionadas mediante la capa ORM.

---

## 2. Puntos Clave de Implementación

### Dónde usas `ObservableList`
Se utiliza un `ObservableList<Producto>` en el **`MainController`** para contener y gestionar la colección de productos que se muestra en el componente **`TableView`** de la vista principal. Esto asegura que la interfaz se **actualice automáticamente** (reactividad) al añadir, modificar o eliminar productos de la lista.

### Dónde usas `bindBidirectional`
Se utiliza la función `bindBidirectional()` en el **`EditProductController`** (el controlador de la ventana de creación/edición) para establecer una **vinculación bidireccional** entre los campos de entrada de texto (`TextFields`) de la interfaz y las propiedades JavaFX del objeto `Producto` (o de un *ViewModel* asociado al producto).

**Uso:**
Este *binding* se aplica a los campos de texto (`nombre`, `precio`, `stock`), permitiendo que cualquier cambio en la interfaz se propague instantáneamente al objeto subyacente y viceversa. Esto simplifica la carga de datos y la recolección de los cambios antes de persistirlos.

### Qué método guarda los cambios en BD
El método que guarda los cambios de forma definitiva en la base de datos es:

1.  **En la Capa `service`**: **`ProductoService.saveOrUpdate(Producto producto)`**
    * Este método es el encargado de iniciar y gestionar la **transacción** de la base de datos (BD).
    * Llama al método de persistencia del DAO (ej. `productoDAO.merge(producto)`).
    * Ejecuta el **`commit()`** de la transacción si la operación es exitosa y un **`rollback()`** en caso de excepción.

2.  **En la Capa `dao` (JPA/Hibernate)**: **`ProductoDAO.merge(Producto producto)`**
    * El método `merge()` de JPA, implementado por Hibernate, es el que asocia la entidad (objeto) con la sesión de persistencia y ejecuta la sentencia `INSERT` (si el producto es nuevo) o `UPDATE` (si es existente) en la BD.