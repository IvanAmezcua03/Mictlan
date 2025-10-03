package modelo.retroalimentacion;

public class NodoRetroalimentacion {

    // Atributos
    private String retroalimentacionID;
    private String retroalimentacion;
    private String retroalimentacionEstado;
    private String retroalimentacionUsuarioID;

    private NodoRetroalimentacion siguiente;

    // Constructores
    public NodoRetroalimentacion(String retroalimentacionID, String retroalimentacion,
                                 String retroalimentacionEstado, String retroalimentacionUsuarioID) {
        this(retroalimentacionID, retroalimentacion, retroalimentacionEstado, retroalimentacionUsuarioID, null);
    }

    public NodoRetroalimentacion(String retroalimentacionID, String retroalimentacion,
                                 String retroalimentacionEstado, String retroalimentacionUsuarioID,
                                 NodoRetroalimentacion N) {
        this.retroalimentacionID = retroalimentacionID;
        this.retroalimentacion = retroalimentacion;
        this.retroalimentacionEstado = retroalimentacionEstado;
        this.retroalimentacionUsuarioID = retroalimentacionUsuarioID;
        this.siguiente = N;
    }

    // Getters y Setters
    public String getRetroalimentacionID() {
        return retroalimentacionID;
    }

    public void setRetroalimentacionID(String retroalimentacionID) {
        this.retroalimentacionID = retroalimentacionID;
    }

    public String getRetroalimentacion() {
        return retroalimentacion;
    }

    public void setRetroalimentacion(String retroalimentacion) {
        this.retroalimentacion = retroalimentacion;
    }

    public String getRetroalimentacionEstado() {
        return retroalimentacionEstado;
    }

    public void setRetroalimentacionEstado(String retroalimentacionEstado) {
        this.retroalimentacionEstado = retroalimentacionEstado;
    }

    public String getRetroalimentacionUsuarioID() {
        return retroalimentacionUsuarioID;
    }

    public void setRetroalimentacionUsuarioID(String retroalimentacionUsuarioID) {
        this.retroalimentacionUsuarioID = retroalimentacionUsuarioID;
    }

    public NodoRetroalimentacion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoRetroalimentacion siguiente) {
        this.siguiente = siguiente;
    }
}
