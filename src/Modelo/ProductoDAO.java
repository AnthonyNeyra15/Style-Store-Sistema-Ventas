/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.sql.CallableStatement;

public class ProductoDAO {

    // REGISTRAR PRODUCTO
    public int registrar(Producto producto) throws SQLException {
        int salida = -1;
        Connection con = null;
        PreparedStatement pstm = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "INSERT INTO PRODUCTO "
                       + "(Nombre, IDCategoria, IDPublico, Precio, CodigoProducto, Talla, Color, Stock) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            pstm = con.prepareStatement(sql);

            pstm.setString(1, producto.getNombre());
            pstm.setInt(2, producto.getidCategoria());
            pstm.setInt(3, producto.getidPublico());
            pstm.setDouble(4, producto.getPrecio());
            pstm.setString(5, producto.getCodigo());
            pstm.setString(6, producto.getTalla());
            pstm.setString(7, producto.getColor());
            pstm.setInt(8, producto.getStock());

            salida = pstm.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }  finally {
            try {
                if (pstm != null) pstm.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                throw e;
            } 
        }

        return salida;
    }

   // BUSCAR PRODUCTOS
    public List<Object[]> buscar(String texto) throws SQLException {
        List<Object[]> productos = new ArrayList<>();

    String sql = "{CALL sp_BuscarProductos(?)}";

    try (Connection con = ConexionBD.getInstancia().conectar();
         CallableStatement cstm = con.prepareCall(sql)) {

        cstm.setString(1, texto);

        try (ResultSet rs = cstm.executeQuery()) {

            while (rs.next()) {

                Object[] producto = {
                    rs.getString("CodigoProducto"),
                    rs.getString("Nombre"),
                    rs.getString("Categoria"),
                    rs.getString("Publico"),
                    rs.getString("Talla"),
                    rs.getString("Color"),
                    rs.getBigDecimal("Precio"),
                    rs.getInt("Stock")
                };

                productos.add(producto);
            }
        }
    }

    return productos;
    }

   // ACTUALIZAR PRODUCTO
    public int actualizar(Producto producto) throws SQLException {
        int salida = -1;
        Connection con = null;
        PreparedStatement pstm = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "UPDATE PRODUCTO "
                       + "SET Nombre = ?, "
                       + "IDCategoria = ?, "
                       + "IDPublico = ?, "
                       + "Precio = ?, "
                       + "Talla = ?, "
                       + "Color = ?, "
                       + "Stock = ? "
                       + "WHERE CodigoProducto = ?";

            pstm = con.prepareStatement(sql);

            pstm.setString(1, producto.getNombre());
            pstm.setInt(2, producto.getidCategoria());
            pstm.setInt(3, producto.getidPublico());
            pstm.setDouble(4, producto.getPrecio());
            pstm.setString(5, producto.getTalla());
            pstm.setString(6, producto.getColor());
            pstm.setInt(7, producto.getStock());
            pstm.setString(8, producto.getCodigo());

            salida = pstm.executeUpdate();

        } finally {
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return salida;
    }

    // ELIMINAR PRODUCTO
    public int eliminar(String codigo) throws SQLException {
        int salida = -1;
        Connection con = null;
        PreparedStatement pstm = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "DELETE FROM PRODUCTO "
                       + "WHERE CodigoProducto = ?";

            pstm = con.prepareStatement(sql);
            pstm.setString(1, codigo);

            salida = pstm.executeUpdate();

        } finally {
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return salida;
    }
    
    
// OBTENER CATEGORÍAS PARA EL COMBOBOX
    public Map<Integer, String> obtenerCategorias() throws SQLException {
        Map<Integer, String> categorias = new LinkedHashMap<>();

        String sql = "SELECT IDCategoria, Nombre "
                   + "FROM CATEGORIA "
                   + "ORDER BY Nombre";

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                categorias.put(
                        rs.getInt("IDCategoria"),
                        rs.getString("Nombre")
                );
            }
        }

        return categorias;
    }

    // OBTENER PÚBLICOS OBJETIVO PARA EL COMBOBOX
    public Map<Integer, String> obtenerPublicos() throws SQLException {
        Map<Integer, String> publicos = new LinkedHashMap<>();

        String sql = "SELECT IDPublico, Nombre "
                   + "FROM PUBLICO_OBJETIVO "
                   + "ORDER BY Nombre";

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                publicos.put(
                        rs.getInt("IDPublico"),
                        rs.getString("Nombre")
                );
            }
        }

        return publicos;
    }

    
    public List<Producto> listarParaVentas() throws SQLException {
        List<Producto> productos = new ArrayList<>();

        String sql = "SELECT IDProducto, CodigoProducto, Nombre, "
           + "IDCategoria, IDPublico, Talla, Color, Precio, Stock "
           + "FROM PRODUCTO "
           + "ORDER BY IDProducto ASC";

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                Producto producto = new Producto(
                    rs.getString("CodigoProducto"),
                    rs.getString("Nombre"),
                    rs.getInt("IDCategoria"),
                    rs.getInt("IDPublico"),
                    rs.getString("Talla"),
                    rs.getString("Color"),
                    rs.getDouble("Precio"),
                    rs.getInt("Stock")
                );

                producto.setIdProducto(rs.getInt("IDProducto"));
                productos.add(producto);
            }
        }

        return productos;
    }

    
    

public List<Object[]> listarInventario(String texto, int idCategoria, String estado)
        throws SQLException {

    List<Object[]> productos = new ArrayList<>();

    String sql = "SELECT P.CodigoProducto, P.Nombre, "
               + "C.Nombre AS Categoria, P.Talla, P.Color, P.Stock "
               + "FROM PRODUCTO P "
               + "INNER JOIN CATEGORIA C "
               + "ON P.IDCategoria = C.IDCategoria "
               + "WHERE (? = '' OR P.CodigoProducto LIKE ? "
               + "OR P.Nombre LIKE ?) "
               + "AND (? = 0 OR P.IDCategoria = ?) "
               + "AND ("
               + "    ? = 'Todos' "
               + "    OR (? = 'Disponible' AND P.Stock > 10) "
               + "    OR (? = 'Stock bajo' AND P.Stock BETWEEN 1 AND 10) "
               + "    OR (? = 'Agotado' AND P.Stock = 0)"
               + ") "
               + "ORDER BY P.Nombre";

    try (Connection con = ConexionBD.getInstancia().conectar();
         PreparedStatement pstm = con.prepareStatement(sql)) {

        String busqueda = texto == null ? "" : texto.trim();

        pstm.setString(1, busqueda);
        pstm.setString(2, "%" + busqueda + "%");
        pstm.setString(3, "%" + busqueda + "%");
        pstm.setInt(4, idCategoria);
        pstm.setInt(5, idCategoria);

        pstm.setString(6, estado);
        pstm.setString(7, estado);
        pstm.setString(8, estado);
        pstm.setString(9, estado);

        try (ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Object[] producto = {
                    rs.getString("CodigoProducto"),
                    rs.getString("Nombre"),
                    rs.getString("Categoria"),
                    rs.getString("Talla"),
                    rs.getString("Color"),
                    rs.getInt("Stock")
                };

                productos.add(producto);
            }
        }
    }

    return productos;
}


}
