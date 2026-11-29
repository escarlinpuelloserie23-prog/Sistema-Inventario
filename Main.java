import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Crear el inventario
        Inventario inventario = new Inventario();

        // Crear varios productos
        Producto producto1 = new Producto("001", "Laptop", 35000);
        Producto producto2 = new Producto("002", "Teclado", 1500);
        Producto producto3 = new Producto("003", "Mouse", 800);

        // Agregar productos al inventario
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        inventario.agregarProducto(producto3);

        // Mostrar todos los productos
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        inventario.mostrarProductos();

        // Buscar un producto por su código
        System.out.print("Ingrese el código del producto que desea buscar: ");
        String codigo = entrada.nextLine();

        Producto encontrado = inventario.buscarProducto(codigo);

        if (encontrado != null) {
            System.out.println("\nProducto encontrado:");
            encontrado.mostrarDatos();
        } else {
            System.out.println("\nError: el producto no existe.");
        }

        // Probar el contenedor genérico
        Contenedor<Producto> contenedor = new Contenedor<>();

        contenedor.guardar(producto1);

        System.out.println("\n--- PRUEBA DEL CONTENEDOR ---");
        contenedor.recuperar().mostrarDatos();

        // Manejo de errores con try y catch
        System.out.print("\nIngrese un precio para probar: ");
        String precioTexto = entrada.nextLine();

        try {
            double precio = Double.parseDouble(precioTexto);
            System.out.println("Precio ingresado correctamente: " + precio);
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un precio numérico.");
        }

        entrada.close();
    }
}
