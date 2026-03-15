/**
 * Interface: Vendible
 * Define el contrato que deben cumplir todos los productos vendibles.
 * Las clases que implementen esta interfaz DEBEN definir estos métodos.
 */
public interface Vendible {

    /**
     * Aplica un descuento al precio del producto.
     * @param porcentaje Porcentaje de descuento (0-100)
     */
    void aplicarDescuento(double porcentaje);

    /**
     * Verifica si el producto está disponible para venta.
     * @return true si hay stock disponible
     */
    boolean estaDisponible();

    /**
     * Retorna una etiqueta de precio formateada.
     * @return String con el precio formateado
     */
    String etiquetaPrecio();
}
