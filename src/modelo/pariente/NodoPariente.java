package modelo.pariente;

public class NodoPariente {

    // Atributos
    String parienteNombreID;
    String parienteNombreCompleto;
    int parienteDiaNacimiento;
    String parienteMesNacimiento;
    int parienteAnioNacimiento;
    int parienteDiaFallecimiento;
    String parienteMesFallecimiento;
    int parienteAnioFallecimiento;
    String parienteUbicacionEntierro;
    String parienteUbicacionCementerio;

    NodoPariente aptSiguiente;

    // Constructores

    public NodoPariente(String parienteNombreID, String parienteNombreCompleto, int parienteDiaNacimiento,
                        String parienteMesNacimiento, int parienteAnioNacimiento, int parienteDiaFallecimiento,
                        String parienteMesFallecimiento, int parienteAnioFallecimiento,
                        String parienteUbicacionEntierro, String parienteUbicacionCementerio) {
        this(parienteNombreID, parienteNombreCompleto, parienteDiaNacimiento, parienteMesNacimiento,
             parienteAnioNacimiento, parienteDiaFallecimiento, parienteMesFallecimiento,
             parienteAnioFallecimiento, parienteUbicacionEntierro, parienteUbicacionCementerio, null);
    }


    public NodoPariente(String parienteNombreID, String parienteNombreCompleto, int parienteDiaNacimiento,
                        String parienteMesNacimiento, int parienteAnioNacimiento, int parienteDiaFallecimiento,
                        String parienteMesFallecimiento, int parienteAnioFallecimiento,
                        String parienteUbicacionEntierro, String parienteUbicacionCementerio,
                        NodoPariente NP) {
        this.parienteNombreID = parienteNombreID;
        this.parienteNombreCompleto = parienteNombreCompleto;
        this.parienteDiaNacimiento = parienteDiaNacimiento;
        this.parienteMesNacimiento = parienteMesNacimiento;
        this.parienteAnioNacimiento = parienteAnioNacimiento;
        this.parienteDiaFallecimiento = parienteDiaFallecimiento;
        this.parienteMesFallecimiento = parienteMesFallecimiento;
        this.parienteAnioFallecimiento = parienteAnioFallecimiento;
        this.parienteUbicacionEntierro = parienteUbicacionEntierro;
        this.parienteUbicacionCementerio = parienteUbicacionCementerio;
        this.aptSiguiente = NP;
    }

    // Getters y Setters


    public String getParienteNombreID() {
        return parienteNombreID;
    }

    public void setParienteNombreID(String parienteNombreID) {
        this.parienteNombreID = parienteNombreID;
    }

    public String getParienteNombreCompleto() {
        return parienteNombreCompleto;
    }

    public void setParienteNombreCompleto(String parienteNombreCompleto) {
        this.parienteNombreCompleto = parienteNombreCompleto;
    }

    public int getParienteDiaNacimiento() {
        return parienteDiaNacimiento;
    }

    public void setParienteDiaNacimiento(int parienteDiaNacimiento) {
        this.parienteDiaNacimiento = parienteDiaNacimiento;
    }

    public String getParienteMesNacimiento() {
        return parienteMesNacimiento;
    }

    public void setParienteMesNacimiento(String parienteMesNacimiento) {
        this.parienteMesNacimiento = parienteMesNacimiento;
    }

    public int getParienteAnioNacimiento() {
        return parienteAnioNacimiento;
    }

    public void setParienteAnioNacimiento(int parienteAnioNacimiento) {
        this.parienteAnioNacimiento = parienteAnioNacimiento;
    }

    public int getParienteDiaFallecimiento() {
        return parienteDiaFallecimiento;
    }

    public void setParienteDiaFallecimiento(int parienteDiaFallecimiento) {
        this.parienteDiaFallecimiento = parienteDiaFallecimiento;
    }

    public String getParienteMesFallecimiento() {
        return parienteMesFallecimiento;
    }

    public void setParienteMesFallecimiento(String parienteMesFallecimiento) {
        this.parienteMesFallecimiento = parienteMesFallecimiento;
    }

    public int getParienteAnioFallecimiento() {
        return parienteAnioFallecimiento;
    }

    public void setParienteAnioFallecimiento(int parienteAnioFallecimiento) {
        this.parienteAnioFallecimiento = parienteAnioFallecimiento;
    }

    public String getParienteUbicacionEntierro() {
        return parienteUbicacionEntierro;
    }

    public void setParienteUbicacionEntierro(String parienteUbicacionEntierro) {
        this.parienteUbicacionEntierro = parienteUbicacionEntierro;
    }

    public String getParienteUbicacionCementerio() {
        return parienteUbicacionCementerio;
    }

    public void setParienteUbicacionCementerio(String parienteUbicacionCementerio) {
        this.parienteUbicacionCementerio = parienteUbicacionCementerio;
    }

    public NodoPariente getAptSiguiente() {
        return aptSiguiente;
    }

    public void setAptSiguiente(NodoPariente aptSiguiente) {
        this.aptSiguiente = aptSiguiente;
    }
}
