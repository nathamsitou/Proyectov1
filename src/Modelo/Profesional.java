/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import java.util.List;

public class Profesional {
    private String nombre;
    private String fotografia;
    private String experiencia;
    private List<String>  zonasCobertura = new ArrayList<>();
    private List<Servicio> serviciosOfrecidos = new ArrayList<>();
    private boolean esPatrocinado;

    public Profesional(String nombre) { 
        this.nombre = nombre; 
    }
    
    public String getNombre() { return nombre; }
    public List<String> getZonasCobertura() { return zonasCobertura; }
    public void agregarZona(String zona) { zonasCobertura.add(zona); }
    
    public String getFotografia() { return fotografia; }
    public void setFotografia(String fotografia) { this.fotografia = fotografia; }
    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String experiencia) { this.experiencia = experiencia; }
    public List<Servicio> getServiciosOfrecidos() { return serviciosOfrecidos; }
    public void agregarServicio(Servicio s) { this.serviciosOfrecidos.add(s); }
    public boolean isEsPatrocinado() { return esPatrocinado; }
    public void setEsPatrocinado(boolean esPatrocinado) { this.esPatrocinado = esPatrocinado; }
}