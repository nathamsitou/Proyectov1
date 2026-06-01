package Vista;

import Controlandor.BeautyAtHomeController;
import Modelo.Cita;
import Modelo.Profesional;
import Modelo.ReseñaFlyweightFactory;
import Modelo.Servicio;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class BeautyAtHomeUI extends JFrame {
    private BeautyAtHomeController controlador;
    
    private JComboBox<String> comboFiltroServicio;
    private JComboBox<String> comboFiltroLocalidad;
    private JButton btnBuscarAvanzado;
    private JTextArea txtAreaPerfiles;
    private JLabel lblFotoPerfil; 
    private JComboBox<String> comboProfesionalesEncontrados;
    private JButton btnAgendarCita;
    
    private DefaultListModel<String> modeloListaCitas;
    private JList<String> listaCitasUI;
    private JButton btnCompletarCita;
    private JButton btnCancelarCita;
    
    private JPanel panelContenedorHistorial; 
    private JScrollPane scrollHistorialVisual;
    private JComboBox<String> comboEspecialistaReseña; 
    private JTextField txtComentarioReseña;
    private JComboBox<Integer> comboEstrellas;
    private JButton btnSubirFotoReseña;
    private JLabel lblEvidenciaReseñaVisor; 
    private JButton btnEnviarReseña;
    private String rutaAbsolutaFotoUsuario = ""; 

    public BeautyAtHomeUI(BeautyAtHomeController controlador) {
        this.controlador = controlador;
        
        setTitle("BeautyAtHome Enterprise App - Gestión de Belleza Móvil Bogotá");
        setSize(850, 650); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JTabbedPane pestañas = new JTabbedPane();
        pestañas.addTab("Buscar Profesionales (RF1, RF2)", crearPanelBusquedaAvanzada());
        pestañas.addTab("Mi Agenda y Citas (RF5)", crearPanelAgenda());
        pestañas.addTab("Historial y Calificaciones (RF3, RF4)", crearPanelHistorialYReseñas());
        
        add(pestañas);
        configurarEventos();
        actualizarCombosYListas();
        cargarHistorialInicialVisual(); 
    }

    private JPanel crearPanelBusquedaAvanzada() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel panelDesplegables = new JPanel(new GridLayout(1, 5, 5, 5));
        panelDesplegables.setBorder(BorderFactory.createTitledBorder("Búsqueda Inteligente"));
        
        comboFiltroServicio = new JComboBox<>(new String[]{"Corte de Cabello", "Manicure Premium", "Maquillaje Social"});
        comboFiltroLocalidad = new JComboBox<>(new String[]{"Fontibón (Hayuelos)", "Chapinero", "Usaquén", "Suba"});
        btnBuscarAvanzado = new JButton("Filtrar Cerca de Mí");
        
        panelDesplegables.add(new JLabel("¿Qué buscas?", SwingConstants.RIGHT));
        panelDesplegables.add(comboFiltroServicio);
        panelDesplegables.add(new JLabel("Localidad:", SwingConstants.RIGHT));
        panelDesplegables.add(comboFiltroLocalidad);
        panelDesplegables.add(btnBuscarAvanzado);
        
        JPanel panelInformacionYFoto = new JPanel(new BorderLayout(10, 10));
        
        txtAreaPerfiles = new JTextArea();
        txtAreaPerfiles.setEditable(false);
        txtAreaPerfiles.setText("Selecciona los filtros de arriba para ver la experiencia detallada...");
        JScrollPane scrollPerfiles = new JScrollPane(txtAreaPerfiles);
        
        JPanel panelFoto = new JPanel(new BorderLayout());
        panelFoto.setBorder(BorderFactory.createTitledBorder("Fotografía Profesional"));
        panelFoto.setPreferredSize(new Dimension(180, 180));
        
        lblFotoPerfil = new JLabel("No Buscado", SwingConstants.CENTER);
        lblFotoPerfil.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        panelFoto.add(lblFotoPerfil, BorderLayout.CENTER);
        
        panelInformacionYFoto.add(scrollPerfiles, BorderLayout.CENTER);
        panelInformacionYFoto.add(panelFoto, BorderLayout.EAST);
        
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelInferior.setBorder(BorderFactory.createTitledBorder("Acción Rápida de Reserva"));
        comboProfesionalesEncontrados = new JComboBox<>();
        btnAgendarCita = new JButton("Reservar Cita en Línea");
        panelInferior.add(new JLabel("Especialista Disponible:"));
        panelInferior.add(comboProfesionalesEncontrados);
        panelInferior.add(btnAgendarCita);
        
        panel.add(panelDesplegables, BorderLayout.NORTH);
        panel.add(panelInformacionYFoto, BorderLayout.CENTER);
        panel.add(panelInferior, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelAgenda() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Tus citas reservadas y estados en tiempo real:"), BorderLayout.NORTH);
        
        modeloListaCitas = new DefaultListModel<>();
        listaCitasUI = new JList<>(modeloListaCitas);
        panel.add(new JScrollPane(listaCitasUI), BorderLayout.CENTER);
        
        JPanel panelBotonesAccion = new JPanel(new GridLayout(1, 2, 10, 10));
        btnCompletarCita = new JButton("Completar Servicio (Avanzar Estado)");
        btnCancelarCita = new JButton("Cancelar Cita (Command Undo)");
        panelBotonesAccion.add(btnCompletarCita);
        panelBotonesAccion.add(btnCancelarCita);
        
        panel.add(panelBotonesAccion, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelHistorialYReseñas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        panelContenedorHistorial = new JPanel();
        panelContenedorHistorial.setLayout(new BoxLayout(panelContenedorHistorial, BoxLayout.Y_AXIS));
        
        scrollHistorialVisual = new JScrollPane(panelContenedorHistorial);
        scrollHistorialVisual.setBorder(BorderFactory.createTitledBorder("Trabajos Realizados Anteriormente y Reseñas con Foto Activa (HU2, RF3)"));
        scrollHistorialVisual.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        JPanel panelContenedorCritica = new JPanel(new BorderLayout(10, 10));
        JPanel panelFormularioReseña = new JPanel(new GridBagLayout());
        panelFormularioReseña.setBorder(BorderFactory.createTitledBorder("Dejar una Reseña Vinculada (HU6, RF4)"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 5, 4, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        panelFormularioReseña.add(new JLabel("Especialista:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        comboEspecialistaReseña = new JComboBox<>();
        panelFormularioReseña.add(comboEspecialistaReseña, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panelFormularioReseña.add(new JLabel("Comentario:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtComentarioReseña = new JTextField(15);
        panelFormularioReseña.add(txtComentarioReseña, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        panelFormularioReseña.add(new JLabel("Calificación:"), gbc);
        gbc.gridx = 1;
        comboEstrellas = new JComboBox<>(new Integer[]{5, 4, 3, 2, 1});
        panelFormularioReseña.add(comboEstrellas, gbc);
        
        gbc.gridx = 2;
        btnSubirFotoReseña = new JButton("Examinar Archivo...");
        panelFormularioReseña.add(btnSubirFotoReseña, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 2;
        btnEnviarReseña = new JButton("Publicar Calificación y Reseña");
        panelFormularioReseña.add(btnEnviarReseña, gbc);
        
        JPanel panelVisorEvidencia = new JPanel(new BorderLayout());
        panelVisorEvidencia.setBorder(BorderFactory.createTitledBorder("Vista Previa"));
        panelVisorEvidencia.setPreferredSize(new Dimension(180, 140));
        lblEvidenciaReseñaVisor = new JLabel("Ninguna foto cargada", SwingConstants.CENTER);
        lblEvidenciaReseñaVisor.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        panelVisorEvidencia.add(lblEvidenciaReseñaVisor, BorderLayout.CENTER);
        
        panelContenedorCritica.add(panelFormularioReseña, BorderLayout.CENTER);
        panelContenedorCritica.add(panelVisorEvidencia, BorderLayout.EAST);
        
        panel.add(scrollHistorialVisual, BorderLayout.CENTER);
        panel.add(panelContenedorCritica, BorderLayout.SOUTH);
        return panel;
    }

    private void agregarEntradaAlHistorialVisual(String texto, String rutaImagen) {
        JPanel filaItem = new JPanel(new BorderLayout(10, 5));
        filaItem.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        filaItem.setMaximumSize(new Dimension(800, 95)); 
        
        JTextArea txtLabel = new JTextArea(texto);
        txtLabel.setEditable(false);
        txtLabel.setLineWrap(true);
        txtLabel.setWrapStyleWord(true);
        txtLabel.setBackground(filaItem.getBackground());
        filaItem.add(txtLabel, BorderLayout.CENTER);

        JLabel lblImgContainer = new JLabel();
        lblImgContainer.setPreferredSize(new Dimension(100, 75));
        lblImgContainer.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblImgContainer.setHorizontalAlignment(SwingConstants.CENTER);

        File imgArchivo = new File(rutaImagen);
        if (rutaImagen != null && !rutaImagen.isEmpty() && imgArchivo.exists()) {
            ImageIcon icono = new ImageIcon(rutaImagen);
            Image imgEscalada = icono.getImage().getScaledInstance(95, 70, Image.SCALE_SMOOTH);
            lblImgContainer.setIcon(new ImageIcon(imgEscalada));
        } else {
            java.awt.image.BufferedImage imgGrafica = new java.awt.image.BufferedImage(95, 70, java.awt.image.BufferedImage.TYPE_INT_RGB);
            Graphics2D g2 = imgGrafica.createGraphics();
            g2.setColor(new Color(143, 188, 143));
            g2.fillRect(0, 0, 95, 70);
            g2.setColor(Color.WHITE);
            g2.drawString("Trabajo Foto", 12, 38);
            g2.dispose();
            lblImgContainer.setIcon(new ImageIcon(imgGrafica));
        }

        filaItem.add(lblImgContainer, BorderLayout.EAST);
        panelContenedorHistorial.add(filaItem);
        
        panelContenedorHistorial.revalidate();
        panelContenedorHistorial.repaint();
    }

    private void cargarHistorialInicialVisual() {
        panelContenedorHistorial.removeAll();
        agregarEntradaAlHistorialVisual("[01/06/2026] Laura Perez - Servicio: Corte de Cabello\nResultado: Excelente acabado degradado en Chapinero.", "");
        agregarEntradaAlHistorialVisual("[28/05/2026] Carlos Ruiz - Servicio: Manicure Premium\nResultado: Estilo semipermanente con brillos ejecutado en Fontibón (Hayuelos).", "");
    }

    private void configurarEventos() {
        btnBuscarAvanzado.addActionListener(e -> {
            String serv = (String) comboFiltroServicio.getSelectedItem();
            String loc = (String) comboFiltroLocalidad.getSelectedItem();
            
            List<Profesional> encontrados = controlador.buscarProfesionalesAvanzado(serv, loc);
            txtAreaPerfiles.setText("=== ESPECIALISTAS PARA: " + serv.toUpperCase() + " EN " + loc.toUpperCase() + " ===\n\n");
            comboProfesionalesEncontrados.removeAllItems();
            
            if (encontrados.isEmpty()) {
                txtAreaPerfiles.append("No se encontraron profesionales para esta combinación.");
                lblFotoPerfil.setText("Sin Foto");
                lblFotoPerfil.setIcon(null);
            } else {
                for (Profesional p : encontrados) {
                    txtAreaPerfiles.append("• Nombre: " + p.getNombre() + " (Profesional Verificado)\n");
                    txtAreaPerfiles.append("  Experiencia: " + p.getExperiencia() + "\n");
                    txtAreaPerfiles.append("  Zonas de atención: " + p.getZonasCobertura().toString() + "\n\n");
                    comboProfesionalesEncontrados.addItem(p.getNombre());
                }
                
                lblFotoPerfil.setText("");
                java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(140, 140, java.awt.image.BufferedImage.TYPE_INT_RGB);
                Graphics2D g2d = img.createGraphics();
                g2d.setColor(new Color(70, 130, 180)); 
                g2d.fillRect(0, 0, 140, 140);
                g2d.setColor(Color.WHITE);
                g2d.drawString("FOTO PERFIL", 30, 65);
                g2d.drawString("ESPECIALISTA", 28, 85);
                g2d.dispose();
                lblFotoPerfil.setIcon(new ImageIcon(img));
            }
        });

        btnAgendarCita.addActionListener(e -> {
            String profesionalSeleccionado = (String) comboProfesionalesEncontrados.getSelectedItem();
            String loc = (String) comboFiltroLocalidad.getSelectedItem();
            String servNombre = (String) comboFiltroServicio.getSelectedItem();
            
            if (profesionalSeleccionado == null) return;
            
            List<Profesional> listaActual = controlador.buscarProfesionalesAvanzado(servNombre, loc);
            Profesional pro = null;
            for (Profesional p : listaActual) {
                if (p.getNombre().equals(profesionalSeleccionado)) { pro = p; break; }
            }
            
            if (pro != null) {
                Servicio objetoServicio = pro.getServiciosOfrecidos().get(0);
                controlador.agendarServicioConRetorno(pro, objetoServicio, loc, mensaje -> {
                    JOptionPane.showMessageDialog(this, mensaje, "Cambio de Agenda", JOptionPane.INFORMATION_MESSAGE);
                });
                actualizarCombosYListas();
            }
        });

        btnSubirFotoReseña.addActionListener(e -> {
            JFileChooser selectorArchivos = new JFileChooser();
            selectorArchivos.setDialogTitle("Selecciona la Foto de Evidencia del Trabajo Recibido");
            selectorArchivos.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes (JPG, PNG)", "jpg", "jpeg", "png"));
            
            int resultado = selectorArchivos.showOpenDialog(this);
            if (resultado == JFileChooser.APPROVE_OPTION) {
                File archivoSeleccionado = selectorArchivos.getSelectedFile();
                rutaAbsolutaFotoUsuario = archivoSeleccionado.getAbsolutePath(); 
                
                try {
                    ImageIcon iconoOriginal = new ImageIcon(rutaAbsolutaFotoUsuario);
                    Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(160, 120, Image.SCALE_SMOOTH);
                    lblEvidenciaReseñaVisor.setText(""); 
                    lblEvidenciaReseñaVisor.setIcon(new ImageIcon(imagenEscalada)); 
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error al renderizar la vista previa.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnEnviarReseña.addActionListener(e -> {
            String profesional = (String) comboEspecialistaReseña.getSelectedItem();
            String comentario = txtComentarioReseña.getText().trim();
            int estrellas = (int) comboEstrellas.getSelectedItem();
            
            if (profesional == null || comentario.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor escribe un comentario libre.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            ReseñaFlyweightFactory.getEstrellas(estrellas).mostrarReseñaConTexto(comentario);

            String logTexto = "[NUEVA RESEÑA DE CLIENTE] Calificación: " + estrellas + " Estrellas\nComentario: \"" + comentario + "\" (Especialista: " + profesional + ")";
            agregarEntradaAlHistorialVisual(logTexto, rutaAbsolutaFotoUsuario);

            String nombreArchivoLog = (rutaAbsolutaFotoUsuario.isEmpty()) ? "Sin foto" : new File(rutaAbsolutaFotoUsuario).getName();
            controlador.agregarAlHistorial(logTexto + " | Archivo cargado: " + nombreArchivoLog);
            
            txtComentarioReseña.setText("");
            rutaAbsolutaFotoUsuario = "";
            lblEvidenciaReseñaVisor.setIcon(null);
            lblEvidenciaReseñaVisor.setText("Ninguna foto cargada");

            SwingUtilities.invokeLater(() -> {
                JScrollBar vertical = scrollHistorialVisual.getVerticalScrollBar();
                vertical.setValue(vertical.getMaximum());
            });
            
            JOptionPane.showMessageDialog(this, "¡Tu reseña gráfica se ha incrustado de manera fija en el Historial!", "Publicado", JOptionPane.INFORMATION_MESSAGE);
        });

   
        btnCompletarCita.addActionListener(e -> {
            int index = listaCitasUI.getSelectedIndex();
            if (index != -1) {
                Cita cita = controlador.getCitasActivas().get(index);
                try {
                    cita.completarServicio();
                    
                  
                    String itemTexto = listaCitasUI.getSelectedValue();
                    
                 
                    double precioBase = 45000.0; 
                    String tipoServicio = "Servicio de Estética";
                    
                    if (itemTexto.contains("Corte de Cabello")) {
                        precioBase = 35000.0;
                        tipoServicio = "Corte de Cabello";
                    } else if (itemTexto.contains("Manicure Premium")) {
                        precioBase = 48000.0;
                        tipoServicio = "Manicure Premium";
                    } else if (itemTexto.contains("Maquillaje Social")) {
                        precioBase = 70000.0;
                        tipoServicio = "Maquillaje Social";
                    }


                    boolean marcaAplicada = itemTexto.contains("Hayuelos") || itemTexto.contains("Chapinero");
                    double descuento = marcaAplicada ? (precioBase * 0.10) : 0.0;
                    double totalCobrado = precioBase - descuento;
                    
                    String recibo = String.format(
                        "=== RECIBO DE PAGO EMITIDO ===\n\n" +
                        "• Cita Procesada: %s\n" +
                        "• Precio Base (%s): $%s COP\n" +
                        "• Convenio de Marca Aliada: %s\n" +
                        "----------------------------------------------\n" +
                        "• TOTAL NETO A COBRAR: $%s COP",
                        tipoServicio,
                        tipoServicio,
                        precioBase,
                        (marcaAplicada ? "Sí Aplica (10% Desc. Alianza L'Oréal)" : "No Aplica (Tarifa Estándar)"),
                        totalCobrado
                    );
                    
                    JOptionPane.showMessageDialog(this, recibo, "Servicio Completado - Caja Móvil", JOptionPane.INFORMATION_MESSAGE);
                    actualizarCombosYListas();
                    
                } catch (Exception ex) { 
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Proceso", JOptionPane.ERROR_MESSAGE); 
                }
            } else {
                JOptionPane.showMessageDialog(this, "Por favor, selecciona una cita de la lista para completarla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnCancelarCita.addActionListener(e -> {
            int index = listaCitasUI.getSelectedIndex();
            if (index != -1) {
                Cita cita = controlador.getCitasActivas().get(index);
                try {
                    cita.cancelarCita();
                    actualizarCombosYListas();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
            }
        });
    }

    
    private void actualizarCombosYListas() {
        modeloListaCitas.clear();
        List<Cita> lista = controlador.getCitasActivas();
        for (Cita c : lista) {
            modeloListaCitas.addElement("Servicio: " + c.getServicio().getNombre() + " | Zona: " + c.getBarrioCliente());
        }
        
        comboEspecialistaReseña.removeAllItems();
        comboEspecialistaReseña.addItem("Laura Perez");
        comboEspecialistaReseña.addItem("Carlos Ruiz");
        comboEspecialistaReseña.addItem("Diana Mendoza");
    }
}