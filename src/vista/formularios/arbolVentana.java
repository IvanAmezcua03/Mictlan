package vista.formularios;

import controlador.arbol.ControladorArbol;
import controlador.solicitud.ControladorSolicitud;
import modelo.arbol.Arbol;
import modelo.arbol.NodoArbol;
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

public class arbolVentana extends JInternalFrame{
    private JTextField jtfArbolID;
    private JLabel jlbArbolID;
    private JComboBox jcbArbolTipo;
    private JLabel jlbArbolTipo;
    private JLabel jlbArbolFechaPlantacion;
    private JLabel jlbArbolEdad;
    private JLabel jlbArbolCondicion;
    private JComboBox jcbDia;
    private JComboBox jcbMes;
    private JComboBox jcbAnio;
    private JTextField jtfArbolEdad;
    private JRadioButton jrbBueno;
    private JRadioButton jrbNormal;
    private JRadioButton jrbMalo;
    private JTextArea jtaAyuda;
    private JPanel arbolVentana;
    private JButton jbnAgregarArbol;
    private JLabel jlbTitulo;
    private JComboBox jcbArbolPariente;
    private JButton jbnInformacionPariente;
    private ButtonGroup jrbEstadoArbol;

    private menuVentana menuVentana;

    public arbolVentana(int motivoAcceso, JFrame menuVentana, Arbol arboles, Pariente parientes,
                        String arbolID, String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {

        setTitle("Añadir Árbol");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(arbolVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/crear.png"));
        this.setFrameIcon(new ImageIcon(icon));

        if (motivoAcceso != 0) {
            limpiarCampos();
            cargarParientes(parientes);
            setTitle("Ver Árbol");
            jlbTitulo.setText("Ver Árbol");
            jbnAgregarArbol.setVisible(false);
            jtfArbolID.setEditable(false);
            jcbArbolTipo.setEnabled(false);
            jcbDia.setEnabled(false);
            jcbMes.setEnabled(false);
            jcbAnio.setEnabled(false);
            jtfArbolEdad.setEditable(false);
            jrbBueno.setEnabled(false);
            jrbNormal.setEnabled(false);
            jrbMalo.setEnabled(false);
            jcbArbolPariente.setEnabled(false);

            cargarDatosArbol(arboles, arbolID);
        } else {
            limpiarCampos();
            cargarParientes(parientes);
            setTitle("Añadir Árbol");
            jlbTitulo.setText("Añadir Árbol");
            jbnAgregarArbol.setVisible(true);
        }

        jbnAgregarArbol.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearArbol(arboles, usuarioRol, usuarioIDLoggeado, solicitudes);
            }
        });
        jbnInformacionPariente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarParienteSeleccionado(parientes, usuarioRol, usuarioIDLoggeado, solicitudes);
            }
        });
        jtfArbolID.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                validarCamposDeNumeros(jtfArbolID, e, 10);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfArbolEdad.requestFocus();
                }
            }
        });
        jtfArbolEdad.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                validarCamposDeNumeros(jtfArbolEdad, e, 3);
            }
        });
        jtaAyuda.setText("Para añadir un árbol, ingrese los datos solicitados en los campos correspondientes. " +
                "Si desea ver la información de un pariente, seleccione el ID del pariente y haga clic en el botón 'Información Pariente'."
        );
        jtaAyuda.setLineWrap(true);
        jtaAyuda.setWrapStyleWord(true);
        jtaAyuda.setFont(new Font("Consolas", Font.PLAIN, 10));

        // Iconos de los botones
        jbnAgregarArbol.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/crear.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnAgregarArbol.setCursor(new Cursor(Cursor.HAND_CURSOR));

        jbnInformacionPariente.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/familia.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnInformacionPariente.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void crearArbol(Arbol arboles, String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {
        String arbolID = jtfArbolID.getText();
        String arbolTipo = Objects.requireNonNull(jcbArbolTipo.getSelectedItem()).toString();
        int diaPlantacion = Integer.parseInt(Objects.requireNonNull(jcbDia.getSelectedItem()).toString());
        String mesPlantacion = Objects.requireNonNull(jcbMes.getSelectedItem()).toString();
        int anioPlantacion = Integer.parseInt(Objects.requireNonNull(jcbAnio.getSelectedItem()).toString());
        String arbolEdad = jtfArbolEdad.getText();
        String arbolCondicion = jrbBueno.isSelected() ? "Bueno" : jrbNormal.isSelected() ? "Normal" : "Malo";
        String arbolParienteID = Objects.requireNonNull(jcbArbolPariente.getSelectedItem()).toString();

        if (usuarioRol.equals("ADMIN")) {
            ComprobarID comprobarID = new ComprobarID();
            boolean IDExists = comprobarID.comprobarArbolID(arboles, arbolID);

            if (IDExists) {
                jtfArbolID.setText("");
                JOptionPane.showMessageDialog(this, "El ID de árbol ya existe. " +
                        "Por favor, ingrese un ID diferente", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                NodoArbol nuevoArbol = new NodoArbol(arbolID, arbolTipo, diaPlantacion, mesPlantacion, anioPlantacion, arbolEdad, arbolCondicion, arbolParienteID);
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
                    JOptionPane.showMessageDialog(null, "No se pudo crear el árbol.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (usuarioRol.equals("USUARIO")) {
            GenerarID generador = new GenerarID();
            String solicitudID = generador.generarID();
            String solicitudTipo = "Añadir Árbol";
            String solicitud = arbolID + "#" + arbolTipo + "#" + diaPlantacion + "#" + mesPlantacion + "#" +
                    anioPlantacion + "#" + arbolEdad + "#" + arbolCondicion + "#" + arbolParienteID;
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
                JOptionPane.showMessageDialog(null, "Solicitud de creación de árbol enviada exitosamente.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "No se pudo enviar la solicitud de creación de árbol.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarDatosArbol(Arbol arboles, String arbolID) {
        String arbolDatos = arboles.obtenerArbol(arbolID);
        if (!arbolDatos.isEmpty()) {
            String[] datos = arbolDatos.split(",");
            jtfArbolID.setText(datos[0]);
            jcbArbolTipo.setSelectedItem(datos[1]);
            jcbDia.setSelectedItem(datos[2]);
            jcbMes.setSelectedItem(datos[3]);
            jcbAnio.setSelectedItem(datos[4]);
            jtfArbolEdad.setText(datos[5]);
            // Assuming the condition is stored as a string in datos[6]
            switch (datos[6]) {
                case "Bueno":
                    jrbBueno.setSelected(true);
                    break;
                case "Normal":
                    jrbNormal.setSelected(true);
                    break;
                case "Malo":
                    jrbMalo.setSelected(true);
                    break;
            }
            jcbArbolPariente.setSelectedItem(datos[7]);
        }
    }

    private void cargarParientes(Pariente parientes) {
        jcbArbolPariente.removeAllItems();
        String[] parienteIDs = parientes.obtenerTodosParientesIDs();
        for (String id : parienteIDs) {
            jcbArbolPariente.addItem(id);
        }
    }

    private void buscarParienteSeleccionado(Pariente parientes, String usuarioRol, String usuarioIDLoggeado, Solicitud solicitudes) {
        String parienteID = (String) jcbArbolPariente.getSelectedItem();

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
                vista.contenedores.menuVentana.desktopPane.add(parienteVentana);
                parienteVentana.setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe ingresar un ID de pariente.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void limpiarCampos() {
        jtfArbolID.setText("");
        jcbArbolTipo.setSelectedIndex(0);
        jcbDia.setSelectedIndex(0);
        jcbMes.setSelectedIndex(0);
        jcbAnio.setSelectedIndex(0);
        jtfArbolEdad.setText("");
        jrbBueno.setSelected(false);
        jrbNormal.setSelected(false);
        jrbMalo.setSelected(false);
        jcbArbolPariente.setSelectedIndex(0);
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
}
