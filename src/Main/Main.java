/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import Controlandor.BeautyAtHomeController;
import Vista.BeautyAtHomeUI;
import javax.swing.SwingUtilities;

public class Main {
    
    public static void main(String[] args) {
      
        SwingUtilities.invokeLater(() -> {
      
            BeautyAtHomeController controlador = new BeautyAtHomeController();
            controlador.registrarBaseDatosInicial();
            
            
            BeautyAtHomeUI ventana = new BeautyAtHomeUI(controlador);
            ventana.setVisible(true);
        });
    }
}