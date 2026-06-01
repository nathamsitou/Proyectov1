/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public abstract class ValidadorReservaHandler {
    protected ValidadorReservaHandler siguiente;
    public void setSiguiente(ValidadorReservaHandler siguiente) { this.siguiente = siguiente; }
    public abstract boolean validar(Cita cita, Profesional profesional);
}

class CoberturaHandler extends ValidadorReservaHandler {
    public boolean validar(Cita cita, Profesional profesional) {
        if (!profesional.getZonasCobertura().contains(cita.getBarrioCliente())) {
            System.out.println("Error: El profesional no cubre el barrio del cliente.");
            return false;
        }
        return (siguiente == null) || siguiente.validar(cita, profesional);
    }
}