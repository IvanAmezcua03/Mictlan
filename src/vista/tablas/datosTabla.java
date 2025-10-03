package vista.tablas;

import controlador.usuario.ControladorUsuario;
import modelo.arbol.Arbol;
import modelo.archivo.Archivo;
import modelo.pariente.Pariente;
import modelo.usuario.NodoUsuario;
import modelo.usuario.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

public class datosTabla extends JInternalFrame {
    private JTable jtblDatos;
    private JPanel datosTabla;
    private JTextField jtfDatos;
    private JLabel jlbDatos;
    public int tablaTipo;

    private Usuario usuarios;
    private Pariente parientes;


    public datosTabla(String usuarioRol, int type, JFrame parentFrame, Usuario usuarios,
                      Pariente parientes, Arbol arboles, Archivo archivos){

        this.usuarios = usuarios;

        setTitle("Tabla de Información");
        this.setSize(1000, 300);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setMaximizable(true);
        this.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        this.setContentPane(datosTabla);
        this.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/assets/icons/tabla.png"));
        this.setFrameIcon(new ImageIcon(icon));

        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que todas las celdas no sean editables
            }
        };

        switch (type) {
            case 1: {
                jlbDatos.setVisible(true);
                jtfDatos.setVisible(false);

                setTitle("Pila de Usuarios");
                model.addColumn("Usuario ID");
                model.addColumn("Nombre de Usuario");
                model.addColumn("Contraseña");
                model.addColumn("Email");
                model.addColumn("Teléfono");
                model.addColumn("Tipo de Membresía");
                model.addColumn("Método de Pago");
                model.addColumn("Rol");

                try {
                    usuarios.agregarUsuariosATabla(model);
                } catch (IllegalStateException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "No se pudo cargar la pila de usuarios", JOptionPane.ERROR_MESSAGE);
                }

                jtblDatos.setModel(model);
            } break;
            case 2: {
                jlbDatos.setVisible(true);
                jtfDatos.setVisible(false);

                setTitle("Cola de Parientes");
                model.addColumn("Pariente ID");
                model.addColumn("Nombre Completo");
                model.addColumn("Día de Nacimiento");
                model.addColumn("Mes de Nacimiento");
                model.addColumn("Año de Nacimiento");
                model.addColumn("Día de Fallecimiento");
                model.addColumn("Mes de Fallecimiento");
                model.addColumn("Año de Fallecimiento");
                model.addColumn("Ubicación de Entierro");
                model.addColumn("Ubicación de Cementerio");

                try {
                    parientes.agregarParienteATabla(model);
                } catch (IllegalStateException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "No se pudo cargar la cola de parientes", JOptionPane.ERROR_MESSAGE);
                }

                jtblDatos.setModel(model);
            } break;
            case 3: {
                jlbDatos.setVisible(true);
                jtfDatos.setVisible(false);

                setTitle("Cola de Árboles");
                model.addColumn("Árbol ID");
                model.addColumn("Tipo");
                model.addColumn("Día Plantado");
                model.addColumn("Mes Plantado");
                model.addColumn("Año Plantado");
                model.addColumn("Edad");
                model.addColumn("Estado");
                model.addColumn("Pariente");

                try {
                    arboles.agregarArbolATabla(model);
                } catch (IllegalStateException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "No se pudo cargar la cola de árboles", JOptionPane.ERROR_MESSAGE);
                }

                jtblDatos.setModel(model);
            } break;
            case 4: {
                jlbDatos.setVisible(true);
                jtfDatos.setVisible(false);

                setTitle("Cola de Archivos");
                model.addColumn("Archivo ID");
                model.addColumn("Tipo");
                model.addColumn("Subido Por");
                model.addColumn("Día Subido");
                model.addColumn("Mes Subido");
                model.addColumn("Año Subido");
                model.addColumn("Pariente");

                try {
                    archivos.agregarArchivoATabla(model);
                } catch (IllegalStateException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "No se pudo cargar la cola de archivos", JOptionPane.ERROR_MESSAGE);
                }

                jtblDatos.setModel(model);
            } break;
        }

    }

    public int getTablaTipo(){
        return tablaTipo;
    }
}
