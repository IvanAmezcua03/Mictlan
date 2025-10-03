package modelo.solicitud;

public class NodoSolicitud {

    // Atributos
    private String solicitudID;
    private String solicitudTipo;
    private String solicitud;
    private String solicitudEstado;
    private String solicitudUsuarioID;

    private NodoSolicitud siguiente;

    // Constructores
    public NodoSolicitud(String solicitudID, String solicitudTipo, String solicitud, String solicitudEstado, String solicitudUsuarioID){
        this(solicitudID, solicitudTipo, solicitud, solicitudEstado, solicitudUsuarioID, null);
    }

    public NodoSolicitud(String solicitudID, String solicitudTipo, String solicitud, String solicitudEstado, String solicitudUsuarioID, NodoSolicitud N){
        this.solicitudID = solicitudID;
        this.solicitudTipo = solicitudTipo;
        this.solicitud = solicitud;
        this.solicitudEstado = solicitudEstado;
        this.solicitudUsuarioID = solicitudUsuarioID;
        this.siguiente = N;
    }

    // Getters y Setters
    public String getSolicitudID() {
        return solicitudID;
    }

    public void setSolicitudID(String solicitudID) {
        this.solicitudID = solicitudID;
    }

    public String getSolicitudTipo() {
        return solicitudTipo;
    }

    public void setSolicitudTipo(String solicitudTipo) {
        this.solicitudTipo = solicitudTipo;
    }

    public String getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(String solicitud) {
        this.solicitud = solicitud;
    }

    public String getSolicitudEstado() {
        return solicitudEstado;
    }

    public void setSolicitudEstado(String solicitudEstado) {
        this.solicitudEstado = solicitudEstado;
    }

    public String getSolicitudUsuarioID() {
        return solicitudUsuarioID;
    }

    public void setSolicitudUsuarioID(String solicitudUsuarioID) {
        this.solicitudUsuarioID = solicitudUsuarioID;
    }

    public NodoSolicitud getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoSolicitud siguiente) {
        this.siguiente = siguiente;
    }
}
