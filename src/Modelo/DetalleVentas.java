/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Anthony Paolo
 */
public class DetalleVentas {
    private int idDetalleVenta;
    private Producto producto;
    private int cantidad;
    private double precioUnitario; 

    public DetalleVentas(Producto producto, int cantidad, double precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getIdDetalleVenta() {
        return idDetalleVenta;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }
    
    public double calcularImporte(){
        return cantidad * precioUnitario;
    }
}
