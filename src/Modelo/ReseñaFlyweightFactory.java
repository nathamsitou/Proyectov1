/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.HashMap;
import java.util.Map;


public class ReseñaFlyweightFactory {
    private static final Map<Integer, EstrellasFlyweight> pool = new HashMap<>();

    public static EstrellasFlyweight getEstrellas(int calificacion) {
        if (!pool.containsKey(calificacion)) {
            pool.put(calificacion, new EstrellasFlyweight(calificacion));
        }
        return pool.get(calificacion);
    }
}

