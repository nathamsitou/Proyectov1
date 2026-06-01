/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import java.util.List;

public class Servicio extends ComponenteServicio implements ServicioPrototype {
    private String nombre;
    private double precioBase;
    private String descripcion;
    private List<String> imagenesReferencia;

    private Servicio(Builder builder) {
        this.nombre = builder.nombre;
        this.precioBase = builder.precioBase;
        this.descripcion = builder.descripcion;
        this.imagenesReferencia = builder.imagenesReferencia != null ? builder.imagenesReferencia : new ArrayList<>();
    }

    @Override
    public double getPrecioBase() { return precioBase; }
    
    @Override
    public String getNombre() { return nombre; }
    
    public String getDescripcion() { return descripcion; }
    public List<String> getImagenesReferencia() { return imagenesReferencia; }


    @Override
    public Servicio clone() {
        return new Servicio.Builder(this.nombre, this.precioBase)
                .descripcion(this.descripcion)
                .imagenes(new ArrayList<>(this.imagenesReferencia))
                .build();
    }

    public static class Builder {
        private String nombre;
        private double precioBase;
        private String descripcion;
        private List<String> imagenesReferencia;

        public Builder(String nombre, double precioBase) {
            this.nombre = nombre;
            this.precioBase = precioBase;
        }
        public Builder descripcion(String desc) { this.descripcion = desc; return this; }
        public Builder imagenes(List<String> imgs) { this.imagenesReferencia = imgs; return this; }
        public Servicio build() { return new Servicio(this); }
    }
}