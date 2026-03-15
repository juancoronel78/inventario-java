/**
 * Clase Derivada: Electronico
 * Extiende Producto con atributos específicos de productos electrónicos.
 */
public class Electronico extends Producto {

    private String marca;
    private int    garantiaMeses;
    private String voltaje;

    public Electronico(int id, String nombre, double precio, int stock,
                       String marca, int garantiaMeses, String voltaje) {
        super(id, nombre, precio, stock, "Electronico");
        this.marca          = marca;
        this.garantiaMeses  = garantiaMeses;
        this.voltaje        = voltaje;
    }

    public String getMarca()         { return marca; }
    public int    getGarantiaMeses() { return garantiaMeses; }
    public String getVoltaje()       { return voltaje; }

    @Override
    public String getTipo() { return "Electronico"; }

    /**
     * Implementación del método abstracto mostrarDetalle().
     * Muestra información específica de electrónicos.
     */
    @Override
    public void mostrarDetalle() {
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║  PRODUCTO ELECTRONICO                ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("  ID          : " + id);
        System.out.println("  Nombre      : " + nombre);
        System.out.println("  Marca       : " + marca);
        System.out.println("  Precio      : " + etiquetaPrecio());
        System.out.println("  Stock       : " + stock + " unidades");
        System.out.println("  Garantia    : " + garantiaMeses + " meses");
        System.out.println("  Voltaje     : " + voltaje);
        System.out.println("  Disponible  : " + (estaDisponible() ? "Si" : "No"));
        System.out.println("  ----------------------------------------");
    }
}
