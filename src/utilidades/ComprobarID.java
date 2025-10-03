package utilidades;

import modelo.arbol.Arbol;
import modelo.arbol.NodoArbol;
import modelo.archivo.Archivo;
import modelo.archivo.NodoArchivo;
import modelo.pariente.NodoPariente;
import modelo.pariente.Pariente;
import modelo.retroalimentacion.NodoRetroalimentacion;
import modelo.retroalimentacion.Retroalimentacion;
import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;
import modelo.usuario.NodoUsuario;
import modelo.usuario.Usuario;

public class ComprobarID {

    public boolean comprobarUsuarioID(Usuario usuarios, String usuarioID) {
        NodoUsuario checkID = usuarios.recorrerUsuarios(usuarioID);
        return checkID != null;

    }

    public boolean comprobarParienteID(Pariente parientes, String parienteID) {
        NodoPariente checkID = parientes.recorrerParientes(parienteID);
        return checkID != null;
    }

    public boolean comprobarArbolID(Arbol arboles, String arbolID) {
        NodoArbol checkID = arboles.recorrerArboles(arbolID);
        return checkID != null;
    }

    public boolean comprobarArchivoID(Archivo archivos, String archivoID) {
        NodoArchivo checkID = archivos.recorrerArchivos(archivoID);
        return checkID != null;
    }

    public boolean comprobarRetroalimentacion(Retroalimentacion retroalimentaciones, String retroalimentacionID) {
        NodoRetroalimentacion checkID = retroalimentaciones.getRetroalimentacion();
        while (checkID != null) {
            if (checkID.getRetroalimentacionID().equals(retroalimentacionID)) {
                return true;
            }
            checkID = checkID.getSiguiente();
        }
        return false;
    }

    public boolean comprobarSolicitud(Solicitud solicitudes, String solicitudID) {
        NodoSolicitud checkID = solicitudes.getSolicitud();
        while (checkID != null) {
            if (checkID.getSolicitudID().equals(solicitudID)) {
                return true;
            }
            checkID = checkID.getSiguiente();
        }
        return false;
    }
}
