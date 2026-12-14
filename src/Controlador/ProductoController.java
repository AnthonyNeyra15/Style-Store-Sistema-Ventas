/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;

import Modelo.Producto;
import Modelo.ProductoDAO;
import java.util.List;
import java.sql.SQLException;
import java.util.Map;

public class ProductoController {

    private final ProductoDAO productoDAO;

    public ProductoController() {
        this.productoDAO = new ProductoDAO();
    }

    // REGISTRAR PRODUCTO
    public boolean registrarProducto(
            String codigo,
            String nombre,
            int idCategoria,
            int idPublico,
            String talla,
            String color,
            double precio,
            int stock) throws SQLException {

        validarDatosObligatorios(
                codigo, nombre, talla, color,
                idCategoria, idPublico
        );

        validarDatosNumericos(precio, stock);

        Producto producto = new Producto(
                codigo.trim(),
                nombre.trim(),
                idCategoria,
                idPublico,
                talla.trim(),
                color.trim(),
                precio,
                stock
        );

        return productoDAO.registrar(producto) == 1;
    }
  
    // BUSCAR PRODUCTOS
    public List<Object[]> buscarProductos(String texto)
            throws SQLException {

        if (texto == null) {
            texto = "";
        }

        return productoDAO.buscar(texto.trim());
    }


    // ACTUALIZAR PRODUCTO
    public boolean actualizarProducto(
            String codigo,
            String nombre,
            int idCategoria,
            int idPublico,
            String talla,
            String color,
            double precio,
            int stock) throws SQLException {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "Seleccione un producto para actualizar."
            );
        }

        validarDatosObligatorios(
                codigo, nombre, talla, color,
                idCategoria, idPublico
        );

        validarDatosNumericos(precio, stock);

        Producto producto = new Producto(
                codigo.trim(),
                nombre.trim(),
                idCategoria,
                idPublico,
                talla.trim(),
                color.trim(),
                precio,
                stock
        );

        return productoDAO.actualizar(producto) == 1;
    }

    // VALIDAR DATOS OBLIGATORIOS
    private void validarDatosObligatorios(
            String codigo,
            String nombre,
            String talla,
            String color,
            int idCategoria,
            int idPublico) {

        if (codigo == null || codigo.isBlank()
                || nombre == null || nombre.isBlank()
                || talla == null || talla.isBlank()
                || color == null || color.isBlank()) {

            throw new IllegalArgumentException(
                    "Completa el código, nombre, talla y color."
            );
        }
    }

    // VALIDAR PRECIO Y STOCK
    private void validarDatosNumericos(
            double precio,
            int stock) {

        if (!Double.isFinite(precio) || precio <= 0) {
            throw new IllegalArgumentException(
                    "El precio debe ser un número mayor que cero."
            );
        }

        if (stock < 0) {
            throw new IllegalArgumentException(
                    "El stock no puede ser negativo."
            );
        }
    }

    // ELIMINAR PRODUCTO
    public boolean eliminarProducto(String codigo) throws SQLException {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "Seleccione un producto para eliminar."
            );
        }

        return productoDAO.eliminar(codigo.trim()) == 1;
    }
    
    // OBTENER CATEGORÍAS
    public Map<Integer, String> obtenerCategorias() throws SQLException {
        return productoDAO.obtenerCategorias();
    }

    // OBTENER PÚBLICOS OBJETIVO
    public Map<Integer, String> obtenerPublicos() throws SQLException {
        return productoDAO.obtenerPublicos();
    }
}

