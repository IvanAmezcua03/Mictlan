package modelo.archivo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Archivo {

    public NodoArchivo archivo;

    public Archivo(){
        this.archivo = null;
    }

    public NodoArchivo getArchivo() {
        return archivo;
    }

    public void encolarArchivo(NodoArchivo NA){
        if(archivo == null){
            archivo = NA;
        } else {
            NodoArchivo aux = archivo;
            while(aux.getSiguiente() != null){
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(NA);
        }
    }

    public String obtenerArchivo(String archivoID) {
        NodoArchivo aux = archivo;
        StringBuilder valores = new StringBuilder();
        while (aux != null) {
            if (aux.getArchivoNombreID().equals(archivoID)) {
                valores.append(aux.getArchivoNombreID()).append(",");
                valores.append(aux.getArchivoTipo()).append(",");
                valores.append(aux.getArchivoSubidoPor()).append(",");
                valores.append(aux.getArchivoDiaSubido()).append(",");
                valores.append(aux.getArchivoMesSubido()).append(",");
                valores.append(aux.getArchivoAnioSubido()).append(",");
                valores.append(aux.getArchivoPariente());
                break;
            }
            aux = aux.getSiguiente();
        }
        return valores.toString();
    }

    public void desencolarArchivo() {
        NodoArchivo aux = archivo;
        if (archivo == null) {
            System.out.println("La cola de archivos está vacía.");
            JOptionPane.showMessageDialog(null, "La cola de archivos está vacía.");
        } else {
            if (aux.getSiguiente() == null) {
                archivo = null;
            } else {
                archivo = aux.getSiguiente();
            }
            System.out.println("Primer archivo eliminado.");
        }
    }

    public NodoArchivo recorrerArchivos(String nombreID) {
        NodoArchivo aux = archivo;
        while (aux != null) {
            if (aux.getArchivoNombreID().equals(nombreID)) {
                return aux;
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public void agregarArchivoATabla(DefaultTableModel model) {
        NodoArchivo aux = archivo;
        if (aux == null) {
            throw new IllegalStateException("No hay archivos registrados.");
        } else {
            while (aux != null) {
                model.addRow(new Object[]{
                        aux.getArchivoNombreID(),
                        aux.getArchivoTipo(),
                        aux.getArchivoSubidoPor(),
                        aux.getArchivoDiaSubido(),
                        aux.getArchivoMesSubido(),
                        aux.getArchivoAnioSubido(),
                        aux.getArchivoPariente()
                });
                aux = aux.getSiguiente();
            }
        }
    }
}
