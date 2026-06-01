/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public interface ClienteInformacion {
    void mostrarDatosCliente(String usuarioSolicitante);
}

class RealClienteInformacion implements ClienteInformacion {
    private String nombreReal;
    private String telefono;

    public RealClienteInformacion(String nombreReal, String telefono) {
        this.nombreReal = nombreReal;
        this.telefono = telefono;
    }

    public void mostrarDatosCliente(String usuarioSolicitante) {
        System.out.println("Datos Confidenciales -> Nombre: " + nombreReal + ", Teléfono: " + telefono);
    }
}

class InformacionClienteProxy implements ClienteInformacion {
    private RealClienteInformacion clienteReal;

    public InformacionClienteProxy(String nombre, String tel) {
        this.clienteReal = new RealClienteInformacion(nombre, tel);
    }

    public void mostrarDatosCliente(String usuarioSolicitante) {
 
        if ("ADMIN".equalsIgnoreCase(usuarioSolicitante) || "PROFESIONAL_ASIGNADO".equalsIgnoreCase(usuarioSolicitante)) {
            clienteReal.mostrarDatosCliente(usuarioSolicitante);
        } else {
            System.out.println("ACCESO RESTRINGIDO: Anonimidad del Cliente Preservada.");
        }
    }
}