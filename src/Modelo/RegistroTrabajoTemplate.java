/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public abstract class RegistroTrabajoTemplate {
    public final void registrarHistorial() {
        validarFormatoImagenes();
        guardarEnGaleria();
        aplicarLogicaEspecifica();
    }
    private void validarFormatoImagenes() { System.out.println("Validando formatos JPG/PNG."); }
    private void guardarEnGaleria() { System.out.println("Guardando fotos del resultado final en el perfil."); }
    protected abstract void aplicarLogicaEspecifica(); 
}