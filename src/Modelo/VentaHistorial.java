
package Modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class VentaHistorial {

    private int idVenta;
    private String numeroVenta;
    private LocalDateTime fecha;
    private String cliente;
    private String dni;
    private String medioPago;
    private BigDecimal subtotal;
    private BigDecimal descuento;
    private BigDecimal total;

    public VentaHistorial(int idVenta, String numeroVenta,
            LocalDateTime fecha, String cliente, String dni,
            String medioPago, BigDecimal subtotal,
            BigDecimal descuento, BigDecimal total) {

        this.idVenta = idVenta;
        this.numeroVenta = numeroVenta;
        this.fecha = fecha;
        this.cliente = cliente;
        this.dni = dni;
        this.medioPago = medioPago;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.total = total;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public String getNumeroVenta() {
        return numeroVenta;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDni() {
        return dni;
    }

    public String getMedioPago() {
        return medioPago;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
