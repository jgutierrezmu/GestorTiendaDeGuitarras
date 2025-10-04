import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {

    //VARIABLES GLOBALES ACCESIBLES PARA LOS METODOS
    static ListaProductos listaProductos = new ListaProductos();
    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    //METODO MAIN
    public static void main(String[] args) throws IOException {
        int opcion = 0;

        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(in.readLine());
            }  catch (NumberFormatException e) {
                System.out.println("Tiene que digitar un numero entero");
            }
            switch (opcion) {
                case 1:
                    insertarProductoInicio();
                    break;
                case 2:
                    insertarProductoFinal();
                    break;
                case 3:
                    listaProductos.mostarListaDeProductos();
                    break;
                case 4:
                    actualizarProducto();
                    break;
                case 5:
                    eliminarProducto();
                    break;
                case 6:
                    listaProductos.generarReporteProductos();
                    break;
                case 0:
                    System.out.println("Programa finalizado" + "\nCreado por José Gutiérrez (2025)");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    break;

            }
        } while (opcion != 0);
    }

    //METODO QUE IMPRIME EL MENUO DEL SISTEMA
    public static void mostrarMenu() {
        System.out.println("\nGESTOR DE INVETARIO DE TIENDA DE GUITARRAS");
        System.out.println("1. Insertar producto al inicio");
        System.out.println("2. Insertar producto al final");
        System.out.println("3. Mostrar lista de productos");
        System.out.println("4. Modificar un producto");
        System.out.println("5. Eliminar un producto");
        System.out.println("6. Imprimir reporte de costos");
        System.out.println("0. Salir");
        System.out.print("Digite la opcion que desea: ");
    }

    //METODO PARA INSERTAR PRODUCTO AL INICIO
    public static void insertarProductoInicio() {
        try {

            //VALIDACIONES E INGRESO DE DATOS
            System.out.print("Nombre del producto: ");
            String nombre = in.readLine();
            System.out.print("Marca: ");
            String marca = in.readLine();
            System.out.print("Categoría: ");
            String categoria = in.readLine();
            System.out.print("Precio: $");
            double precio = Double.parseDouble(in.readLine());
            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(in.readLine());
            System.out.print("Notas adicionales: ");
            String notas = in.readLine();
            ArrayList<String> imagenes = new ArrayList<>();
            System.out.print("Cantidad de imágenes: ");
            int numImagenes = Integer.parseInt(in.readLine());
            for (int i = 0; i < numImagenes; i++) {
                System.out.print("Digite la ruta de imagen " + (i + 1) + ": ");
                imagenes.add(in.readLine());
            }

            listaProductos.insertarInicio(nombre, marca, categoria, precio, cantidad, imagenes, notas);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error en la entrada de datos. Intente nuevamente.");
        }
    }

    //METODO PARA INSERTAR PRODUCTO AL INICIO
    public static void insertarProductoFinal() {
        try {
            //VALIDACIONES E INGRESO DE DATOS
            System.out.print("Nombre del producto: ");
            String nombre = in.readLine();
            System.out.print("Marca: ");
            String marca = in.readLine();
            System.out.print("Categoría: ");
            String categoria = in.readLine();
            System.out.print("Precio: $");
            double precio = Double.parseDouble(in.readLine());
            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(in.readLine());
            System.out.print("Notas adicionales: ");
            String notas = in.readLine();
            ArrayList<String> imagenes = new ArrayList<>();
            System.out.print("Cantidad de imágenes: ");
            int numImagenes = Integer.parseInt(in.readLine());

            for (int i = 0; i < numImagenes; i++) {
                System.out.print("Digite la ruta de imagen " + (i + 1) + ": ");
                imagenes.add(in.readLine());
            }

            listaProductos.insertarFinal(nombre, marca, categoria, precio, cantidad, imagenes, notas);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error en la entrada de datos. Intente nuevamente.");
        }
    }

    //METODO PARA ACUTALIZAR UN PRODUCTO SEGUN SU NOMBRE
    public static void actualizarProducto() {
        try {
            System.out.print("Ingrese el nombre del producto a modificar: ");
            String nombreBuscar = in.readLine();

            System.out.print("Nuevo nombre: ");
            String nuevoNombre = in.readLine();

            System.out.print("Nueva marca: ");
            String nuevaMarca = in.readLine();

            System.out.print("Nueva categoría: ");
            String nuevaCategoria = in.readLine();

            System.out.print("Nuevo precio: $");
            double nuevoPrecio = Double.parseDouble(in.readLine());

            System.out.print("Nueva cantidad: ");
            int nuevaCantidad = Integer.parseInt(in.readLine());

            System.out.print("Nuevas notas adicionales: ");
            String nuevasNotas = in.readLine();

            ArrayList<String> nuevasImagenes = new ArrayList<>();
            System.out.print("Cantidad de nuevas imágenes: ");
            int numImagenes = Integer.parseInt(in.readLine());

            for (int i = 0; i < numImagenes; i++) {
                System.out.print("Digite la ruta de imagen " + (i + 1) + ": ");
                nuevasImagenes.add(in.readLine());
            }

            listaProductos.actualizarProductoPorNombre(nombreBuscar, nuevoNombre, nuevaMarca, nuevaCategoria, nuevoPrecio, nuevaCantidad, nuevasImagenes, nuevasNotas);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error en la entrada de datos. Intente nuevamente.");
        }
    }

    //METODO PARA ELIMINAR UN PRODUCTO SEGUN SU NOMBRE
    public static void eliminarProducto() {
        try {
            System.out.print("Ingrese el nombre del producto a eliminar: ");
            String nombre = in.readLine();
            if (listaProductos.eliminarProductoPorNombre(nombre)) {
                System.out.println("Producto eliminado correctamente.");
            } else {
                System.out.println("No se pudo eliminar el producto.");
            }
        } catch (IOException e) {
            System.out.println("Debe respetar al formato de datos ");
        }
    }
}