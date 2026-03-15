import java.util.Scanner;

/**
 * Clase: Main — Programa Principal
 * Sistema de Gestión de Inventarios con menú interactivo.
 * Demuestra polimorfismo, clases abstractas e interfaces.
 * Actividad Formativa 4
 */
public class Main {

    static Scanner scanner   = new Scanner(System.in);
    static Inventario inventario = new Inventario();

    public static void main(String[] args) {

        // ── Cargar productos de ejemplo al iniciar ──
        cargarDatosEjemplo();

        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("  Selecciona una opcion: ");
            System.out.println();

            switch (opcion) {
                case 1  -> inventario.mostrarTodos();
                case 2  -> verDetalle();
                case 3  -> agregarProducto();
                case 4  -> aplicarDescuento();
                case 5  -> actualizarStock();
                case 6  -> inventario.mostrarDisponibles();
                case 7  -> inventario.mostrarAgotados();
                case 8  -> filtrarPorTipo();
                case 0  -> System.out.println("  Cerrando el sistema. Hasta luego!");
                default -> System.out.println("  Opcion no valida. Intenta de nuevo.");
            }
            System.out.println();
        }
        scanner.close();
    }

    // ────────────────────────────────────────
    //  MENÚ PRINCIPAL
    // ────────────────────────────────────────
    static void mostrarMenu() {
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║   SISTEMA DE GESTION DE INVENTARIOS  ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.println("  ║  1. Ver todos los productos           ║");
        System.out.println("  ║  2. Ver detalle de un producto        ║");
        System.out.println("  ║  3. Agregar nuevo producto            ║");
        System.out.println("  ║  4. Aplicar descuento                 ║");
        System.out.println("  ║  5. Actualizar stock                  ║");
        System.out.println("  ║  6. Ver productos disponibles         ║");
        System.out.println("  ║  7. Ver productos agotados            ║");
        System.out.println("  ║  8. Filtrar por tipo                  ║");
        System.out.println("  ║  0. Salir                             ║");
        System.out.println("  ╚══════════════════════════════════════╝");
    }

    // ────────────────────────────────────────
    //  OPCIÓN 2 — VER DETALLE
    // ────────────────────────────────────────
    static void verDetalle() {
        int id = leerEntero("  Ingresa el ID del producto: ");
        inventario.mostrarDetalle(id);
    }

    // ────────────────────────────────────────
    //  OPCIÓN 3 — AGREGAR PRODUCTO
    // ────────────────────────────────────────
    static void agregarProducto() {
        System.out.println("  Tipo de producto:");
        System.out.println("  1. Electronico");
        System.out.println("  2. Alimento");
        System.out.println("  3. Ropa");
        int tipo = leerEntero("  Selecciona el tipo: ");

        int    id     = inventario.getSiguienteId();
        System.out.print("  Nombre    : "); String nombre = scanner.nextLine().trim();
        double precio = leerDouble("  Precio    : ");
        int    stock  = leerEntero("  Stock     : ");

        switch (tipo) {
            case 1 -> {
                System.out.print("  Marca     : "); String marca = scanner.nextLine().trim();
                int garantia = leerEntero("  Garantia (meses): ");
                System.out.print("  Voltaje   : "); String voltaje = scanner.nextLine().trim();
                inventario.agregar(new Electronico(id, nombre, precio, stock, marca, garantia, voltaje));
            }
            case 2 -> {
                System.out.print("  Caducidad : "); String cad = scanner.nextLine().trim();
                int ref = leerEntero("  Refrigeracion (1=Si, 0=No): ");
                System.out.print("  Unidad    : "); String unidad = scanner.nextLine().trim();
                inventario.agregar(new Alimento(id, nombre, precio, stock, cad, ref == 1, unidad));
            }
            case 3 -> {
                System.out.print("  Talla     : "); String talla = scanner.nextLine().trim();
                System.out.print("  Material  : "); String material = scanner.nextLine().trim();
                System.out.print("  Color     : "); String color = scanner.nextLine().trim();
                inventario.agregar(new Ropa(id, nombre, precio, stock, talla, material, color));
            }
            default -> System.out.println("  Tipo no valido.");
        }
    }

    // ────────────────────────────────────────
    //  OPCIÓN 4 — APLICAR DESCUENTO
    // ────────────────────────────────────────
    static void aplicarDescuento() {
        int    id         = leerEntero("  ID del producto  : ");
        double porcentaje = leerDouble("  Descuento (%)    : ");
        inventario.aplicarDescuento(id, porcentaje);
    }

    // ────────────────────────────────────────
    //  OPCIÓN 5 — ACTUALIZAR STOCK
    // ────────────────────────────────────────
    static void actualizarStock() {
        int id       = leerEntero("  ID del producto : ");
        int cantidad = leerEntero("  Cantidad a agregar: ");
        inventario.agregarStock(id, cantidad);
    }

    // ────────────────────────────────────────
    //  OPCIÓN 8 — FILTRAR POR TIPO
    // ────────────────────────────────────────
    static void filtrarPorTipo() {
        System.out.println("  Tipos: Electronico / Alimento / Ropa");
        System.out.print("  Ingresa el tipo: ");
        String tipo = scanner.nextLine().trim();
        inventario.mostrarPorTipo(tipo);
    }

    // ────────────────────────────────────────
    //  DATOS DE EJEMPLO
    // ────────────────────────────────────────
    static void cargarDatosEjemplo() {
        inventario.agregar(new Electronico(inventario.getSiguienteId(),
            "Laptop Dell", 12500.00, 5, "Dell", 24, "110V"));
        inventario.agregar(new Electronico(inventario.getSiguienteId(),
            "Smartphone Samsung", 8999.00, 10, "Samsung", 12, "110V"));
        inventario.agregar(new Alimento(inventario.getSiguienteId(),
            "Leche Lala 1L", 28.50, 50, "01/06/2026", true, "litro"));
        inventario.agregar(new Alimento(inventario.getSiguienteId(),
            "Arroz 1kg", 22.00, 0, "01/12/2026", false, "kg"));
        inventario.agregar(new Ropa(inventario.getSiguienteId(),
            "Playera Polo", 350.00, 20, "M", "Algodon", "Azul marino"));
        inventario.agregar(new Ropa(inventario.getSiguienteId(),
            "Jeans Skinny", 650.00, 8, "32", "Mezclilla", "Negro"));
        System.out.println();
    }

    // ────────────────────────────────────────
    //  UTILIDADES DE LECTURA
    // ────────────────────────────────────────
    static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  Por favor ingresa un numero entero valido.");
            }
        }
    }

    static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  Por favor ingresa un numero valido.");
            }
        }
    }
}
