/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import java.util.List;

public class Cita {
    private EstadoCita estadoActual = new EstadoAgendada();
    private List<ObserverNotificacion> observadores = new ArrayList<>();
    private Servicio servicio;
    private String barrioCliente;
    
    public Cita(Servicio servicio, String barrioCliente) {
        this.servicio = servicio;
        this.barrioCliente = barrioCliente;
    }
    public void setEstado(EstadoCita nuevoEstado) {
        this.estadoActual = nuevoEstado;
        notificarObservadores();
    }
    public void completarServicio() { estadoActual.avanzar(this); }
    public void cancelarCita() { estadoActual.cancelar(this); }
    public Servicio getServicio() { return servicio; }
    public String getBarrioCliente() { return barrioCliente; }
    public void registrarObservador(ObserverNotificacion obs) { observadores.add(obs); }
    private void notificarObservadores() {
        for (ObserverNotificacion obs : observadores) {
            obs.actualizar("El estado de tu cita ha cambiado a: " + estadoActual.getClass().getSimpleName());
        }
    }
}