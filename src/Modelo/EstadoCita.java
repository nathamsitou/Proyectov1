/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public interface EstadoCita {
    void avanzar(Cita context);
    void cancelar(Cita context);
}

class EstadoAgendada implements EstadoCita {
    public void avanzar(Cita context) { context.setEstado(new EstadoRealizada()); }
    public void cancelar(Cita context) { context.setEstado(new EstadoCancelada()); }
}

class EstadoRealizada implements EstadoCita {
    public void avanzar(Cita context) { System.out.println("La cita ya finalizó."); }
    public void cancelar(Cita context) { throw new IllegalStateException("No se puede cancelar un servicio ya realizado."); }
}

class EstadoCancelada implements EstadoCita {
    public void avanzar(Cita context) { }
    public void cancelar(Cita context) { }
}