package vista.menus;

import controlador.arbol.ControladorArbol;
import controlador.archivo.ControladorArchivo;
import controlador.pariente.ControladorPariente;
import controlador.solicitud.ControladorSolicitud;
import modelo.arbol.Arbol;
import modelo.arbol.NodoArbol;
import modelo.archivo.Archivo;
import modelo.archivo.NodoArchivo;
import modelo.pariente.NodoPariente;
import modelo.pariente.Pariente;
import modelo.retroalimentacion.NodoRetroalimentacion;
import modelo.retroalimentacion.Retroalimentacion;
import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;
import utilidades.Constantes;
import controlador.retroalimentacion.ControladorRetroalimentacion;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class menuAdminVentana extends JInternalFrame {
    private JPanel menuAdminVentana;
    private JTextArea jtaQuejasSugerencias;
    private JButton jbnEnviarQuejasSugerencias;
    private JLabel jlbTitulo;
    private JLabel jlbRetroalimentacion;
    private JLabel jlbSolicitudes;
    private JMenuBar jmbPariente;
    private JList<String> jlsBuzonQuejasSugerencias;
    private JList<String> jlsSolicitudes;
    private JButton jbnAutorizar;
    private JButton jbnDenegar;
    private JButton jbnEliminar;
    private String usuarioIDLoggeado;
    private Retroalimentacion retroalimentacion;
    private DefaultListModel<String> listModelSugerencias;
    private DefaultListModel<String> listModelSolicitudes;

    public menuAdminVentana(Solicitud solicitud, Retroalimentacion retroalimentacion,
                            String usuarioIDLoggeado, Pariente parientes, Arbol arboles, Archivo archivos) {
        this.usuarioIDLoggeado = usuarioIDLoggeado;
        this.retroalimentacion = retroalimentacion;
        this.listModelSugerencias = new DefaultListModel<>();
        this.listModelSolicitudes = new DefaultListModel<>();

        setTitle("Buzón de Quejas y Sugerencias / Solicitudes");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(menuAdminVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/administrador.png"));
        this.setFrameIcon(new ImageIcon(icon));

        jlsBuzonQuejasSugerencias.setModel(listModelSugerencias);
        jlsSolicitudes.setModel(listModelSolicitudes);
        cargarRetroalimentacionesPendientes(solicitud);

        jlsBuzonQuejasSugerencias.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    jlsSolicitudes.clearSelection();
                }
            }
        });

        jlsSolicitudes.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    jlsBuzonQuejasSugerencias.clearSelection();
                }
            }
        });

        jbnAutorizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarEstadoRetroalimentacion("Autorizado", solicitud, parientes, arboles, archivos);
            }
        });

        jbnDenegar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cambiarEstadoRetroalimentacion("Denegado", solicitud, parientes, arboles, archivos);
            }
        });

        jbnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarRetroalimentacionYSolicitud(solicitud);
            }
        });

        // Iconos de los botones
        jbnAutorizar.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/aceptar.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnAutorizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jbnDenegar.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/denegar.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnDenegar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jbnEliminar.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/papelera.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void eliminarRetroalimentacionYSolicitud(Solicitud solicitudes) {
        String selectedValue = jlsBuzonQuejasSugerencias.getSelectedValue();
        boolean isSolicitud = false;
        if (selectedValue == null) {
            selectedValue = jlsSolicitudes.getSelectedValue();
            isSolicitud = true;
        }
        if (selectedValue != null) {
            String id = selectedValue.split(":")[0];
            if (isSolicitud) {
                solicitudes.eliminarSolicitud(id);
                JOptionPane.showMessageDialog(this, "Solicitud eliminada exitosamente.");
            } else {
                retroalimentacion.eliminarRetroalimentacion(id);
                JOptionPane.showMessageDialog(this, "Retroalimentación eliminada exitosamente.");
            }
            guardarRetroalimentacionYSolicitud(solicitudes);
            cargarRetroalimentacionesPendientes(solicitudes);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una retroalimentación " +
                    "o solicitud de la lista.");
        }
    }

    private void cargarRetroalimentacionesPendientes(Solicitud solicitudes) {
        listModelSugerencias.clear();
        listModelSolicitudes.clear();
        NodoRetroalimentacion nodoRetroalimentacion = retroalimentacion.getRetroalimentacion();
        while (nodoRetroalimentacion != null) {
            if ("Pendiente".equals(nodoRetroalimentacion.getRetroalimentacionEstado())) {
                listModelSugerencias.addElement(nodoRetroalimentacion.getRetroalimentacionID() + ": " + nodoRetroalimentacion.getRetroalimentacion());
            }
            nodoRetroalimentacion = nodoRetroalimentacion.getSiguiente();
        }

        NodoSolicitud nodoSolicitud = solicitudes.getSolicitud();
        while (nodoSolicitud != null) {
            if ("Pendiente".equals(nodoSolicitud.getSolicitudEstado())) {
                listModelSolicitudes.addElement(nodoSolicitud.getSolicitudID() + ": " + nodoSolicitud.getSolicitudTipo());
            }
            nodoSolicitud = nodoSolicitud.getSiguiente();
        }
    }

    private void cambiarEstadoRetroalimentacion(String nuevoEstado, Solicitud solicitudes, Pariente parientes, Arbol arboles, Archivo archivos) {
        String selectedValue = jlsBuzonQuejasSugerencias.getSelectedValue();
        if (selectedValue == null) {
            selectedValue = jlsSolicitudes.getSelectedValue();
        }
        if (selectedValue != null) {
            String retroalimentacionID = selectedValue.split(":")[0];
            solicitudes.actualizarEstadoSolicitud(retroalimentacionID, nuevoEstado);
            retroalimentacion.actualizarEstadoRetroalimentacion(retroalimentacionID, nuevoEstado);
            if ("Autorizado".equals(nuevoEstado)) {
                String solicitudID = selectedValue.split(":")[0];
                String solicitud = solicitudes.obtenerSolicitudPorID(solicitudID);
                if (solicitud != null) {
                    String[] parts = solicitud.split("#");
                    String actionType = selectedValue.split(": ")[1];

                    switch (actionType) {
                        case "Añadir Archivo":
                            crearArchivo(parts, archivos);
                            break;
                        case "Eliminar Archivo":
                            eliminarArchivo(archivos);
                            break;
                        case "Añadir Pariente":
                            crearPariente(parts, parientes);
                            break;
                        case "Eliminar Pariente":
                            eliminarPariente(parientes);
                            break;
                        case "Añadir Árbol":
                            crearArbol(parts, arboles);
                            break;
                        case "Eliminar Árbol":
                            eliminarArbol(arboles);
                            break;
                        default:
                            JOptionPane.showMessageDialog(this, "Acción desconocida.", "Error", JOptionPane.ERROR_MESSAGE);
                            break;
                    }
                }
            }
            System.out.println("Estado de retroalimentación actualizado.");
            guardarRetroalimentacionYSolicitud(solicitudes);
            cargarRetroalimentacionesPendientes(solicitudes);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una retroalimentación o solicitud de la lista.");
        }
    }

    private void guardarRetroalimentacionYSolicitud(Solicitud solicitudes) {
        try {
            // Save Retroalimentacion
            Path retroalimentacionPath = Paths.get(Constantes.BASE_DIRECTORY, "Retroalimentacion.json").normalize();
            if (!retroalimentacionPath.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorRetroalimentacion.serializarRetroalimentacion(retroalimentacion, retroalimentacionPath.toString());

            // Save Solicitud
            Path solicitudPath = Paths.get(Constantes.BASE_DIRECTORY, "Solicitudes.json").normalize();
            if (!solicitudPath.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorSolicitud.serializarSolicitud(solicitudes, solicitudPath.toString());

        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se guardó la retroalimentación o la solicitud.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void crearArchivo(String[] parts, Archivo archivos) {
        String archivoID = parts[0];
        String archivoTipo = parts[1];
        String archivoSubidoPor = parts[2];
        int diaSubida = Integer.parseInt(parts[3]);
        String mesSubida = parts[4];
        int anioSubida = Integer.parseInt(parts[5]);
        String archivoParienteID = parts[6];
        NodoArchivo nuevoArchivo = new NodoArchivo(archivoID, archivoTipo, archivoSubidoPor, diaSubida, mesSubida, anioSubida, archivoParienteID);
        archivos.encolarArchivo(nuevoArchivo);
        try {
            Path path = Paths.get(Constantes.BASE_DIRECTORY, "Archivos.json").normalize();
            if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorArchivo.serializarArchivo(archivos, path.toString());
            JOptionPane.showMessageDialog(null, "Archivo creado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo crear el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarArchivo(Archivo archivos) {
        archivos.desencolarArchivo();
        try {
            Path path = Paths.get(Constantes.BASE_DIRECTORY, "Archivos.json").normalize();
            if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorArchivo.serializarArchivo(archivos, path.toString());
            JOptionPane.showMessageDialog(null, "Primer archivo de la cola eliminado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo eliminar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void crearPariente(String[] parts, Pariente parientes) {
        String parienteNombreID = parts[0];
        String parienteNombreCompleto = parts[1];
        int parienteDiaNacimiento = Integer.parseInt(parts[2]);
        String parienteMesNacimiento = parts[3];
        int parienteAnioNacimiento = Integer.parseInt(parts[4]);
        int parienteDiaFallecimiento = Integer.parseInt(parts[5]);
        String parienteMesFallecimiento = parts[6];
        int parienteAnioFallecimiento = Integer.parseInt(parts[7]);
        String parienteUbicacionEntierro = parts[8];
        String parienteUbicacionCementerio = parts[9];

        NodoPariente nuevoPariente = new NodoPariente(parienteNombreID, parienteNombreCompleto, parienteDiaNacimiento,
                parienteMesNacimiento, parienteAnioNacimiento, parienteDiaFallecimiento, parienteMesFallecimiento,
                parienteAnioFallecimiento, parienteUbicacionEntierro, parienteUbicacionCementerio);
        parientes.encolarPariente(nuevoPariente);

        try {
            Path path = Paths.get(Constantes.BASE_DIRECTORY, "Parientes.json").normalize();
            if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorPariente.serializarPariente(parientes, path.toString());
            JOptionPane.showMessageDialog(null, "Pariente creado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo crear el pariente.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarPariente(Pariente parientes) {
        parientes.desencolarPariente();
        try {
            Path path = Paths.get(Constantes.BASE_DIRECTORY, "Parientes.json").normalize();
            if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorPariente.serializarPariente(parientes, path.toString());
            JOptionPane.showMessageDialog(null, "Primer pariente de la cola eliminado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo eliminar el pariente.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void crearArbol(String[] parts, Arbol arboles) {
        String arbolNombreID = parts[0];
        String arbolTipo = parts[1];
        int arbolDiaPlantado = Integer.parseInt(parts[2]);
        String arbolMesPlantado = parts[3];
        int arbolAnioPlantado = Integer.parseInt(parts[4]);
        String arbolEdad = parts[5];
        String arbolEstado = parts[6];
        String arbolPariente = parts[7];

        NodoArbol nuevoArbol = new NodoArbol(arbolNombreID, arbolTipo, arbolDiaPlantado, arbolMesPlantado, arbolAnioPlantado, arbolEdad, arbolEstado, arbolPariente);
        arboles.encolarArbol(nuevoArbol);

        try {
            Path path = Paths.get(Constantes.BASE_DIRECTORY, "Arboles.json").normalize();
            if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorArbol.serializarArbol(arboles, path.toString());
            JOptionPane.showMessageDialog(null, "Árbol creado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo crear el árbol.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarArbol(Arbol arboles) {
        arboles.desencolarArbol();

        try {
            Path path = Paths.get(Constantes.BASE_DIRECTORY, "Arboles.json").normalize();
            if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                throw new SecurityException("Invalid file path");
            }
            ControladorArbol.serializarArbol(arboles, path.toString());
            JOptionPane.showMessageDialog(null, "Primer árbol de la cola eliminado exitosamente.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo eliminar el árbol.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}