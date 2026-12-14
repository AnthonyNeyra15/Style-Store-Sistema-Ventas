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

public class ClienteDAO {

    // REGISTRAR CLIENTE
    public int registrar(Cliente cliente) throws SQLException {
        int salida = -1;
        Connection con = null;
        PreparedStatement pstm = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "INSERT INTO CLIENTE "
                       + "(DNI, Nombres, Apellidos, Direccion, Telefono, Correo) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";

            pstm = con.prepareStatement(sql);

            pstm.setString(1, cliente.getDni());
            pstm.setString(2, cliente.getNombres());
            pstm.setString(3, cliente.getApellidos());
            pstm.setString(4, cliente.getDireccion());
            pstm.setString(5, cliente.getTelefono());
            pstm.setString(6, cliente.getCorreo());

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

    // BUSCAR CLIENTES
    public List<Cliente> buscar(String texto) throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        Connection con = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "SELECT DNI, Nombres, Apellidos, "
                       + "Direccion, Telefono, Correo "
                       + "FROM CLIENTE "
                       + "WHERE DNI LIKE ? "
                       + "OR Nombres LIKE ? "
                       + "OR Apellidos LIKE ?";

            pstm = con.prepareStatement(sql);

            String busqueda = "%" + texto.trim() + "%";

            pstm.setString(1, busqueda);
            pstm.setString(2, busqueda);
            pstm.setString(3, busqueda);

            rs = pstm.executeQuery();

            while (rs.next()) {
                Cliente cliente = new Cliente(
                    rs.getString("DNI"),
                    rs.getString("Nombres"),
                    rs.getString("Apellidos"),
                    rs.getString("Direccion"),
                    rs.getString("Telefono"),
                    rs.getString("Correo")
                );

                clientes.add(cliente);
            }

        } catch (SQLException e) {
            throw e;
        }  finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return clientes;
    }

    // ACTUALIZAR CLIENTE
    public int actualizar(Cliente cliente) throws SQLException{
        int salida = -1;
        Connection con = null;
        PreparedStatement pstm = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "UPDATE CLIENTE "
                       + "SET Nombres = ?, "
                       + "Apellidos = ?, "
                       + "Direccion = ?, "
                       + "Telefono = ?, "
                       + "Correo = ? "
                       + "WHERE DNI = ?";

            pstm = con.prepareStatement(sql);

            pstm.setString(1, cliente.getNombres());
            pstm.setString(2, cliente.getApellidos());
            pstm.setString(3, cliente.getDireccion());
            pstm.setString(4, cliente.getTelefono());
            pstm.setString(5, cliente.getCorreo());
            pstm.setString(6, cliente.getDni());

            salida = pstm.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }  finally {
            try {
                if (pstm != null) pstm.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return salida;
    }

    // ELIMINAR CLIENTE
    public int eliminar(String dni) throws SQLException {
        int salida = -1;
        Connection con = null;
        PreparedStatement pstm = null;

        try {
            con = ConexionBD.getInstancia().conectar();

            String sql = "DELETE FROM CLIENTE WHERE DNI = ?";

            pstm = con.prepareStatement(sql);
            pstm.setString(1, dni);

            salida = pstm.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }  finally {
            try {
                if (pstm != null) pstm.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return salida;
    }
    
    // LISTAR CLIENTES PARA EL COMBOBOX DE VENTAS
    public List<Cliente> listarParaVentas() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT IDCliente, DNI, Nombres, Apellidos, "
           + "Direccion, Telefono, Correo "
           + "FROM CLIENTE "
           + "ORDER BY IDCliente ASC";

        try (Connection con = ConexionBD.getInstancia().conectar();
             PreparedStatement pstm = con.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                    rs.getString("DNI"),
                    rs.getString("Nombres"),
                    rs.getString("Apellidos"),
                    rs.getString("Direccion"),
                    rs.getString("Telefono"),
                    rs.getString("Correo")
                );

                cliente.setIdCliente(rs.getInt("IDCliente"));

                clientes.add(cliente);
            }
        }

        return clientes;
    }
}

