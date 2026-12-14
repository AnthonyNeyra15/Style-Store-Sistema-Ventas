/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Anthony Paolo
 */
public class Ventas {
    private int idVenta;
    private String numeroVenta;
    private Cliente cliente;
    private LocalDateTime fecha;
    private List<DetalleVentas> detalles;

    public Ventas( String numeroVenta, Cliente cliente, LocalDateTime fecha) {
        this.numeroVenta = numeroVenta;
        this.cliente = cliente;
        this.fecha = fecha;
        this.detalles = new ArrayList<>();
    }

    public int getIdventa() {
        return idVenta;
    }

    public String getNumeroVenta() {
        return numeroVenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public List<DetalleVentas> getDetalles() {
        return detalles;
    }
    
    public double calcularSubTotal(){
        double subtotal=0;
        for(DetalleVentas dv:detalles){
            subtotal+=dv.calcularImporte();
        }
        return subtotal;
    }
    
    public double calcularDescuento(){
        //Si Subtotal es >= 300 se aplica descuento de 15% del subtotal
        double des=0;
        if(calcularSubTotal()>=200){
            des= calcularSubTotal()*0.15;
        }
        return des;
    }
    
    public double calcularTotal(){
        return calcularSubTotal()- calcularDescuento();
    }
    
    public void agregarDetalle(DetalleVentas detalle) {
        detalles.add(detalle);
    }
    
    
    public void eliminarDetalle(int indice) {
        if (indice >= 0 && indice < detalles.size()) {
            detalles.remove(indice);
        }
    }

}
