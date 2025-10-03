package vista.formularios;

import controlador.arbol.ControladorArbol;
import controlador.retroalimentacion.ControladorRetroalimentacion;
import modelo.retroalimentacion.NodoRetroalimentacion;
import modelo.retroalimentacion.Retroalimentacion;
import utilidades.ComprobarID;
import utilidades.Constantes;
import utilidades.GenerarID;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class buzonQuejasSugerenciasVentana extends JInternalFrame{
    private JPanel buzonQuejasSugerenciasVentana;
    private JTextArea jtaQuejasSugerencias;
    private JButton jbnEnviarQuejasSugerencias;
    private JLabel jlbTitulo;
    private JMenuBar jmbPariente;

    public buzonQuejasSugerenciasVentana(Retroalimentacion retroalimentacion, String usuarioIDLoggeado) {

        setTitle("Buzón de Quejas y Sugerencias / Solicitudes");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(buzonQuejasSugerenciasVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/buzon.png"));
        this.setFrameIcon(new ImageIcon(icon));


        jbnEnviarQuejasSugerencias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enviarQuejasSugerencias(retroalimentacion, usuarioIDLoggeado);
            }
        });

        // Icono del boton
        jbnEnviarQuejasSugerencias.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/carta.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnEnviarQuejasSugerencias.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void enviarQuejasSugerencias(Retroalimentacion retroalimentacion, String usuarioIDLoggeado) {

        GenerarID generador = new GenerarID();
        String retroalimentacionID = generador.generarID();
        String quejasSugerencias = jtaQuejasSugerencias.getText();
        String retroalimentacionEstado = "Pendiente";
        String retroalimentacionUsuarioID = usuarioIDLoggeado;

        ComprobarID comprobarID = new ComprobarID();
        boolean IDExists = comprobarID.comprobarRetroalimentacion(retroalimentacion, retroalimentacionID);

        if (IDExists){
            JOptionPane.showMessageDialog(null, "El ID de la retroalimentación ya existe. " +
                    "Por favor, inténtelo de nuevo.");
        } else {
            NodoRetroalimentacion nodoRetroalimentacion = new NodoRetroalimentacion(retroalimentacionID,
                    quejasSugerencias, retroalimentacionEstado, retroalimentacionUsuarioID);

            retroalimentacion.agregarRetroalimentacion(nodoRetroalimentacion);
            try {
                Path path = Paths.get(Constantes.BASE_DIRECTORY, "Retroalimentacion.json").normalize();
                if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                    throw new SecurityException("Invalid file path");
                }
                ControladorRetroalimentacion.serializarRetroalimentacion(retroalimentacion, path.toString());
                JOptionPane.showMessageDialog(null, "Retroalimentación creada exitosamente.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "No se guardó la retroalimentación.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            limpiarVentana();

        }
    }

    public void limpiarVentana() {
        jtaQuejasSugerencias.setText("");
    }
}
