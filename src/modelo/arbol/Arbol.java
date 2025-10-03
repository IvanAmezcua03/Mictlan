package modelo.arbol;

import modelo.archivo.NodoArchivo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Arbol {

    public NodoArbol arbol;

    public Arbol(){
        arbol = null;
    }

    public NodoArbol getArbol() {
        return arbol;
    }

    public void encolarArbol(NodoArbol NA){
        if(arbol == null){
            arbol = NA;
        } else {
            NodoArbol aux = arbol;
            while(aux.getAptSiguiente() != null){
                aux = aux.getAptSiguiente();
            }
            aux.setAptSiguiente(NA);
        }
    }

    public String obtenerArbol(String arbolID) {
        NodoArbol aux = arbol;
        StringBuilder valores = new StringBuilder();
        while (aux != null) {
            if (aux.getArbolNombreID().equals(arbolID)) {
                valores.append(aux.getArbolNombreID()).append(",");
                valores.append(aux.getArbolTipo()).append(",");
                valores.append(aux.getArbolDiaPlantado()).append(",");
                valores.append(aux.getArbolMesPlantado()).append(",");
                valores.append(aux.getArbolAnioPlantado()).append(",");
                valores.append(aux.getArbolEdad()).append(",");
                valores.append(aux.getArbolEstado()).append(",");
                valores.append(aux.getArbolPariente());
                break;
            }
            aux = aux.getAptSiguiente();
        }
        return valores.toString();
    }

    public void desencolarArbol(){
        NodoArbol aux = arbol;
        if (arbol == null) {
            System.out.println("La cola de archivos está vacía.");
            JOptionPane.showMessageDialog(null, "La cola de archivos está vacía.");
        } else {
            if (aux.getAptSiguiente() == null) {
                arbol = null;
            } else {
                arbol = aux.getAptSiguiente();
            }
            System.out.println("Primer archivo eliminado.");
        }
    }

    public NodoArbol recorrerArboles(String nombreID){
        NodoArbol aux = arbol;
        while(aux != null){
            if(aux.getArbolNombreID().equals(nombreID)){
                return aux;
            }
            aux = aux.getAptSiguiente();
        }
        return null;
    }

    public void agregarArbolATabla(DefaultTableModel model) {
        NodoArbol aux = arbol;
        if (aux == null) {
            throw new IllegalStateException("No hay árboles registrados.");
        } else {
            while (aux != null) {
                model.addRow(new Object[]{
                        aux.getArbolNombreID(),
                        aux.getArbolTipo(),
                        aux.getArbolDiaPlantado(),
                        aux.getArbolMesPlantado(),
                        aux.getArbolAnioPlantado(),
                        aux.getArbolEdad(),
                        aux.getArbolEstado(),
                        aux.getArbolPariente()
                });
                aux = aux.getAptSiguiente();
            }
        }
    }

}
