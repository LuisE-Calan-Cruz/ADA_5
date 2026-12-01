/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/**
 *
 * @author luisc
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando un descuento
     * y, opcionalmente, un descuento adicional del 5 % para clientes frecuentes.
     *
     * @param precioBase            precio original del producto (debe ser ≥ 0)
     * @param porcentajeDescuento   porcentaje de descuento a aplicar (debe ser ≥ 0)
     * @param esClienteFrecuente    {@code true} si el cliente es frecuente y recibe
     *                              un 5 % adicional de descuento sobre el precio ya rebajado
     * @return el precio final después de aplicar los descuentos
     * @throws IllegalArgumentException si {@code precioBase} o {@code porcentajeDescuento} son negativos
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        
        if(porcentajeDescuento < 0){
            throw new IllegalArgumentException("El descuento no puede ser negativo");
        }
        
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Verifica si hay stock suficiente para satisfacer una cantidad solicitada.
     * Se considera suficiente cuando el stock actual es mayor o igual a la cantidad pedida.
     *
     * @param stockActual         cantidad de unidades disponibles en inventario
     * @param cantidadSolicitada  cantidad de unidades que se desean retirar
     * @return {@code true} si hay stock suficiente (incluyendo el caso exacto),
     *         {@code false} en caso contrario o si los parámetros no son válidos
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }
    
    /**
     * Genera un código de lote a partir de una categoría y un número de lote.
     * El formato resultante es {@code CATEGORIA-NUMERO} (categoría en mayúsculas).
     *
     * @param categoria  nombre de la categoría del producto (no puede ser nulo ni vacío)
     * @param numero     número identificador del lote (debe ser mayor que cero)
     * @return el código de lote generado, o {@code null} si la categoría es nula o en blanco
     * @throws IllegalArgumentException si {@code numero} es menor o igual a cero
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }
        
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
