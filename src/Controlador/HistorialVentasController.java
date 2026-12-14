
package Controlador;

import Modelo.VentaHistorial;
import Modelo.VentasDAO;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import Modelo.DetalleVentaHistorial;

public class HistorialVentasController {

    private final VentasDAO ventasDAO;

    public HistorialVentasController() {
        this.ventasDAO = new VentasDAO();
    }

    public List<VentaHistorial> buscarVentas(
            String numeroVenta,
            String cliente,
            String dni,
            LocalDate fechaDesde,
            LocalDate fechaHasta) throws SQLException {

        return ventasDAO.listarHistorialVentas(
            numeroVenta,
            cliente,
            dni,
            fechaDesde,
            fechaHasta
        );
    }
    
    public List<DetalleVentaHistorial> obtenerDetalles(int idVenta)
        throws SQLException {
    return ventasDAO.obtenerDetallesVenta(idVenta);
}
}
