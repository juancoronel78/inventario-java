import java.util.ArrayList;
import java.util.List;

/**
 * Clase: Inventario
 * Administra la colección de productos usando polimorfismo.
 * Trabaja con referencias de tipo Producto, pero en tiempo de ejecución
 * cada objeto se comporta según su tipo real (Electronico, Alimento, Ropa).
 */
public class Inventario {

    private List<Producto> productos;
    private int            contadorId;

    public Inventario() {
        this.productos  = new ArrayList<>();
        this.contadorId = 1;
    }

    /** Agrega un producto al inventario */
    public void agregar(Producto p) {
        productos.add(p);
        System.out.println("  Producto agregado: " + p.getNombre());
    }

    /**
     * Muestra todos los productos — POLIMORFISMO:
     * el mismo método mostrarResumen() se comporta diferente
     * según el tipo real de cada objeto.
     */
    public void mostrarTodos() {
        if (productos.isEmpty()) {
            System.out.println("  El inventario esta vacio.");
            return;
        }
        System.out.println("  ID   Nombre               Tipo        Precio     Stock   Estado");
        System.out.println("  ----------------------------------------------------------------");
        for (Producto p : productos) {
            p.mostrarResumen(); // Polimorfismo en acción
        }
        System.out.println("  ----------------------------------------------------------------");
        System.out.println("  Total de productos: " + productos.size());
    }

    /** Muestra el detalle completo de un producto por ID */
    public void mostrarDetalle(int id) {
        Producto p = buscarPorId(id);
        if (p != null) {
            p.mostrarDetalle(); // Polimorfismo: cada subclase tiene su propio detalle
        } else {
            System.out.println("  Producto con ID " + id + " no encontrado.");
        }
    }

    /** Aplica descuento a un producto por ID */
    public void aplicarDescuento(int id, double porcentaje) {
        Producto p = buscarPorId(id);
        if (p != null) {
            p.aplicarDescuento(porcentaje);
        } else {
            System.out.println("  Producto no encontrado.");
        }
    }

    /** Agrega stock a un producto por ID */
    public void agregarStock(int id, int cantidad) {
        Producto p = buscarPorId(id);
        if (p != null) {
            p.agregarStock(cantidad);
        } else {
            System.out.println("  Producto no encontrado.");
        }
    }

    /** Muestra solo los productos disponibles */
    public void mostrarDisponibles() {
        System.out.println("  Productos disponibles:");
        boolean hayDisponibles = false;
        for (Producto p : productos) {
            if (p.estaDisponible()) {
                p.mostrarResumen();
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) System.out.println("  No hay productos disponibles.");
    }

    /** Muestra productos agotados */
    public void mostrarAgotados() {
        System.out.println("  Productos agotados:");
        boolean hayAgotados = false;
        for (Producto p : productos) {
            if (!p.estaDisponible()) {
                p.mostrarResumen();
                hayAgotados = true;
            }
        }
        if (!hayAgotados) System.out.println("  No hay productos agotados.");
    }

    /** Busca un producto por ID */
    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    /** Muestra productos filtrados por tipo */
    public void mostrarPorTipo(String tipo) {
        System.out.println("  Productos de tipo: " + tipo);
        boolean encontrado = false;
        for (Producto p : productos) {
            if (p.getTipo().trim().equalsIgnoreCase(tipo)) {
                p.mostrarResumen();
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("  No hay productos de ese tipo.");
    }

    public int getTotalProductos() { return productos.size(); }

    public int getSiguienteId() { return contadorId++; }
}
