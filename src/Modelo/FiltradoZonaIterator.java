/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.List;
import java.util.NoSuchElementException;

public class FiltradoZonaIterator implements Iterator<Profesional> {
    private List<Profesional> lista;
    private String zonaBuscada;
    private int posicion = 0;
    
    public FiltradoZonaIterator(List<Profesional> lista, String zonaBuscada) {
        this.lista = lista;
        this.zonaBuscada = zonaBuscada;
    }
    public boolean hasNext() {
        while (posicion < lista.size()) {
            if (lista.get(posicion).getZonasCobertura().contains(zonaBuscada)) {
                return true;
            }
            posicion++;
        }
        return false;
    }
    public Profesional next() {
        if (!hasNext()) throw new NoSuchElementException();
        return lista.get(posicion++);
    }
}