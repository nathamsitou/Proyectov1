/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import java.util.List;

public class ServicioComposite extends ComponenteServicio {
    private String nombreCombo;
    private List<ComponenteServicio> serviciosIncluidos = new ArrayList<>();

    public ServicioComposite(String nombreCombo) {
        this.nombreCombo = nombreCombo;
    }

    @Override
    public String getNombre() {
        return nombreCombo + " (Combo Especial)";
    }

    @Override
    public double getPrecioBase() {
        double precioTotal = 0;
        for (ComponenteServicio servicio : serviciosIncluidos) {
            precioTotal += servicio.getPrecioBase();
        }
        
        return precioTotal * 0.90; 
    }

    @Override
    public void agregar(ComponenteServicio componente) {
        serviciosIncluidos.add(componente);
    }

    @Override
    public void eliminar(ComponenteServicio componente) {
        serviciosIncluidos.remove(componente);
    }
}