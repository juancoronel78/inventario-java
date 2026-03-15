/**
 * Clase Abstracta: Producto
 * Define los atributos y métodos comunes a todos los productos del inventario.
 * No puede instanciarse directamente — las subclases deben implementar
 * los métodos abstractos.
 */
public abstract class Producto implements Vendible {

    // ── Atributos comunes a todos los productos ──
    protected int    id;
    protected String nombre;
    protected double precio;
    protected int    stock;
    protected String categoria;

    // ────────────────────────────────────────
    //  CONSTRUCTOR
    // ────────────────────────────────────────
    public Producto(int id, String nombre, double precio, int stock, String categoria) {
        this.id        = id;
        this.nombre    = nombre;
        this.precio    = precio;
        this.stock     = stock;
        this.categoria = categoria;
    }

    // ── Getters ──
    public int    getId()        { return id; }
    public String getNombre()    { return nombre; }
    public double getPrecio()    { return precio; }
    public int    getStock()     { return stock; }
    public String getCategoria() { return categoria; }

    // ── Setters ──
    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock)      { this.stock  = stock; }

    // ────────────────────────────────────────
    //  MÉTODOS ABSTRACTOS
    //  Cada subclase DEBE implementar estos métodos
    // ────────────────────────────────────────

    /**
     * Muestra la información detallada del producto.
     * Cada subclase la implementa a su manera (polimorfismo).
     */
    public abstract void mostrarDetalle();

    /**
     * Retorna el tipo de producto como texto.
     */
    public abstract String getTipo();

    // ────────────────────────────────────────
    //  MÉTODOS CONCRETOS (heredados por todas las subclases)
    // ────────────────────────────────────────

    /** Implementación de Vendible: aplica descuento al precio */
    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            System.out.println("  Error: el porcentaje debe estar entre 0 y 100.");
            return;
        }
        double descuento = this.precio * (porcentaje / 100);
        this.precio -= descuento;
        System.out.printf("  Descuento del %.0f%% aplicado. Nuevo precio: $%.2f%n",
                          porcentaje, this.precio);
    }

    /** Implementación de Vendible: verifica disponibilidad */
    @Override
    public boolean estaDisponible() {
        return this.stock > 0;
    }

    /** Implementación de Vendible: etiqueta de precio */
    @Override
    public String etiquetaPrecio() {
        return String.format("$%.2f", this.precio);
    }

    /** Agrega unidades al stock */
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            System.out.println("  Stock actualizado: " + this.stock + " unidades.");
        }
    }

    /** Muestra un resumen breve del producto */
    public void mostrarResumen() {
        System.out.printf("  [%d] %-20s | %s | %8s | Stock: %d | %s%n",
            id, nombre, getTipo(), etiquetaPrecio(), stock,
            estaDisponible() ? "Disponible" : "Agotado");
    }
}
