package vista.contenedores;

import controlador.arbol.ControladorArbol;
import controlador.archivo.ControladorArchivo;
import controlador.pariente.ControladorPariente;
import controlador.usuario.ControladorUsuario;
import controlador.solicitud.ControladorSolicitud;
import controlador.retroalimentacion.ControladorRetroalimentacion;
import modelo.arbol.Arbol;
import modelo.archivo.Archivo;
import modelo.pariente.Pariente;
import modelo.retroalimentacion.Retroalimentacion;
import modelo.solicitud.Solicitud;
import modelo.usuario.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class inicioSesionVentana {
    private JLabel jlbTitulo;
    private JLabel jlbUsuarioNombre;
    private JLabel jlbContrasena;
    private JTextField jtfUsuarioNombre;
    private JCheckBox jcbVerUsuarioContrasena;
    private JButton jbnIniciarSesion;
    private JButton jbnLimpiar;
    private JPanel inicioSesionVentana;
    private JLabel jlbCrearUsuario;
    private JPasswordField jpfUsuarioContrasena;

    static JFrame inicioSesion;
    private static menuVentana menu;
    private Usuario usuarios;
    private Pariente parientes;
    private Arbol arboles;
    private Archivo archivos;
    private Retroalimentacion retroalimentaciones;
    private Solicitud solicitudes;

    public inicioSesionVentana() {

        inicioSesion = new JFrame("Inicio de Sesión");
        inicioSesion.setContentPane(inicioSesionVentana);
        inicioSesion.setSize(500, 350);
        inicioSesion.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        inicioSesion.setLocationRelativeTo(null);

        // Establece el ícono para la ventana
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/cempasuchil.png"));
        inicioSesion.setIconImage(icon);

        inicioSesion.setVisible(true);

        try {
            Path usuarioPath = Paths.get("src/db/Usuarios.json").normalize();
            Path parientePath = Paths.get("src/db/Parientes.json").normalize();
            Path arbolPath = Paths.get("src/db/Arbol.json").normalize();
            Path archivoPath = Paths.get("src/db/Archivos.json").normalize();
            Path retroalimentacionPath = Paths.get("src/db/Retroalimentacion.json").normalize();
            Path solicitudPath = Paths.get("src/db/Solicitudes.json").normalize();
            Path baseDirectory = Paths.get("src/db").normalize();

            if (!usuarioPath.startsWith(baseDirectory) || !parientePath.startsWith(baseDirectory)
                    || !arbolPath.startsWith(baseDirectory) || !archivoPath.startsWith(baseDirectory)
                    || !retroalimentacionPath.startsWith(baseDirectory) || !solicitudPath.startsWith(baseDirectory)) {
                throw new IOException("Error: No se puede acceder a los archivos JSON.");
            }

            usuarios = ControladorUsuario.deserializarUsuario(usuarioPath.toString());
            parientes = ControladorPariente.deserializarPariente(parientePath.toString());
            arboles = ControladorArbol.deserializarArbol(arbolPath.toString());
            archivos = ControladorArchivo.deserializarArchivo(archivoPath.toString());
            retroalimentaciones = ControladorRetroalimentacion.deserializarRetroalimentacion(retroalimentacionPath.toString());
            solicitudes = ControladorSolicitud.deserializarSolicitud(solicitudPath.toString());
            System.out.println("Datos cargados correctamente desde los archivos JSON.");
        } catch (IOException e) {
            e.printStackTrace();
            usuarios = new Usuario();
            parientes = new Pariente();
            arboles = new Arbol();
            archivos = new Archivo();
            retroalimentaciones = new Retroalimentacion();
            solicitudes = new Solicitud();
            System.out.println("Error al cargar los datos desde los archivos JSON, se crearon nuevas instancias.");
        }

        jcbVerUsuarioContrasena.setOpaque(false);
        jpfUsuarioContrasena.setEchoChar('*');

        jpfUsuarioContrasena.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    comprobarUsuario();
                } else if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                    limpiarCampos();
                }
            }
        });

        jcbVerUsuarioContrasena.addActionListener(_ -> {
            if (jcbVerUsuarioContrasena.isSelected()) {
                jpfUsuarioContrasena.setEchoChar((char) 0);
            } else {
                jpfUsuarioContrasena.setEchoChar('*');
            }
        });

        jlbCrearUsuario.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                inicioSesion.setVisible(false);
                new crearUsuarioVentana(inicioSesion, usuarios);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                jlbCrearUsuario.setForeground(Color.GRAY);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                jlbCrearUsuario.setForeground(Color.WHITE);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                jlbCrearUsuario.setForeground(Color.DARK_GRAY);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                jlbCrearUsuario.setForeground(Color.GRAY);
            }
        });
        jbnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });
        jbnIniciarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                comprobarUsuario();
            }
        });
        jtfUsuarioNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);

                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    jpfUsuarioContrasena.requestFocus();
                }
            }
        });
        jpfUsuarioContrasena.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);

                if (e.getKeyChar() == KeyEvent.VK_ENTER) {
                    comprobarUsuario();
                }
            }
        });

        // Iconos de los botones
        jbnIniciarSesion.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/login.png").getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT)));
        Image cursorImage = Toolkit.getDefaultToolkit().getImage("src/assets/icons/cempasuchil.png");
        Cursor customCursor = Toolkit.getDefaultToolkit().createCustomCursor(
                cursorImage,
                new Point(0, 0), // Punto de anclaje del cursor (esquina superior izquierda)
                "Custom Cursor"
        );
        jbnIniciarSesion.setCursor(customCursor);

        jbnLimpiar.setIcon(new ImageIcon(new ImageIcon("src/assets/icons/brocha.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        jbnLimpiar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void comprobarUsuario() {
        String usuarioNombre = jtfUsuarioNombre.getText();
        String usuarioContrasena = new String(jpfUsuarioContrasena.getPassword());
        String usuarioEncontrado = usuarios.compararUsuario(usuarioNombre, usuarioContrasena);
        String usuarioIDLoggeado = usuarios.obtenerIDLoggeado(usuarioNombre, usuarioContrasena);
        String usuarioMembresia = usuarios.obtenerMembresia(usuarioNombre, usuarioContrasena);
        System.out.println("Usuario encontrado: " + usuarios);

        if (usuarioEncontrado != null) {

            inicioSesion.setVisible(false);
            menu = new menuVentana(inicioSesion, usuarioEncontrado, usuarios, parientes, arboles, archivos,
                    retroalimentaciones, solicitudes, usuarioIDLoggeado, usuarioMembresia);
            limpiarCampos();

        } else {
            JOptionPane.showMessageDialog(null,
                    "Usuario o contraseña incorrectos. Intente de nuevo.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void limpiarCampos() {
        // Clear fields
        jtfUsuarioNombre.setText("");
        jpfUsuarioContrasena.setText("");
        // Set focus on first field
        jtfUsuarioNombre.requestFocus();
    }

}
