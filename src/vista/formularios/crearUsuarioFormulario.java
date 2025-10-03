package vista.formularios;

import controlador.usuario.ControladorUsuario;
import modelo.usuario.NodoUsuario;
import modelo.usuario.Usuario;
import utilidades.ComprobarID;
import utilidades.Constantes;
import utilidades.RestriccionesTextField;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class crearUsuarioFormulario extends JInternalFrame{
    private JTextField jtfUsuarioNombre;
    private JTextField jtfUsuarioEmail;
    private JTextField jtfUsuarioTelefono;
    private JComboBox jcbUsuarioTipoMembresia;
    private JComboBox jcbMetodoPago;
    private JButton jbnCrearUsuario;
    private JTextField jtfUsuarioID;
    private JLabel jlbTitulo;
    private JPanel crearUsuarioFormulario;
    private JLabel jlbUsuarioID;
    private JLabel jlbUsuarioNombre;
    private JLabel jlbUsuarioContrasena;
    private JLabel jlbUsuarioEmail;
    private JLabel jlbUsuarioTelefono;
    private JLabel jlbUsuarioTipoMembresia;
    private JLabel jlbMetodoPago;
    private JTextField jtfUsuarioContrasena;
    private JComboBox jcbRol;
    private JLabel jlbRol;


    private Usuario usuarios;

    public crearUsuarioFormulario(JFrame inicioSesion, Usuario usuarios, int motivoAcceso) {
        this.usuarios = usuarios;

        setTitle("Crear Usuario");
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(crearUsuarioFormulario);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/crear.png"));
        this.setFrameIcon(new ImageIcon(icon));

        if(motivoAcceso != 0){
            limpiarCampos();
            setTitle("Ver Usuario");
            jlbTitulo.setText("Ver Usuario");
            jbnCrearUsuario.setVisible(false);
            jtfUsuarioID.setEditable(false);
            jtfUsuarioNombre.setEditable(false);
            jtfUsuarioContrasena.setEditable(false);
            jtfUsuarioEmail.setEditable(false);
            jtfUsuarioTelefono.setEditable(false);
            jcbUsuarioTipoMembresia.setEnabled(false);
            jcbMetodoPago.setEnabled(false);
            jcbRol.setEnabled(false);
            // Cargar datos del usuario
            cargarDatosUsuario(usuarios);
        } else {
            limpiarCampos();
            setTitle("Crear Usuario");
            jlbTitulo.setText("Crear Usuario");
            jbnCrearUsuario.setText("Crear Usuario");
        }

        jlbMetodoPago.setVisible(false);
        jcbMetodoPago.setVisible(false);

        jbnCrearUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearUsuario();
            }
        });

        jcbUsuarioTipoMembresia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedMembership = (String) jcbUsuarioTipoMembresia.getSelectedItem();
                if ("Free".equals(selectedMembership)) {
                    jlbMetodoPago.setVisible(false);
                    jcbMetodoPago.setVisible(false);
                } else if ("Premium".equals(selectedMembership)) {
                    jlbMetodoPago.setVisible(true);
                    jcbMetodoPago.setVisible(true);
                }
            }
        });

        jtfUsuarioNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.soloLetras(e);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfUsuarioContrasena.requestFocus();
                }
            }
        });

        jtfUsuarioTelefono.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.soloNumeros(e);
            }
        });

        jtfUsuarioID.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.soloNumeros(e);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfUsuarioNombre.requestFocus();
                }
            }
        });

        jtfUsuarioContrasena.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.contrasena(e, jtfUsuarioContrasena);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfUsuarioEmail.requestFocus();
                }
            }
        });

        jtfUsuarioEmail.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.email(e, jtfUsuarioEmail);
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfUsuarioTelefono.requestFocus();
                }
            }
        });

        jtfUsuarioTelefono.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.telefono(e, jtfUsuarioTelefono);
            }
        });

        jtfUsuarioID.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                RestriccionesTextField.idUsuario(e, jtfUsuarioID);
            }
        });

        // Icono del boton
        jbnCrearUsuario.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/crear.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnCrearUsuario.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void crearUsuario() {
        String usuarioID = jtfUsuarioID.getText();
        String usuarioNombre = jtfUsuarioNombre.getText();
        String usuarioContrasena = jtfUsuarioContrasena.getText();
        String usuarioEmail = jtfUsuarioEmail.getText();
        String usuarioTelefono = jtfUsuarioTelefono.getText();
        String usuarioTipoMembresia = Objects.requireNonNull(jcbUsuarioTipoMembresia.getSelectedItem()).toString();
        String metodoPago = "None";

        if (!usuarioTipoMembresia.equals("Free")) {
            metodoPago = Objects.requireNonNull(jcbMetodoPago.getSelectedItem()).toString();
        }

        String usuarioRol = Objects.requireNonNull(jcbRol.getSelectedItem()).toString();

        ComprobarID comprobarID = new ComprobarID();
        boolean IDExists = comprobarID.comprobarUsuarioID(usuarios, usuarioID);

        if(IDExists){
            jtfUsuarioID.setText("");
            JOptionPane.showMessageDialog(this, "El ID de usuario ya existe. " +
                    " Por favor, ingrese un ID diferente", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            NodoUsuario nuevoUsuario = new NodoUsuario(usuarioID, usuarioNombre, usuarioContrasena, usuarioEmail, usuarioTelefono, usuarioTipoMembresia, metodoPago, NodoUsuario.UsuarioRol.valueOf(usuarioRol));

            usuarios.pushUsuario(nuevoUsuario);
            try {

                Path path = Paths.get(Constantes.BASE_DIRECTORY, "Usuarios.json").normalize();
                if (!path.startsWith(Constantes.BASE_DIRECTORY)) {
                    throw new SecurityException("Invalid file path");
                }
                ControladorUsuario.serializarUsuario(usuarios, path.toString());
                JOptionPane.showMessageDialog(null, "Usuario creado exitosamente.");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "No se pudo crear el usuario.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarDatosUsuario(Usuario usuarios) {
        String usuarioDatos = usuarios.obtenerUsuario(usuarios);
        if (!usuarioDatos.isEmpty()) {
            String[] datos = usuarioDatos.split(",");
            jtfUsuarioID.setText(datos[0]);
            jtfUsuarioNombre.setText(datos[1]);
            jtfUsuarioContrasena.setText(datos[2]);
            jtfUsuarioEmail.setText(datos[3]);
            jtfUsuarioTelefono.setText(datos[4]);
            jcbUsuarioTipoMembresia.setSelectedItem(datos[5]);
            jcbMetodoPago.setSelectedItem(datos[6]);
            jcbRol.setSelectedItem(datos[7]);
        } else {
            JOptionPane.showMessageDialog(this, "Usuario no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void limpiarCampos() {
        jtfUsuarioID.setText("");
        jtfUsuarioNombre.setText("");
        jtfUsuarioContrasena.setText("");
        jtfUsuarioEmail.setText("");
        jtfUsuarioTelefono.setText("");
        jcbUsuarioTipoMembresia.setSelectedIndex(0);
        jcbMetodoPago.setSelectedIndex(0);
        jcbRol.setSelectedIndex(0);
    }
}
