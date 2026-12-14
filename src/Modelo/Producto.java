/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Anthony Paolo
 */
public class Producto {
    private int idProducto;
    private String codigo;
    private String nombre;
    private int idcategoria;
    private int idpublico;
    private String talla;
    private String color;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, int idcategoria, int idpublico, String talla, String color, double precio, 
            int stock ) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.idcategoria = idcategoria;
        this.idpublico=idpublico;
        this.talla = talla;
        this.color = color;
        this.precio = precio;
        this.stock = stock;
        
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getidCategoria() {
        return idcategoria;
    }

    public void setidCategoria(int categoria) {
        this.idcategoria = categoria;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getidPublico() {
        return idpublico;
    }

    public void setidPublico(int idpublico) {
        this.idpublico = idpublico;
    }
    
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }
    
    
    @Override
    public String toString() {
        return codigo + " - " + nombre
                + " | Talla: " + talla
                + " | Color: " + color;
    }

}
