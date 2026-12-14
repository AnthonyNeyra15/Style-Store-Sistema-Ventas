/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Anthony Paolo
 */
public class PagoTarjeta implements EstrategiaPago {

    @Override
    public String procesarPago(double monto) {

        if (monto <= 0) {
            throw new IllegalArgumentException(
                "El monto debe ser mayor que cero."
            );
        }

        return "Pago con tarjeta procesado correctamente.";
    }

    @Override
    public String obtenerNombre() {
        return "Tarjeta";
    }
}
