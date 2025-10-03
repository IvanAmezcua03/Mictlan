package modelo.arbol;

public class NodoArbol {

    // Atributos
    String arbolNombreID;
    String arbolTipo;
    int arbolDiaPlantado;
    String arbolMesPlantado;
    int arbolAnioPlantado;
    String arbolEdad;
    String arbolEstado;
    String arbolPariente;

    NodoArbol aptSiguiente;

    // Constructores
    public NodoArbol(String arbolNombreID, String arbolTipo, int arbolDiaPlantado, String arbolMesPlantado,
                     int arbolAnioPlantado, String arbolEdad, String arbolEstado, String arbolPariente){
        this(arbolNombreID, arbolTipo, arbolDiaPlantado, arbolMesPlantado, arbolAnioPlantado, arbolEdad,
                arbolEstado, arbolPariente, null);
    }

    public NodoArbol(String arbolNombreID, String arbolTipo, int arbolDiaPlantado, String arbolMesPlantado,
                     int arbolAnioPlantado, String arbolEdad, String arbolEstado, String arbolPariente,
                     NodoArbol N){
        this.arbolNombreID = arbolNombreID;
        this.arbolTipo = arbolTipo;
        this.arbolDiaPlantado = arbolDiaPlantado;
        this.arbolMesPlantado = arbolMesPlantado;
        this.arbolAnioPlantado = arbolAnioPlantado;
        this.arbolEdad = arbolEdad;
        this.arbolEstado = arbolEstado;
        this.arbolPariente = arbolPariente;
        this.aptSiguiente = N;
    }

    // Getters y Setters


    public String getArbolNombreID() {
        return arbolNombreID;
    }

    public void setArbolNombreID(String arbolNombreID) {
        this.arbolNombreID = arbolNombreID;
    }

    public String getArbolTipo() {
        return arbolTipo;
    }

    public void setArbolTipo(String arbolTipo) {
        this.arbolTipo = arbolTipo;
    }

    public int getArbolDiaPlantado() {
        return arbolDiaPlantado;
    }

    public void setArbolDiaPlantado(int arbolDiaPlantado) {
        this.arbolDiaPlantado = arbolDiaPlantado;
    }

    public String getArbolMesPlantado() {
        return arbolMesPlantado;
    }

    public void setArbolMesPlantado(String arbolMesPlantado) {
        this.arbolMesPlantado = arbolMesPlantado;
    }

    public int getArbolAnioPlantado() {
        return arbolAnioPlantado;
    }

    public void setArbolAnioPlantado(int arbolAnioPlantado) {
        this.arbolAnioPlantado = arbolAnioPlantado;
    }

    public String getArbolEdad() {
        return arbolEdad;
    }

    public void setArbolEdad(String arbolEdad) {
        this.arbolEdad = arbolEdad;
    }

    public String getArbolEstado() {
        return arbolEstado;
    }

    public void setArbolEstado(String arbolEstado) {
        this.arbolEstado = arbolEstado;
    }

    public String getArbolPariente() {
        return arbolPariente;
    }

    public void setArbolPariente(String arbolPariente) {
        this.arbolPariente = arbolPariente;
    }

    public NodoArbol getAptSiguiente() {
        return aptSiguiente;
    }

    public void setAptSiguiente(NodoArbol aptSiguiente) {
        this.aptSiguiente = aptSiguiente;
    }
}
