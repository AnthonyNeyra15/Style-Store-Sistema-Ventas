
package Modelo;

import Conexion.ConexionBD;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VentasDAO {

    public String obtenerSiguienteNumeroVenta() throws SQLException {

        String sql = "SELECT COALESCE(MAX(IDVenta), 0) + 1 AS Siguiente "
                   + "FROM VENTA";

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            if (rs.next()) {
                int siguiente = rs.getInt("Siguiente");
                return String.format("VN-%03d", siguiente);
            }
        }

        throw new SQLException("No se pudo generar el número de venta.");
    }

    public void registrar(Ventas venta, String medioPago)
            throws SQLException {

        if (venta == null) {
            throw new IllegalArgumentException(
                "No existe una venta para registrar."
            );
        }

        if (venta.getCliente() == null) {
            throw new IllegalArgumentException(
                "La venta debe tener un cliente."
            );
        }

        if (venta.getDetalles().isEmpty()) {
            throw new IllegalArgumentException(
                "La venta debe contener productos."
            );
        }

        if (medioPago == null || medioPago.isBlank()) {
            throw new IllegalArgumentException(
                "Debe seleccionar un método de pago."
            );
        }

        String sqlVenta =
            "INSERT INTO VENTA "
            + "(IDCliente, FechaVenta, Total, Subtotal, Descuento, "
            + "NumeroVenta, MedioPago) "
            + "OUTPUT INSERTED.IDVenta "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        String sqlStock =
            "UPDATE PRODUCTO "
            + "SET Stock = Stock - ? "
            + "WHERE IDProducto = ? AND Stock >= ?";

        String sqlDetalle =
            "INSERT INTO DETALLE_VENTA "
            + "(IDVenta, Cantidad, PrecioUnitario, IDProducto) "
            + "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getInstancia().conectar()) {

            con.setAutoCommit(false);

            try {

                int idVenta;

                // 1. Registrar la cabecera de la venta
                try (PreparedStatement psVenta =
                        con.prepareStatement(sqlVenta)) {

                    psVenta.setInt(1, venta.getCliente().getIdCliente());

                    psVenta.setTimestamp(
                        2,
                        Timestamp.valueOf(venta.getFecha())
                    );

                    psVenta.setBigDecimal(
                        3,
                        BigDecimal.valueOf(venta.calcularTotal())
                    );

                    psVenta.setBigDecimal(
                        4,
                        BigDecimal.valueOf(venta.calcularSubTotal())
                    );

                    psVenta.setBigDecimal(
                        5,
                        BigDecimal.valueOf(venta.calcularDescuento())
                    );

                    psVenta.setString(6, venta.getNumeroVenta());
                    psVenta.setString(7, medioPago);

                    try (ResultSet rs = psVenta.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                "No se pudo obtener el ID de la venta."
                            );
                        }

                        idVenta = rs.getInt("IDVenta");
                    }
                }

                // 2. Descontar stock y registrar cada detalle
                try (PreparedStatement psStock =
                            con.prepareStatement(sqlStock);
                     PreparedStatement psDetalle =
                            con.prepareStatement(sqlDetalle)) {

                    for (DetalleVentas detalle : venta.getDetalles()) {

                        if (detalle.getCantidad() <= 0) {
                            throw new SQLException(
                                "La cantidad del producto no es válida."
                            );
                        }

                        int idProducto =
                            detalle.getProducto().getIdProducto();

                        int cantidad = detalle.getCantidad();

                        // Descontar stock solo si existe disponibilidad
                        psStock.setInt(1, cantidad);
                        psStock.setInt(2, idProducto);
                        psStock.setInt(3, cantidad);

                        int filasActualizadas = psStock.executeUpdate();

                        if (filasActualizadas != 1) {
                            throw new SQLException(
                                "Stock insuficiente o producto inexistente: "
                                + detalle.getProducto().getNombre()
                            );
                        }

                        // Registrar detalle de la venta
                        psDetalle.setInt(1, idVenta);
                        psDetalle.setInt(2, cantidad);

                        psDetalle.setBigDecimal(
                            3,
                            BigDecimal.valueOf(
                                detalle.getPrecioUnitario()
                            )
                        );

                        psDetalle.setInt(4, idProducto);

                        psDetalle.executeUpdate();
                    }
                }

                // 3. Confirmar toda la operación
                con.commit();

                // Actualizar el stock en los objetos de la aplicación
                for (DetalleVentas detalle : venta.getDetalles()) {
                    Producto producto = detalle.getProducto();

                    producto.setStock(
                        producto.getStock() - detalle.getCantidad()
                    );
                }

            } catch (SQLException | RuntimeException e) {

                try {
                    con.rollback();
                } catch (SQLException errorRollback) {
                    e.addSuppressed(errorRollback);
                }

                throw e;
            }
        }
    }
    
    
    public List<VentaHistorial> listarHistorialVentas(
            String numeroVenta,
            String cliente,
            String dni,
            LocalDate fechaDesde,
            LocalDate fechaHasta) throws SQLException {

        List<VentaHistorial> ventas = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT V.IDVenta, V.NumeroVenta, V.FechaVenta, "
            + "C.Nombres + ' ' + C.Apellidos AS Cliente, "
            + "C.DNI, V.MedioPago, V.Subtotal, "
            + "V.Descuento, V.Total "
            + "FROM VENTA V "
            + "INNER JOIN CLIENTE C ON V.IDCliente = C.IDCliente "
            + "WHERE 1 = 1 "
        );

        if (numeroVenta != null && !numeroVenta.isBlank()) {
            sql.append("AND V.NumeroVenta = ? ");
        }

        if (cliente != null && !cliente.isBlank()) {
            sql.append("AND (C.Nombres + ' ' + C.Apellidos) LIKE ? ");
        }

        if (dni != null && !dni.isBlank()) {
            sql.append("AND C.DNI LIKE ? ");
        }

        if (fechaDesde != null) {
            sql.append("AND V.FechaVenta >= ? ");
        }

        if (fechaHasta != null) {
            sql.append("AND V.FechaVenta < ? ");
        }

        sql.append("ORDER BY V.FechaVenta DESC, V.IDVenta DESC");

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql.toString())) {

            int parametro = 1;

            if (numeroVenta != null && !numeroVenta.isBlank()) {
                pstm.setString(parametro++, numeroVenta);
            }

            if (cliente != null && !cliente.isBlank()) {
                pstm.setString(parametro++, "%" + cliente.trim() + "%");
            }

            if (dni != null && !dni.isBlank()) {
                pstm.setString(parametro++, "%" + dni.trim() + "%");
            }

            if (fechaDesde != null) {
                pstm.setTimestamp(
                    parametro++,
                    java.sql.Timestamp.valueOf(fechaDesde.atStartOfDay())
                );
            }

            if (fechaHasta != null) {
                pstm.setTimestamp(
                    parametro,
                    java.sql.Timestamp.valueOf(fechaHasta.plusDays(1).atStartOfDay())
                );
            }

            try (ResultSet rs = pstm.executeQuery()) {

                while (rs.next()) {

                    VentaHistorial venta = new VentaHistorial(
                        rs.getInt("IDVenta"),
                        rs.getString("NumeroVenta"),
                        rs.getTimestamp("FechaVenta").toLocalDateTime(),
                        rs.getString("Cliente"),
                        rs.getString("DNI"),
                        rs.getString("MedioPago"),
                        rs.getBigDecimal("Subtotal"),
                        rs.getBigDecimal("Descuento"),
                        rs.getBigDecimal("Total")
                    );

                    ventas.add(venta);
                }
            }
        }

        return ventas;
    }
    
    
    public List<DetalleVentaHistorial> obtenerDetallesVenta(int idVenta)
            throws SQLException {

        List<DetalleVentaHistorial> detalles = new ArrayList<>();

        String sql = "SELECT P.CodigoProducto, P.Nombre, "
                + "DV.Cantidad, DV.PrecioUnitario, DV.Subtotal "
                + "FROM DETALLE_VENTA DV "
                + "INNER JOIN PRODUCTO P "
                + "ON DV.IDProducto = P.IDProducto "
                + "WHERE DV.IDVenta = ? "
                + "ORDER BY DV.IDDetalle";

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql)) {

            pstm.setInt(1, idVenta);

            try (ResultSet rs = pstm.executeQuery()) {

                while (rs.next()) {

                    DetalleVentaHistorial detalle =
                        new DetalleVentaHistorial(
                            rs.getString("CodigoProducto"),
                            rs.getString("Nombre"),
                            rs.getInt("Cantidad"),
                            rs.getBigDecimal("PrecioUnitario"),
                            rs.getBigDecimal("Subtotal")
                        );

                    detalles.add(detalle);
                }
            }
        }

        return detalles;
    }


}
