/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class PlataformaFacade {
    private DatabaseSingleton db = DatabaseSingleton.getInstancia();

    public boolean procesarReserva(Cita cita, Profesional pro) {
        ValidadorReservaHandler validador = new CoberturaHandler();
        if (validador.validar(cita, pro)) {
            AgendarCitaCommand comando = new AgendarCitaCommand(cita);
            comando.execute();
            return true;
        }
        return false;
    }
}