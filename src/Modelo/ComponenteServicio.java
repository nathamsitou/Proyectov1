/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public abstract class ComponenteServicio {
    public abstract String getNombre();
    public abstract double getPrecioBase();
    
    public void agregar(ComponenteServicio componente) {
        throw new UnsupportedOperationException("Operación no soportada en un servicio simple.");
    }
    public void eliminar(ComponenteServicio componente) {
        throw new UnsupportedOperationException("Operación no soportada en un servicio simple.");
    }
}