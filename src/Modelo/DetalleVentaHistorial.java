
package Modelo;

import java.math.BigDecimal;

public class DetalleVentaHistorial {

    private String codigo;
    private String nombre;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal importe;

    public DetalleVentaHistorial(String codigo, String nombre,
            int cantidad, BigDecimal precioUnitario, BigDecimal importe) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.importe = importe;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public BigDecimal getImporte() {
        return importe;
    }
}
