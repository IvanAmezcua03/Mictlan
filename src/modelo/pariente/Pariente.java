package modelo.pariente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class Pariente {

    public NodoPariente pariente;

    public Pariente() {
        this.pariente = null;
    }

    public NodoPariente getPariente() {
        return pariente;
    }

    public void encolarPariente(NodoPariente NP) {
        if (this.pariente == null) {
            this.pariente = NP;
        } else {
            NodoPariente aux = this.pariente;
            while (aux.aptSiguiente != null) {
                aux = aux.aptSiguiente;
            }
            aux.aptSiguiente = NP;
        }

    }

    public String obtenerPariente(String parienteID) {
        NodoPariente aux = pariente;
        StringBuilder valores = new StringBuilder();
        while (aux != null) {
            if (aux.getParienteNombreID().equals(parienteID)) {
                valores.append(aux.getParienteNombreID()).append(",");
                valores.append(aux.getParienteNombreCompleto()).append(",");
                valores.append(aux.getParienteDiaNacimiento()).append(",");
                valores.append(aux.getParienteMesNacimiento()).append(",");
                valores.append(aux.getParienteAnioNacimiento()).append(",");
                valores.append(aux.getParienteDiaFallecimiento()).append(",");
                valores.append(aux.getParienteMesFallecimiento()).append(",");
                valores.append(aux.getParienteAnioFallecimiento()).append(",");
                valores.append(aux.getParienteUbicacionEntierro()).append(",");
                valores.append(aux.getParienteUbicacionCementerio());
                break;
            }
            aux = aux.getAptSiguiente();
        }
        return valores.toString();
    }


    public void desencolarPariente() {
        NodoPariente aux = pariente;
        if (pariente == null) {
            System.out.println("La cola de parientes esta vacía.");
            JOptionPane.showMessageDialog(null, "La cola de parientes esta vacía.");
        } else {
            if (aux.aptSiguiente == null) {
                pariente = null;
            } else {
                pariente = aux.aptSiguiente;
            }
            System.out.println("Primer pariente eliminado.");
        }
    }

    public NodoPariente recorrerParientes(String nombreID) {
        NodoPariente aux = pariente;
        while (aux != null) {
            if (aux.getParienteNombreID().equals(nombreID)) {
                return aux;
            }
            aux = aux.aptSiguiente;
        }
        return null;
    }


    public void agregarParienteATabla(DefaultTableModel model) {
        NodoPariente aux = pariente;
        if (aux == null) {
            throw new IllegalStateException("No hay parientes registrados.");
        } else {
            while (aux != null) {
                model.addRow(new Object[]{
                        aux.getParienteNombreID(),
                        aux.getParienteNombreCompleto(),
                        aux.getParienteDiaNacimiento(),
                        aux.getParienteMesNacimiento(),
                        aux.getParienteAnioNacimiento(),
                        aux.getParienteDiaFallecimiento(),
                        aux.getParienteMesFallecimiento(),
                        aux.getParienteAnioFallecimiento(),
                        aux.getParienteUbicacionEntierro(),
                        aux.getParienteUbicacionCementerio()
                });
                aux = aux.getAptSiguiente();
            }
        }
    }

    public String[] obtenerTodosParientesIDs() {
        List<String> ids = new ArrayList<>();
        NodoPariente aux = pariente;
        while (aux != null) {
            ids.add(aux.getParienteNombreID());
            aux = aux.getAptSiguiente();
        }
        return ids.toArray(new String[0]);
    }
}
