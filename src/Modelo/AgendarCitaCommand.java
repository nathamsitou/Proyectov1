/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class AgendarCitaCommand implements Command {
    private Cita cita;
    public AgendarCitaCommand(Cita cita) { this.cita = cita; }
    public void execute() { System.out.println("Espacio reservado en la agenda."); }
    public void undo() { 
        cita.cancelarCita();
        System.out.println("Espacio liberado en la agenda."); 
    }
}