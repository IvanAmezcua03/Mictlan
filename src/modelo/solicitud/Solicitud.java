package modelo.solicitud;

public class Solicitud {

    private NodoSolicitud solicitud;
    private boolean solicitudActualizar;

    public Solicitud() {
        solicitud = null;
        solicitudActualizar = false;
    }

    public void agregarSolicitud(NodoSolicitud NS) {
        if (solicitud == null) {
            solicitud = NS;
        } else {
            NodoSolicitud aux = this.solicitud;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(NS);
        }
    }

    public boolean solicitudVacia() {
        return solicitud == null;
    }

    public String recorrerSolicitud() {
        StringBuilder solicitud = new StringBuilder();
        NodoSolicitud aux = this.solicitud;

        if (this.solicitud == null) {
            solicitud = new StringBuilder("La lista está vacía.");
        } else {
            while (aux != null) {
                StringBuilder info = new StringBuilder();
                informacionSolicitud(info, aux);
                solicitud.append(info).append("\n");
                aux = aux.getSiguiente();
            }
        }
        return solicitud.toString();
    }

    public void informacionSolicitud(StringBuilder info, NodoSolicitud aux) {
        info.append("ID: ").append(aux.getSolicitudID()).append("\n");
        info.append("Solicitud: ").append(aux.getSolicitud()).append("\n");
        info.append("Estado: ").append(aux.getSolicitudEstado()).append("\n");
        info.append("Usuario ID: ").append(aux.getSolicitudUsuarioID()).append("\n");
    }

    public void actualizarEstadoSolicitud(String solicitudID, String solicitudEstado) {
        NodoSolicitud aux = this.solicitud;
        while (aux != null) {
            if (aux.getSolicitudID().equals(solicitudID)) {
                aux.setSolicitudEstado(solicitudEstado);
                solicitudActualizar = true;
                break;
            }
            aux = aux.getSiguiente();
        }
    }

    public String obtenerSolicitudPorID(String solicitudID) {
        NodoSolicitud nodoSolicitud = this.solicitud;
        while (nodoSolicitud != null) {
            if (nodoSolicitud.getSolicitudID().equals(solicitudID)) {
                return nodoSolicitud.getSolicitud();
            }
            nodoSolicitud = nodoSolicitud.getSiguiente();
        }
        return null; // Return null if no matching solicitudID is found
    }

    // Elimina la solicitud con el ID proporcionado
    public void eliminarSolicitud(String solicitudID) {
        NodoSolicitud aux = solicitud;
        if (solicitud == null) {
            System.out.println("La lista de solicitudes está vacía.");
        } else {
            if (aux.getSolicitudID().equals(solicitudID)) {
                solicitud = aux.getSiguiente();
            } else {
                while (aux.getSiguiente() != null) {
                    if (aux.getSiguiente().getSolicitudID().equals(solicitudID)) {
                        aux.setSiguiente(aux.getSiguiente().getSiguiente());
                        break;
                    }
                    aux = aux.getSiguiente();
                }
            }
        }
    }

    public NodoSolicitud getSolicitud() {
        return solicitud;
    }
}