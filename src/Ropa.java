/**
 * Clase Derivada: Ropa
 * Extiende Producto con atributos específicos de prendas de vestir.
 */
public class Ropa extends Producto {

    private String talla;
    private String material;
    private String color;

    public Ropa(int id, String nombre, double precio, int stock,
                String talla, String material, String color) {
        super(id, nombre, precio, stock, "Ropa");
        this.talla    = talla;
        this.material = material;
        this.color    = color;
    }

    public String getTalla()    { return talla; }
    public String getMaterial() { return material; }
    public String getColor()    { return color; }

    @Override
    public String getTipo() { return "Ropa      "; }

    /**
     * Implementación del método abstracto mostrarDetalle().
     * Muestra información específica de prendas de vestir.
     */
    @Override
    public void mostrarDetalle() {
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║  PRODUCTO ROPA                       ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("  ID         : " + id);
        System.out.println("  Nombre     : " + nombre);
        System.out.println("  Precio     : " + etiquetaPrecio());
        System.out.println("  Stock      : " + stock + " unidades");
        System.out.println("  Talla      : " + talla);
        System.out.println("  Material   : " + material);
        System.out.println("  Color      : " + color);
        System.out.println("  Disponible : " + (estaDisponible() ? "Si" : "No"));
        System.out.println("  ----------------------------------------");
    }
}
