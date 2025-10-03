package vista.formularios;

import modelo.usuario.NodoUsuario;
import modelo.usuario.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class perfilUsuarioVentana extends JInternalFrame{
    private JPanel perfilUsuarioVentana;
    private JTextField jtfUsuarioID;
    private JTextField jtfUsuarioNombre;
    private JTextField jtfUsuarioEmail;
    private JTextField jtfUsuarioTelefono;
    private JTextField jtfUsuarioTipoMembresia;
    private JTextField jtfMetodoPago;
    private JTextArea jtaAyuda;
    private JLabel jlbTitulo;
    private JPasswordField jpfUsuarioContrasena;
    private JLabel jlbUsuarioContrasena;
    private JLabel jlbUsuarioEmail;
    private JLabel jlbUsuarioTelefono;
    private JLabel jlbUsuarioTipoMembresia;
    private JLabel jlbMetodoPago;
    private JLabel jlbUsuarioID;
    private JLabel jlbUsuarioNombre;
    private JCheckBox jcbVerUsuarioContrasena;

    private Usuario usuarios;

    public perfilUsuarioVentana(Usuario usuarios, String usuarioIDLoggeado) {
        this.usuarios = usuarios;

        String usuarioDatos = usuarios.obtenerUsuario(usuarios);
        String[] nombre = usuarioDatos.split(",");
        setTitle("Perfil de "+nombre[1]);
        this.setSize(500, 350);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(perfilUsuarioVentana);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/usuario.png"));
        this.setFrameIcon(new ImageIcon(icon));

        cargarDatosUsuario(usuarios, usuarioIDLoggeado);
        jpfUsuarioContrasena.setEchoChar('*');
        jlbTitulo.setText("Perfil de "+nombre[1]);

        jcbVerUsuarioContrasena.addActionListener(_ -> {
            if (jcbVerUsuarioContrasena.isSelected()) {
                jpfUsuarioContrasena.setEchoChar((char) 0);
            } else {
                jpfUsuarioContrasena.setEchoChar('*');
            }
        });
    }

    private void cargarDatosUsuario(Usuario usuarios, String usuarioIDLoggeado) {
        NodoUsuario nodoUsuario = usuarios.recorrerUsuarios(usuarioIDLoggeado);
        if (nodoUsuario != null) {
            jtfUsuarioID.setText(nodoUsuario.getUsuarioNombreID());
            jtfUsuarioNombre.setText(nodoUsuario.getUsuarioNombreCompleto());
            jpfUsuarioContrasena.setText(nodoUsuario.getUsuarioContrasena());
            jtfUsuarioEmail.setText(nodoUsuario.getUsuarioCorreo());
            jtfUsuarioTelefono.setText(nodoUsuario.getUsuarioTelefono());
            jtfUsuarioTipoMembresia.setText(nodoUsuario.getUsuarioTipoDeMemebresia());
            jtfMetodoPago.setText(nodoUsuario.getUsuarioMetoDePago());
        } else {
            JOptionPane.showMessageDialog(this, "Usuario no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
