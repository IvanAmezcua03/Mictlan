package vista.contenedores;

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
import java.util.Objects;

import static utilidades.Constantes.BASE_DIRECTORY;

public class crearUsuarioVentana {
    private JTextField jtfUsuarioNombre;
    private JTextField jtfUsuarioEmail;
    private JTextField jtfUsuarioTelefono;
    private JComboBox jcbUsuarioTipoMembresia;
    private JComboBox jcbMetodoPago;
    private JButton jbnCrearUsuario;
    private JButton jbnRegresar;
    private JTextField jtfUsuarioID;
    private JLabel jlbTitulo;
    private JPanel crearUsuarioVentana;
    private JLabel jlbUsuarioID;
    private JLabel jlbUsuarioNombre;
    private JLabel jlbUsuarioContrasena;
    private JLabel jlbUsuarioEmail;
    private JLabel jlbUsuarioTelefono;
    private JLabel jlbUsuarioTipoMembresia;
    private JLabel jlbMetodoPago;
    private JTextField jtfUsuarioContrasena;

    static JFrame crearUsuario;
    private Usuario usuarios;

    public crearUsuarioVentana(JFrame inicioSesion, Usuario usuarios) {
        this.usuarios = usuarios;

        crearUsuario = new JFrame("Crear Usuario");
        crearUsuario.setContentPane(crearUsuarioVentana);
        crearUsuario.setSize(500, 350);
        crearUsuario.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        crearUsuario.setLocationRelativeTo(null);
        crearUsuario.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/crear.png"));
        crearUsuario.setIconImage(icon);

        jlbMetodoPago.setVisible(false);
        jcbMetodoPago.setVisible(false);

        jbnRegresar.addActionListener(e -> {
            crearUsuario.dispose();
            inicioSesion.setVisible(true);
        });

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
                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jtfUsuarioNombre.requestFocus();
                }
            }
        });

        // Iconos de los botones
        jbnCrearUsuario.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/crear.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        Image cursorImage = Toolkit.getDefaultToolkit().getImage("src/assets/icons/cempasuchil.png");
        Cursor customCursor = Toolkit.getDefaultToolkit().createCustomCursor(
                cursorImage,
                new Point(0, 0), // Punto de anclaje del cursor (esquina superior izquierda)
                "Custom Cursor"
        );
        jbnCrearUsuario.setCursor(customCursor);

        jbnRegresar.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/regresar.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnRegresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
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
            metodoPago = jcbMetodoPago.getSelectedItem().toString();
        }

        String usuarioRol = "USUARIO";

        ComprobarID comprobarID = new ComprobarID();
        boolean IDExists = comprobarID.comprobarUsuarioID(usuarios, usuarioID);

        if(IDExists){
            jtfUsuarioID.setText("");
            JOptionPane.showMessageDialog(null, "El ID de usuario ya existe. " +
                            "Por favor, ingrese un ID diferente", "Error", JOptionPane.ERROR_MESSAGE);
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
}
