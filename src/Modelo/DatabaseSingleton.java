/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import java.util.List;

public class DatabaseSingleton {
    private static DatabaseSingleton instancia;
    private List<Profesional> profesionales;

    private DatabaseSingleton() {
        profesionales = new ArrayList<>();
    }

    public static synchronized DatabaseSingleton getInstancia() {
        if (instancia == null) {
            instancia = new DatabaseSingleton();
        }
        return instancia;
    }

    public List<Profesional> getProfesionales() { return profesionales; }
    public void agregarProfesional(Profesional p) { profesionales.add(p); }
}