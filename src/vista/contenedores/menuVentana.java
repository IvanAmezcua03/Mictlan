package vista.contenedores;

import modelo.arbol.Arbol;
import modelo.archivo.Archivo;
import modelo.pariente.Pariente;
import modelo.retroalimentacion.Retroalimentacion;
import modelo.solicitud.Solicitud;
import modelo.usuario.Usuario;
import vista.menus.Menu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Arrays;

public class menuVentana extends JFrame {
    private JPanel menuVentana;
    private JLabel jlbMenu;
    private Menu menu;
    public static JDesktopPane desktopPane; // JDesktopPane es la zona donde agregarás los JInternalFrames

    static JFrame menuPrincipal;
    private Usuario usuarios;

    public menuVentana(JFrame inicioSesion, String usuarioRol, Usuario usuario,
                       Pariente parientes, Arbol arboles, Archivo archivo,
                       Retroalimentacion retroalimentacion, Solicitud solicitud,
                       String usuarioIDLoggeado, String usuarioMembresia) {

        usuarios = usuario;

        menuPrincipal = new JFrame("Menú Principal");
        menuPrincipal.setSize(1100, 600);
        menuPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuPrincipal.setLocationRelativeTo(null);

        // Establece el ícono para la ventana
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/cempasuchil.png"));
        menuPrincipal.setIconImage(icon);

        // Crea el JDesktopPane para contener los InternalFrames
        desktopPane = new JDesktopPane() {
            private Image backgroundImage = new ImageIcon("src/assets/HOMEPAGE.png").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        menuPrincipal.setContentPane(desktopPane);

        // Pasa el desktopPane al menú
        this.menu = new Menu(inicioSesion, menuPrincipal, usuarioRol, desktopPane, usuarios,
                parientes, arboles, archivo, retroalimentacion, solicitud, usuarioIDLoggeado, usuarioMembresia);
        menuPrincipal.setJMenuBar(menu.getMenuBar());

        menuPrincipal.setVisible(true);
    }
}
