/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public interface EstrategiaPrecio {
    double calcularPrecio(double precioBase);
}

class EstrategiaEstandar implements EstrategiaPrecio {
    public double calcularPrecio(double precioBase) { return precioBase; }
}

class EstrategiaPatrocinada implements EstrategiaPrecio {
    public double calcularPrecio(double precioBase) { return precioBase * 0.85; } // 15% Descuento por marca
}