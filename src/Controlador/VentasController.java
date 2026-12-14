
package Controlador;

import Modelo.Cliente;
import Modelo.ClienteDAO;
import Modelo.Producto;
import Modelo.ProductoDAO;
import Modelo.Ventas;
import Modelo.DetalleVentas;
import Modelo.VentasDAO;
import Modelo.EstrategiaPago;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class VentasController {

    private final VentasDAO ventasDAO;
    private final ClienteDAO clienteDAO;
    private final ProductoDAO productoDAO;

    private Ventas ventaActual;
    private EstrategiaPago estrategiaPago;

    public VentasController() {
        this.clienteDAO = new ClienteDAO();
        this.productoDAO = new ProductoDAO();
        this.ventasDAO = new VentasDAO();
    }

    public String obtenerSiguienteNumeroVenta() throws SQLException {
        return ventasDAO.obtenerSiguienteNumeroVenta();
    }

    public List<Cliente> listarClientesParaVentas() throws SQLException {
        return clienteDAO.listarParaVentas();
    }

    public List<Producto> listarProductosParaVentas() throws SQLException {
        return productoDAO.listarParaVentas();
    }

    public void iniciarVenta(String numeroVenta, Cliente cliente) {

        if (numeroVenta == null || numeroVenta.isBlank()) {
            throw new IllegalArgumentException(
                "Ingrese el número de venta."
            );
        }

        if (cliente == null) {
            throw new IllegalArgumentException(
                "Seleccione un cliente."
            );
        }

        ventaActual = new Ventas(
            numeroVenta.trim(),
            cliente,
            LocalDateTime.now()
        );

        estrategiaPago = null;
    }

    public void agregarDetalle(Producto producto, int cantidad) {

        if (ventaActual == null) {
            throw new IllegalStateException(
                "Primero debe iniciar una venta."
            );
        }

        if (producto == null) {
            throw new IllegalArgumentException(
                "Seleccione un producto."
            );
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero."
            );
        }

        int cantidadAcumulada = 0;

        for (DetalleVentas detalle : ventaActual.getDetalles()) {

            if (detalle.getProducto().getCodigo()
                    .equals(producto.getCodigo())) {

                cantidadAcumulada += detalle.getCantidad();
            }
        }

        if (cantidad + cantidadAcumulada > producto.getStock()) {
            throw new IllegalArgumentException(
                "Stock insuficiente. Disponible: "
                + (producto.getStock() - cantidadAcumulada)
            );
        }

        DetalleVentas detalle = new DetalleVentas(
            producto,
            cantidad,
            producto.getPrecio()
        );

        ventaActual.agregarDetalle(detalle);
    }

    public void eliminarDetalle(int indice) {

        if (ventaActual == null) {
            throw new IllegalStateException(
                "No hay una venta en preparación."
            );
        }

        if (indice < 0 || indice >= ventaActual.getDetalles().size()) {
            throw new IllegalArgumentException(
                "Seleccione un detalle válido."
            );
        }

        ventaActual.eliminarDetalle(indice);
    }

    public void seleccionarMetodoPago(EstrategiaPago estrategia) {

        if (estrategia == null) {
            throw new IllegalArgumentException(
                "Seleccione un método de pago válido."
            );
        }

        estrategiaPago = estrategia;
    }

    public String procesarPago() {

        if (ventaActual == null || ventaActual.getDetalles().isEmpty()) {
            throw new IllegalStateException(
                "Agregue productos antes de procesar el pago."
            );
        }

        if (estrategiaPago == null) {
            throw new IllegalStateException(
                "Seleccione un método de pago."
            );
        }

        return estrategiaPago.procesarPago(
            ventaActual.calcularTotal()
        );
    }

    public String obtenerMetodoPago() {

        if (estrategiaPago == null) {
            return null;
        }

        return estrategiaPago.obtenerNombre();
    }

    // Registrar la venta completa
    public String registrarVenta() throws SQLException {

        if (ventaActual == null || ventaActual.getDetalles().isEmpty()) {
            throw new IllegalStateException(
                "Agregue productos antes de confirmar la venta."
            );
        }

        if (estrategiaPago == null) {
            throw new IllegalStateException(
                "Seleccione un método de pago."
            );
        }

        String resultadoPago = procesarPago();
        String medioPago = obtenerMetodoPago();

        ventasDAO.registrar(ventaActual, medioPago);

        // Limpiar la venta solamente si el registro fue exitoso
        cancelarVenta();

        return resultadoPago;
    }

    public void cancelarVenta() {
        ventaActual = null;
        estrategiaPago = null;
    }

    public double obtenerSubtotal() {
        return ventaActual.calcularSubTotal();
    }

    public double obtenerDescuento() {
        return ventaActual.calcularDescuento();
    }

    public double obtenerTotal() {
        return ventaActual.calcularTotal();
    }

    public Ventas getVentaActual() {
        return ventaActual;
    }
}
