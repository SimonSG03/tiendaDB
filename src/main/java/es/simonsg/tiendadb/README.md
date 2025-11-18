El tema elegido es gestionar productos para una tienda de informatica

El usuario puede añadir productos a la base de datos y actualizarlos.

El ObservableList contiene todos los productos cargados de la BD y los muestra en la 
tabla, lo he añadido en la clase controller.

El bindBidirectional conecta los TextField con el producto seleccionado 
en la tabla. Cambias uno, se actualiza el otro. Se usa en la clase Controller.

El metodo que guarda en la base de datos esta en ProductoDAO, insert y update.
Ademas he añadido un boolean que comprueba si el producto tiene id si no se crea el producto.

linear-gradient(to right, #2A7B9B 0%, #57C785 50%, #EDDD53 100%)