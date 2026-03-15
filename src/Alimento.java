/**
 * Clase Derivada: Alimento
 * Extiende Producto con atributos específicos de productos alimenticios.
 */
public class Alimento extends Producto {

    private String fechaCaducidad;
    private boolean refrigeracion;
    private String unidadMedida;

    public Alimento(int id, String nombre, double precio, int stock,
                    String fechaCaducidad, boolean refrigeracion, String unidadMedida) {
        super(id, nombre, precio, stock, "Alimento");
        this.fechaCaducidad = fechaCaducidad;
        this.refrigeracion  = refrigeracion;
        this.unidadMedida   = unidadMedida;
    }

    public String  getFechaCaducidad() { return fechaCaducidad; }
    public boolean requiereRefrigeracion() { return refrigeracion; }
    public String  getUnidadMedida()   { return unidadMedida; }

    @Override
    public String getTipo() { return "Alimento  "; }

    /**
     * Implementación del método abstracto mostrarDetalle().
     * Muestra información específica de alimentos.
     */
    @Override
    public void mostrarDetalle() {
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║  PRODUCTO ALIMENTO                   ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("  ID            : " + id);
        System.out.println("  Nombre        : " + nombre);
        System.out.println("  Precio        : " + etiquetaPrecio() + " / " + unidadMedida);
        System.out.println("  Stock         : " + stock + " " + unidadMedida);
        System.out.println("  Caducidad     : " + fechaCaducidad);
        System.out.println("  Refrigeracion : " + (refrigeracion ? "Requerida" : "No requerida"));
        System.out.println("  Disponible    : " + (estaDisponible() ? "Si" : "No"));
        System.out.println("  ----------------------------------------");
    }
}
