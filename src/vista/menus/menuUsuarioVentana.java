package vista.menus;

import modelo.retroalimentacion.NodoRetroalimentacion;
import modelo.retroalimentacion.Retroalimentacion;
import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;

import javax.swing.*;
import java.awt.*;

public class menuUsuarioVentana extends JInternalFrame {
    private JPanel menuUsuarioVentana;
    private JLabel jlbDenegaciones;
    private JLabel jlbAprobaciones;
    private JList<String> jlsAprobaciones;
    private JList<String> jlsDenegaciones;
    private JTextField jtfDatos;
    private JLabel jlbDatos;
    private JTable jtblDatos;
    private DefaultListModel<String> aprobacionesModel;
    private DefaultListModel<String> denegacionesModel;
    private Retroalimentacion retroalimentacion;
    private String usuarioIDLoggeado;

    public menuUsuarioVentana(Retroalimentacion retroalimentacion, String usuarioIDLoggeado, Solicitud solicitudes) {
        this.retroalimentacion = retroalimentacion;
        this.usuarioIDLoggeado = usuarioIDLoggeado;
        this.aprobacionesModel = new DefaultListModel<>();
        this.denegacionesModel = new DefaultListModel<>();

        setTitle("Menú Usuario");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(menuUsuarioVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/usuario.png"));
        this.setFrameIcon(new ImageIcon(icon));

        jlsAprobaciones.setModel(aprobacionesModel);
        jlsDenegaciones.setModel(denegacionesModel);

        cargarAprobacionesYDenegaciones(solicitudes);
    }

    private void cargarAprobacionesYDenegaciones(Solicitud solicitudes) {
        aprobacionesModel.clear();
        denegacionesModel.clear();
        NodoRetroalimentacion nodoRetroalimentacion = retroalimentacion.getRetroalimentacion();
        while (nodoRetroalimentacion != null) {
            if (nodoRetroalimentacion.getRetroalimentacionUsuarioID().equals(usuarioIDLoggeado)) {
                if ("Autorizado".equals(nodoRetroalimentacion.getRetroalimentacionEstado())) {
                    aprobacionesModel.addElement(nodoRetroalimentacion.getRetroalimentacionID() + ": " + nodoRetroalimentacion.getRetroalimentacion());
                } else if ("Denegado".equals(nodoRetroalimentacion.getRetroalimentacionEstado())) {
                    denegacionesModel.addElement(nodoRetroalimentacion.getRetroalimentacionID() + ": " + nodoRetroalimentacion.getRetroalimentacion());
                }
            }
            nodoRetroalimentacion = nodoRetroalimentacion.getSiguiente();
        }

        NodoSolicitud nodoSolicitud = solicitudes.getSolicitud();
        while (nodoSolicitud != null) {
            if (nodoSolicitud.getSolicitudUsuarioID().equals(usuarioIDLoggeado)) {
                if ("Autorizado".equals(nodoSolicitud.getSolicitudEstado())) {
                    aprobacionesModel.addElement(nodoSolicitud.getSolicitudID() + ": " + nodoSolicitud.getSolicitudTipo());
                } else if ("Denegado".equals(nodoSolicitud.getSolicitudEstado())) {
                    denegacionesModel.addElement(nodoSolicitud.getSolicitudID() + ": " + nodoSolicitud.getSolicitudTipo());
                }
            }
            nodoSolicitud = nodoSolicitud.getSiguiente();
        }
    }
}