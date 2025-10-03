package vista.formularios;

import controlador.archivo.ControladorArchivo;
import controlador.solicitud.ControladorSolicitud;
import modelo.archivo.Archivo;
import modelo.archivo.NodoArchivo;
import modelo.pariente.NodoPariente;
import modelo.pariente.Pariente;
import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;
import utilidades.ComprobarID;
import utilidades.Constantes;
import utilidades.GenerarID;
import vista.contenedores.menuVentana;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

public class archivosVentana extends JInternalFrame {
    private JTextField jtfArchivoID;
    private JTextField jtfArchivoTipo;
    private JTextField jtfArchivoSubidoPor;
    private JComboBox jcbAnio;
    private JComboBox jcbDia;
    private JComboBox jcbMes;
    private JTextArea jtaAyuda;
    private JPanel archivosVentana;
    private JLabel jlbTitulo;
    private JLabel jlbArchivoID;
    private JLabel jlbArchivoTipo;
    private JLabel jlbArchivoSubidoPor;
    private JLabel jlbArchivoPariente;
    private JButton jbnAgregarArchivo;
    private JButton jbnInformacionPariente;
    private JComboBox jcbArchivoPariente;

    private menuVentana menuVentana;

    public archivosVentana(int motivoAcceso, JFrame menuVentana, Archivo archivos,
                           Pariente parientes, String archivoID, String usuarioRol,
                           String  usuarioIDLoggeado, Solicitud solicitudes) {

        setTitle("Agregar Archivo");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(archivosVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/crear.png"));
        this.setFrameIcon(new ImageIcon(icon));

        jtfArchivoSubidoPor.setText(usuarioIDLoggeado);

        if (motivoAcceso != 0) {
            limpiarCampos();
            setTitle("Ver Archivo");
            jlbTitulo.setText("Ver Archivo");
            jbnAgregarArchivo.setVisible(false);
            jtfArchivoID.setEditable(false);
            jtfArchivoTipo.setEditable(false);
            jtfArchivoSubidoPor.setEditable(false);
            jcbDia.setEnabled(false);
            jcbMes.setEnabled(false);
            jcbAnio.setEnabled(false);
            jcbArchivoPariente.setEditable(false);

            cargarDatosArchivo(archivos, archivoID);
        } else {
            limpiarCampos();
            cargarParientes(parientes);
            setTitle("Agregar Archivo");
            jlbTitulo.setText("Agregar Archivo");
            jbnAgregarArchivo.setVisible(true);
        }

        jbnAgregarArchivo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearArchivo(archivos, usuarioRol, usuarioIDLoggeado, solicitudes);
            }
        });
        jbnInformacionPariente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarParienteSeleccionado(parientes, usuarioRol, usuarioIDLoggeado, solicitudes);
            }
        });
        jtfArchivoID.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                validarCamposDeNumeros(jtfArchivoID, e, 10);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfArchivoTipo.requestFocus();
                }
            }
        });
        jtfArchivoTipo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                validarCamposDeLetras(jtfArchivoTipo, e, 20);
            }
        });
        jtaAyuda.setText("Para agregar un archivo, ingrese los datos solicitados y haga clic en el botón 'Agregar Archivo'.\n" +
                "Si desea ver la información de un pariente, seleccione el ID del pariente y haga clic en el botón 'Información Pariente'."
        );
        jtaAyuda.setLineWrap(true);
        jtaAyuda.setWrapStyleWord(true);
        jtaAyuda.setFont(new Font("Consolas", Font.PLAIN, 10));

        // Iconos de los botones
        jbnAgregarArchivo.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/crear.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnAgregarArchivo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        jbnInformacionPariente.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/familia.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnInformacionPariente.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void crearArchivo(Archivo archivos, String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {
        String archivoID = jtfArchivoID.getText();
        String archivoTipo = jtfArchivoTipo.getText();
        int diaSubida = Integer.parseInt(Objects.requireNonNull(jcbDia.getSelectedItem()).toString());
        String mesSubida = Objects.requireNonNull(jcbMes.getSelectedItem()).toString();
        int anioSubida = Integer.parseInt(Objects.requireNonNull(jcbAnio.getSelectedItem()).toString());
        String archivoParienteID = Objects.requireNonNull(jcbArchivoPariente.getSelectedItem()).toString();

        if (usuarioRol.equals("ADMIN")) {
            ComprobarID comprobarID = new ComprobarID();
            boolean IDExists = comprobarID.comprobarArchivoID(archivos, archivoID);

            if (IDExists) {
                jtfArchivoID.setText("");
                JOptionPane.showMessageDialog(this, "El ID de archivo ya existe. " +
                        "Por favor, ingrese un ID diferente", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                NodoArchivo nuevoArchivo = new NodoArchivo(archivoID, archivoTipo, usuarioIDLoggeado, diaSubida, mesSubida, anioSubida, archivoParienteID);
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
                    JOptionPane.showMessageDialog(null, "No se pudo crear el archivo.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (usuarioRol.equals("USUARIO")) {
            GenerarID generador = new GenerarID();
            String solicitudID = generador.generarID();
            String solicitudTipo = "Añadir Archivo";
            String solicitud = archivoID + "#" + archivoTipo + "#" + usuarioIDLoggeado + "#" + diaSubida + "#"
                    + mesSubida + "#" + anioSubida + "#" + archivoParienteID;
            String solicitudEstado = "Pendiente";
            String solicitudUsuarioID = usuarioIDLoggeado;

            NodoSolicitud nuevaSolicitud = new NodoSolicitud(solicitudID, solicitudTipo, solicitud, solicitudEstado, solicitudUsuarioID);
            solicitudes.agregarSolicitud(nuevaSolicitud);

            try {
                Path path = Paths.get(Constantes.BASE_DIRECTORY, "Solicitudes.json").normalize();
                if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                    throw new SecurityException("Invalid file path");
                }
                ControladorSolicitud.serializarSolicitud(solicitudes, path.toString());
                JOptionPane.showMessageDialog(null, "Solicitud de creación de archivo enviada exitosamente.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "No se pudo enviar la solicitud de creación de archivo.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private void cargarDatosArchivo(Archivo archivos, String archivoID) {
        String archivoDatos = archivos.obtenerArchivo(archivoID);
        if (!archivoDatos.isEmpty()) {
            String[] datos = archivoDatos.split(",");
            jtfArchivoID.setText(datos[0]);
            jtfArchivoTipo.setText(datos[1]);
            jtfArchivoSubidoPor.setText(datos[2]);
            jcbDia.setSelectedItem(datos[3]);
            jcbMes.setSelectedItem(datos[4]);
            jcbAnio.setSelectedItem(datos[5]);
            jcbArchivoPariente.setSelectedItem(datos[6]);
        }
    }

    private void cargarParientes(Pariente parientes) {
        jcbArchivoPariente.removeAllItems();
        String[] parienteIDs = parientes.obtenerTodosParientesIDs();
        for (String id : parienteIDs) {
            jcbArchivoPariente.addItem(id);
        }
    }

    private void buscarParienteSeleccionado(Pariente parientes, String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {
        String parienteID = (String) jcbArchivoPariente.getSelectedItem();

        // Verify if the selected ID is valid
        if (parienteID != null && !parienteID.isEmpty()) {
            // Search for the relative with the selected ID
            NodoPariente pariente = parientes.recorrerParientes(parienteID);

            // If the relative does not exist, show an error message
            if (pariente == null) {
                JOptionPane.showMessageDialog(null, "El pariente con el ID ingresado no existe.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                // If the relative exists, open the form to modify it
                JOptionPane.showMessageDialog(null, "Pariente encontrado.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                parienteVentana parienteVentana = new parienteVentana(5, menuVentana, parientes,
                        parienteID, usuarioRol, usuarioIDLoggeado, solicitudes);
                menuVentana.desktopPane.add(parienteVentana);
                parienteVentana.setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe ingresar un ID de pariente.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void limpiarCampos() {
        jtfArchivoID.setText("");
        jtfArchivoTipo.setText("");
        jcbDia.setSelectedIndex(0);
        jcbMes.setSelectedIndex(0);
        jcbAnio.setSelectedIndex(0);
        jcbArchivoPariente.setSelectedIndex(0);
    }

    public void validarCamposDeNumeros(JTextField field, KeyEvent e, int numberCapacity) {
        char number = e.getKeyChar();
        if (field.getText().length() == numberCapacity) {
            e.consume();
        }

        if (!Character.isDigit(number) && number != '.') {
            e.consume();
        }

        if (number == '.' && field.getText().contains(".")) {
            e.consume();
        }

    }

    public void validarCamposDeLetras(JTextField field, KeyEvent e, int letterCapacity) {
        char letter = e.getKeyChar();
        if (field.getText().length() == letterCapacity) {
            e.consume();
        }

        if (!Character.isLetter(letter) && letter != ' ') {
            e.consume();
        }

    }
}
