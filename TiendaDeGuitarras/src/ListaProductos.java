import java.util.ArrayList;

//CLASE LISTAPRODUCTOS: ESTA CLASE MODELA LA LISTA ENLAZADA SIMPLE QUE RELACIONAN LOS DIFERENTES PRODUCTOS
public class ListaProductos {

    //ATRIBUTOS
    private Producto primero;

    //CONSTRUCTOR POR DEFECTO
    public ListaProductos() {
        this.primero = null;
    }

    //GETTER
    public Producto getPrimero() {
        return primero;
    }

    //SETTER
    public void setPrimero(Producto primero) {
        this.primero = primero;
    }

    //METODO PARA INSTERTAR PRODUCTO AL INICIO DE LA LISTA ENLAZADA SIMPLE
    public void insertarInicio(String nombreNuevo, String marcaNueva, String categoriaNueva, double precioNuevo, int cantidadNueva, ArrayList<String> nuevasImagenes, String notasAdicionalesNuevas ) {
        Producto productoInsertar = new Producto(nombreNuevo,marcaNueva,categoriaNueva,precioNuevo,cantidadNueva,nuevasImagenes,notasAdicionalesNuevas);
        if (primero == null) {
            setPrimero(productoInsertar);
            return;
        }
        productoInsertar.setSiguiente(primero);
        this.setPrimero(productoInsertar);
        System.out.println("Se agregó el producto al inicio");
    }

    //METODO PARA INSERTAR EL FINAL DE LA LISTA ENLAZADA SIMPLE
    public void insertarFinal(String nombreNuevo, String marcaNueva, String categoriaNueva, double precioNuevo, int cantidadNueva, ArrayList<String> nuevasImagenes, String notasAdicionalesNuevas ) {
        Producto productoInsertar = new Producto(nombreNuevo,marcaNueva,categoriaNueva,precioNuevo,cantidadNueva,nuevasImagenes,notasAdicionalesNuevas);
        if (primero == null) {
            setPrimero(productoInsertar);
            return;
        }
        Producto temporal = primero;
        while (temporal.getSiguiente() != null) {
            temporal = temporal.getSiguiente();
        }
        temporal.setSiguiente(productoInsertar);
        System.out.println("Se agregó el producto al final");
    }

    //METODO PARA MOSTRAR ELEMENTOS QUE HAN SIDO AGREGADOS A LA LISTA
    public void mostarListaDeProductos () {
        if (primero == null) {
            System.out.println("La lista no contiene elementos");
            return;
        }
        Producto temporal = primero;
        while (temporal != null) {
            System.out.println(temporal.toString());
            temporal = temporal.getSiguiente();
        }
    }

    //METODO PARA ELIMINAR UN NODO DE LA LISTA SEGUN UN NOMBRE EN PARTICULAR
    public boolean eliminarProductoPorNombre(String nombreEliminar) {
        if (primero == null) {
            System.out.println("La lista no contiene elementos");
            return false;
        }

        //SE VERIFICA SI EL PRIMER ELEMENTO DE LA LISTA COINCIDE CON EL NOMBRE A ELIMINAR
        if (primero.getNombre().equals(nombreEliminar)) {
            primero = primero.getSiguiente();
            return true;
        }

        //SE REVISAN LOS DEMAS ELEMENTOS DE LA LISTA
        Producto temporal = primero;
        while (temporal.getSiguiente() != null) {
            if (temporal.getSiguiente().getNombre().equals(nombreEliminar)) {
                temporal.setSiguiente(temporal.getSiguiente().getSiguiente());
                return true;
            }
            temporal = temporal.getSiguiente();
        }
        System.out.println("Producto no encontrado");
        return false;
    }

    //MODIFICAR UN PRODUCTO QUE YA SE HAYA INGRESADO
    public boolean actualizarProductoPorNombre(String nombreBuscar, String nuevoNombre, String nuevaMarca, String nuevaCategoria, double nuevoPrecio, int nuevaCantidad, ArrayList<String> nuevasImagenes, String nuevasNotas) {
        if (primero == null) {
            System.out.println("La lista está vacía, no se puede actualizar.");
            return false;
        }
        Producto temporal = primero;
        while (temporal != null) {
            if (temporal.getNombre().equals(nombreBuscar)) {
                temporal.setNombre(nuevoNombre);
                temporal.setMarca(nuevaMarca);
                temporal.setCategoria(nuevaCategoria);
                temporal.setPrecio(nuevoPrecio);
                temporal.setCantidad(nuevaCantidad);
                temporal.setImagenes(nuevasImagenes);
                temporal.setNotasAdicionales(nuevasNotas);
                System.out.println("Producto actualizado con éxito.");
                return true;
            }
            temporal = temporal.getSiguiente();
        }
        System.out.println("No se encontro el producto que estabas buscando");
        return false;
    }

    //METODO PARA IMPRIMR EL REPORTE COMPLETO DEL INVENTARIO
    public void generarReporteProductos() {
        if (primero == null) {
            System.out.println("La lista no contiene elementos, no se puede generar el reporte");
            return;
        }
        Producto temporal = primero;
        double totales = 0;
        while (temporal != null) {
            System.out.println("------------------------------------------------");
            System.out.println("Nombre de producto: " + temporal.getNombre());
            System.out.println("Cantidad: " + temporal.getCantidad());
            System.out.println("Precio: $" + temporal.getPrecio());
            double costosProductosEspecificos = temporal.getCantidad()*temporal.getPrecio();
            System.out.println("Costo de producto especifico: $" + costosProductosEspecificos);
            totales += costosProductosEspecificos;
            temporal = temporal.getSiguiente();
        }
        System.out.println("------------------------------------------------");
        System.out.println("Costo TOTAL de inventario: $" + totales);
    }
}
