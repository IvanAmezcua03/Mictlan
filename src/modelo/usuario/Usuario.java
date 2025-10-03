package modelo.usuario;

import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Usuario {

    public NodoUsuario usuario;

    public Usuario(){
        usuario = null;
    }

    public void pushUsuario(NodoUsuario NU) {
        if (usuario == null) {
            usuario = NU;
        } else {
            NodoUsuario aux = usuario;
            usuario = NU;
            NU.setAptSiguiente(aux);
        }
    }

    public NodoUsuario getUsuario() {
        return usuario;
    }

    public String obtenerUsuario(Usuario usuarios) {
        NodoUsuario aux = usuario;
        StringBuilder valores = new StringBuilder();
        while (aux != null) {
            if (aux.getUsuarioNombreID().equals(usuarios.getUsuario().getUsuarioNombreID())) {
                valores.append(aux.getUsuarioNombreID()).append(",");
                valores.append(aux.getUsuarioNombreCompleto()).append(",");
                valores.append(aux.getUsuarioContrasena()).append(",");
                valores.append(aux.getUsuarioCorreo()).append(",");
                valores.append(aux.getUsuarioTelefono()).append(",");
                valores.append(aux.getUsuarioTipoDeMemebresia()).append(",");
                valores.append(aux.getUsuarioMetoDePago()).append(",");
                valores.append(aux.getUsuarioRol().name());
                break;
            }
            aux = aux.getAptSiguiente();
        }
        return valores.toString();
    }

    public String popUsuario(){
        NodoUsuario aux = usuario;
        StringBuilder valores = new StringBuilder();
        if(usuario == null){
            valores = new StringBuilder("La lista de usuarios esta vacia.");
        } else {
            if(aux.getAptSiguiente()==null){
                usuario = null;
            } else {
                usuario = aux.getAptSiguiente();
            }
            valores = new StringBuilder("Primer usuario eliminado.");
        }
        return valores.toString();
    }

    public String compararUsuario(String nombreUsuario, String contrasena) {
        NodoUsuario actual = usuario;
        while (actual != null) {
            if (actual.getUsuarioNombreCompleto().equals(nombreUsuario)
                    && actual.getUsuarioContrasena().equals(contrasena)) {
                return actual.getUsuarioRol().toString();
            }
            actual = actual.getAptSiguiente();
        }
        return null;
    }

    public String obtenerIDLoggeado(String nombreUsuario, String contrasena) {
        NodoUsuario actual = usuario;
        while (actual != null) {
            if (actual.getUsuarioNombreCompleto().equals(nombreUsuario)
                    && actual.getUsuarioContrasena().equals(contrasena)) {
                return actual.getUsuarioNombreID();
            }
            actual = actual.getAptSiguiente();
        }
        return null;
    }

    public String obtenerMembresia(String nombreUsuario, String contrasena) {
        NodoUsuario actual = usuario;
        while (actual != null) {
            if (actual.getUsuarioNombreCompleto().equals(nombreUsuario)
                    && actual.getUsuarioContrasena().equals(contrasena)) {
                return actual.getUsuarioTipoDeMemebresia();
            }
            actual = actual.getAptSiguiente();
        }
        return null;
    }

    public String checkUsuarioRol() {
        NodoUsuario actual = this.usuario;
        if (actual != null) {
            return actual.getUsuarioRol().name();
        }
        return "Usuario no encontrado";
    }

    public NodoUsuario recorrerUsuarios(String usuarioID) {
        NodoUsuario aux = usuario;
        while (aux != null) {
            if (aux.getUsuarioNombreID().equals(usuarioID)) {
                return aux;
            }
            aux = aux.getAptSiguiente();
        }
        return null;
    }

    public void agregarUsuariosATabla(DefaultTableModel model) {
        NodoUsuario aux = usuario;
        if (aux == null) {
            throw new IllegalStateException("No hay usuarios registrados.");
        } else {
            while (aux != null) {
                model.addRow(new Object[]{
                        aux.getUsuarioNombreID(),
                        aux.getUsuarioNombreCompleto(),
                        aux.getUsuarioContrasena(),
                        aux.getUsuarioCorreo(),
                        aux.getUsuarioTelefono(),
                        aux.getUsuarioTipoDeMemebresia(),
                        aux.getUsuarioMetoDePago(),
                        aux.getUsuarioRol().name()
                });
                aux = aux.getAptSiguiente();
            }
        }
    }

}
