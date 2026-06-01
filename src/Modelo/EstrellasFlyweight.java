/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class EstrellasFlyweight {
    private int estrellas; 
    public EstrellasFlyweight(int estrellas) { this.estrellas = estrellas; }
    public void mostrarReseñaConTexto(String comentario) {
        System.out.println("Calificación: " + estrellas + " estrellas. Comentario: " + comentario);
    }
}