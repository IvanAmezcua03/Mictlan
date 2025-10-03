package modelo.archivo;

public class NodoArchivo {

    // Atributos
    private String archivoNombreID;
    private String archivoTipo;
    private String archivoSubidoPor;
    private int archivoDiaSubido;
    private String archivoMesSubido;
    private int archivoAnioSubido;
    private String archivoPariente;

    NodoArchivo siguiente;

    // Constructor
    public NodoArchivo(String archivoNombreID, String archivoTipo, String archivoSubidoPor, int archivoDiaSubido, String archivoMesSubido, int archivoAnioSubido, String archivoPariente) {
        this(archivoNombreID, archivoTipo, archivoSubidoPor, archivoDiaSubido, archivoMesSubido, archivoAnioSubido, archivoPariente, null);
    }

    public NodoArchivo(String archivoNombreID, String archivoTipo, String archivoSubidoPor, int archivoDiaSubido, String archivoMesSubido, int archivoAnioSubido, String archivoPariente, NodoArchivo N) {
        this.archivoNombreID = archivoNombreID;
        this.archivoTipo = archivoTipo;
        this.archivoSubidoPor = archivoSubidoPor;
        this.archivoDiaSubido = archivoDiaSubido;
        this.archivoMesSubido = archivoMesSubido;
        this.archivoAnioSubido = archivoAnioSubido;
        this.archivoPariente = archivoPariente;
        this.siguiente = N;
    }

    // Getters y Setters
    public String getArchivoNombreID() {
        return archivoNombreID;
    }

    public void setArchivoNombreID(String archivoNombreID) {
        this.archivoNombreID = archivoNombreID;
    }

    public String getArchivoTipo() {
        return archivoTipo;
    }

    public void setArchivoTipo(String archivoTipo) {
        this.archivoTipo = archivoTipo;
    }

    public String getArchivoSubidoPor() {
        return archivoSubidoPor;
    }

    public void setArchivoSubidoPor(String archivoSubidoPor) {
        this.archivoSubidoPor = archivoSubidoPor;
    }

    public int getArchivoDiaSubido() {
        return archivoDiaSubido;
    }

    public void setArchivoDiaSubido(int archivoDiaSubido) {
        this.archivoDiaSubido = archivoDiaSubido;
    }

    public String getArchivoMesSubido() {
        return archivoMesSubido;
    }

    public void setArchivoMesSubido(String archivoMesSubido) {
        this.archivoMesSubido = archivoMesSubido;
    }

    public int getArchivoAnioSubido() {
        return archivoAnioSubido;
    }

    public void setArchivoAnioSubido(int archivoAnioSubido) {
        this.archivoAnioSubido = archivoAnioSubido;
    }

    public String getArchivoPariente() {
        return archivoPariente;
    }

    public void setArchivoPariente(String archivoPariente) {
        this.archivoPariente = archivoPariente;
    }

    public NodoArchivo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoArchivo siguiente) {
        this.siguiente = siguiente;
    }
}
