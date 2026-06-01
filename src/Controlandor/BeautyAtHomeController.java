/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlandor;

import Modelo.*;
import java.util.ArrayList;
import java.util.List;

public class BeautyAtHomeController {
    private DatabaseSingleton db = DatabaseSingleton.getInstancia();
    private PlataformaFacade fachada = new PlataformaFacade();
    private List<Cita> citasActivas = new ArrayList<>();
    private List<String> historialTrabajosSimulados = new ArrayList<>();

    public void registrarBaseDatosInicial() {
        // Limpiar por si se ejecuta varias veces
        db.getProfesionales().clear();
        
        ProfesionalFactory estandarFactory = new EstandarProfesionalFactory();
        ProfesionalFactory patrocinadoFactory = new PatrocinadoProfesionalFactory();

        // Profesional 1: Especialista en Cabello (Fontibón y Chapinero)
        Profesional p1 = estandarFactory.crearProfesional("Laura Perez", "5 años haciendo cortes modernos y tinturas.");
        p1.agregarZona("Fontibón (Hayuelos)");
        p1.agregarZona("Chapinero");
        Servicio s1 = new Servicio.Builder("Corte de Cabello", 45000)
                            .descripcion("Corte estilizado damas y caballeros con lavado incluido")
                            .build();
        p1.agregarServicio(s1);
        db.agregarProfesional(p1);

        // Profesional 2: Especialista en Uñas (Multiplaza / Fontibón y Usaquén)
        Profesional p2 = patrocinadoFactory.crearProfesional("Carlos Ruiz", "Especialista en manicure y cuidado capilar.");
        p2.agregarZona("Fontibón (Hayuelos)");
        p2.agregarZona("Usaquén");
        Servicio s2 = new Servicio.Builder("Manicure Premium", 30000)
                            .descripcion("Manicure completo utilizando esmaltes de larga duración")
                            .build();
        p2.agregarServicio(s2);
        db.agregarProfesional(p2);

        // Profesional 3: Estilista Completo (Suba y Usaquén)
        Profesional p3 = estandarFactory.crearProfesional("Diana Mendoza", "Maquillaje profesional y peinados para eventos.");
        p3.agregarZona("Suba");
        p3.agregarZona("Usaquén");
        Servicio s3 = new Servicio.Builder("Maquillaje Social", 80000)
                            .descripcion("Maquillaje de alta cobertura para fotografía y eventos sociales")
                            .build();
        p3.agregarServicio(s3);
        db.agregarProfesional(p3);

        // Profesional 4: Servicios Express (Usme y Chapinero)
        Profesional p4 = estandarFactory.crearProfesional("Barbería Alexander", "Corte clásico de caballero, diseño de barba y cejas.");
        p4.agregarZona("Usme");
        p4.agregarZona("Chapinero");
        Servicio s4 = new Servicio.Builder("Corte de Cabello", 25000)
                            .descripcion("Corte clásico de barbería con terminación a navaja")
                            .build();
        p4.agregarServicio(s4);
        db.agregarProfesional(p4);
        
        // Historial inicial (RF3, HU2)
        historialTrabajosSimulados.add("[01/06/2026] Laura Perez - Servicio: Corte de Cabello - Resultado: Excelente acabado degradado (Imagen: referencia_corte.jpg)");
        historialTrabajosSimulados.add("[28/05/2026] Carlos Ruiz - Servicio: Manicure Premium - Resultado: Estilo semipermanente con brillos (Imagen: manicura_top.png)");
    }

    // Filtrado avanzado combinado por Servicio Y Localidad (Mejora de usabilidad RNF3)
    public List<Profesional> buscarProfesionalesAvanzado(String servicio, String localidad) {
        List<Profesional> resultado = new ArrayList<>();
        for (Profesional p : db.getProfesionales()) {
            boolean tieneLocalidad = false;
            for (String zona : p.getZonasCobertura()) {
                if (zona.toLowerCase().contains(localidad.toLowerCase())) {
                    tieneLocalidad = true;
                    break;
                }
            }
            
            boolean tieneServicio = false;
            for (Servicio s : p.getServiciosOfrecidos()) {
                if (s.getNombre().equalsIgnoreCase(servicio)) {
                    tieneServicio = true;
                    break;
                }
            }
            
            if (tieneLocalidad && tieneServicio) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public String agendarServicioConRetorno(Profesional pro, Servicio serv, String barrio, ObserverNotificacion observadorVista) {
        Cita nuevaCita = new Cita(serv, barrio);
        nuevaCita.registrarObservador(observadorVista);
        
        boolean exito = fachada.procesarReserva(nuevaCita, pro);
        if (exito) {
            citasActivas.add(nuevaCita);
            return "Cita agendada con éxito para el servicio '" + serv.getNombre() + "' en la localidad " + barrio;
        }
        return "Error en el agendamiento.";
    }

    public List<Cita> getCitasActivas() { return citasActivas; }
    public List<String> getHistorialTrabajos() { return historialTrabajosSimulados; }
    public void agregarAlHistorial(String entrada) { historialTrabajosSimulados.add(entrada); }
}