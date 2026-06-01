/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


class SistemaFinancieroExterno {
    public double aplicarIVA(double valor) { return valor * 1.19; } 
}

public class CalculadorImpuestoAdapter {
    private SistemaFinancieroExterno sistemaExterno = new SistemaFinancieroExterno();

    public double obtenerPrecioFinalConIva(Servicio s) {
        return sistemaExterno.aplicarIVA(s.getPrecioBase());
    }
}