package vista.formularios;

import controlador.pariente.ControladorPariente;
import controlador.solicitud.ControladorSolicitud;
import modelo.pariente.NodoPariente;
import modelo.pariente.Pariente;
import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;
import utilidades.ComprobarID;
import utilidades.Constantes;
import utilidades.GenerarID;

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

public class parienteVentana extends JInternalFrame{
    private JPanel parienteVentana;
    private JTextField jtfNombre;
    private JComboBox jcbMesN;
    private JComboBox jcbAnioN;
    private JComboBox jcbDiaN;
    private JTextArea jtaAyuda;
    private JComboBox jcbDiaF;
    private JComboBox jcbAnioF;
    private JComboBox jcbMesF;
    private JTextField jtfParienteZonaEntierro;
    private JTextField jtfParienteUbicacionCementerio;
    private JLabel jlbTitulo;
    private JLabel jlbParienteID;
    private JLabel jlbParienteNombre;
    private JLabel jlbParienteFechaNacimiento;
    private JTextField jtfParienteID;
    private JLabel jlbParienteZonaEntierro;
    private JLabel jlbParienteUbicacionCementerio;
    private JButton jbnRegistrarPariente;

    private Pariente parientes;

    public parienteVentana(int motivoAcceso, JFrame menuVentana, Pariente parientes, String parienteID,
                           String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {
        this.parientes = parientes;

        setTitle("Añadir Pariente");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(parienteVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/crear.png"));
        this.setFrameIcon(new ImageIcon(icon));

        if(motivoAcceso != 0){
            limpiarCampos();
            setTitle("Ver Pariente");
            jlbTitulo.setText("Ver Pariente");
            jbnRegistrarPariente.setVisible(false);
            jtfParienteID.setEditable(false);
            jtfNombre.setEditable(false);
            jcbDiaN.setEnabled(false);
            jcbMesN.setEnabled(false);
            jcbAnioN.setEnabled(false);
            jcbDiaF.setEnabled(false);
            jcbMesF.setEnabled(false);
            jcbAnioF.setEnabled(false);
            jtfParienteZonaEntierro.setEditable(false);
            jtfParienteUbicacionCementerio.setEditable(false);

            cargarDatosPariente(parientes, parienteID);
        } else{
            limpiarCampos();
            setTitle("Añadir Pariente");
            jlbTitulo.setText("Añadir Pariente");
            jbnRegistrarPariente.setVisible(true);
        }


        jbnRegistrarPariente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearPariente(usuarioRol, usuarioIDLoggeado, solicitudes);
            }
        });
        jtfParienteID.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                validarCamposDeNumeros(jtfParienteID, e, 10);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfNombre.requestFocus();
                }
            }
        });
        jtfNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                validarCamposDeLetras(jtfNombre, e, 50);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfParienteUbicacionCementerio.requestFocus();
                }
            }
        });
        jtfParienteZonaEntierro.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfParienteUbicacionCementerio.requestFocus();
                }
            }
        });

        jtaAyuda.setText("Para añadir a un pariente, por favor llene los campos solicitados."
        );
        jtaAyuda.setLineWrap(true);
        jtaAyuda.setWrapStyleWord(true);
        jtaAyuda.setFont(new Font("Consolas", Font.PLAIN, 10));

        // Iconos de los botones
        jbnRegistrarPariente.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/paloma.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnRegistrarPariente.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void crearPariente(String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {

        if (usuarioRol.equals("ADMIN")) {
            // Código existente para crear pariente
            String parienteID = jtfParienteID.getText();
            String parienteNombre = jtfNombre.getText();
            int diaNacimiento = Integer.parseInt(Objects.requireNonNull(jcbDiaN.getSelectedItem()).toString());
            String mesNacimiento = Objects.requireNonNull(jcbMesN.getSelectedItem()).toString();
            int anioNacimiento = Integer.parseInt(Objects.requireNonNull(jcbAnioN.getSelectedItem()).toString());
            int diaFallecimiento = Integer.parseInt(Objects.requireNonNull(jcbDiaF.getSelectedItem()).toString());
            String mesFallecimiento = Objects.requireNonNull(jcbMesF.getSelectedItem()).toString();
            int anioFallecimiento = Integer.parseInt(Objects.requireNonNull(jcbAnioF.getSelectedItem()).toString());
            String zonaEntierro = jtfParienteZonaEntierro.getText();
            String ubicacionCementerio = jtfParienteUbicacionCementerio.getText();

            ComprobarID comprobarID = new ComprobarID();
            boolean IDExists = comprobarID.comprobarParienteID(parientes, parienteID);

            if (IDExists) {
                jtfParienteID.setText("");
                JOptionPane.showMessageDialog(this, "El ID de pariente ya existe. " +
                        "Por favor, ingrese un ID diferente", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                NodoPariente nuevoPariente = new NodoPariente(parienteID, parienteNombre, diaNacimiento, mesNacimiento,
                        anioNacimiento, diaFallecimiento, mesFallecimiento, anioFallecimiento, zonaEntierro,
                        ubicacionCementerio);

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
                    JOptionPane.showMessageDialog(null, "No se pudo crear el pariente.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (usuarioRol.equals("USUARIO")) {
            // Generar solicitud para crear pariente
            GenerarID generador = new GenerarID();
            String solicitudID = generador.generarID();
            String solicitudTipo = "Añadir Pariente";
            String solicitud = jtfParienteID.getText() + "#" + jtfNombre.getText() + "#" +
                    Integer.parseInt(Objects.requireNonNull(jcbDiaN.getSelectedItem()).toString()) + "#" +
                    Objects.requireNonNull(jcbMesN.getSelectedItem()) + "#" +
                    Integer.parseInt(Objects.requireNonNull(jcbAnioN.getSelectedItem()).toString()) + "#" +
                    Integer.parseInt(Objects.requireNonNull(jcbDiaF.getSelectedItem()).toString()) + "#" +
                    Objects.requireNonNull(jcbMesF.getSelectedItem()) + "#" +
                    Integer.parseInt(Objects.requireNonNull(jcbAnioF.getSelectedItem()).toString()) + "#" +
                    jtfParienteZonaEntierro.getText() + "#" +
                    jtfParienteUbicacionCementerio.getText();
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
                JOptionPane.showMessageDialog(null, "Solicitud de creación de pariente enviada exitosamente.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "No se pudo enviar la solicitud de creación de pariente.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarDatosPariente(Pariente parientes, String parienteID) {
        String parienteDatos = parientes.obtenerPariente(parienteID);
        if(!parienteDatos.isEmpty()){
            String[] datos = parienteDatos.split(",");
            jtfParienteID.setText(datos[0]);
            jtfNombre.setText(datos[1]);
            jcbDiaN.setSelectedItem(datos[2]);
            jcbMesN.setSelectedItem(datos[3]);
            jcbAnioN.setSelectedItem(datos[4]);
            jcbDiaF.setSelectedItem(datos[5]);
            jcbMesF.setSelectedItem(datos[6]);
            jcbAnioF.setSelectedItem(datos[7]);
            jtfParienteZonaEntierro.setText(datos[8]);
            jtfParienteUbicacionCementerio.setText(datos[9]);
        }
    }

    public void limpiarCampos(){
        jtfNombre.setText("");
        jcbDiaN.setSelectedIndex(0);
        jcbMesN.setSelectedIndex(0);
        jcbAnioN.setSelectedIndex(0);
        jcbDiaF.setSelectedIndex(0);
        jcbMesF.setSelectedIndex(0);
        jcbAnioF.setSelectedIndex(0);
        jtfParienteZonaEntierro.setText("");
        jtfParienteUbicacionCementerio.setText("");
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
