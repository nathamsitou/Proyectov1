/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class PatrocinadoProfesionalFactory implements ProfesionalFactory {
    public Profesional crearProfesional(String nombre, String exp) {
        Profesional p = new Profesional(nombre);
        p.setExperiencia(exp + " [PROFESIONAL PATROCINADO]");
        p.setEsPatrocinado(true);
        return p;
    }
}