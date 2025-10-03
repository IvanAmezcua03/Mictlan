package controlador.archivo;

import modelo.archivo.NodoArchivo;
import modelo.archivo.Archivo;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControladorArchivo {

    public static void serializarArchivo(Archivo archivo, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(archivoAJSON(archivo));
        }
    }

    public static Archivo deserializarArchivo(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            return jsonAArchivo(json.toString());
        }
    }

    private static String archivoAJSON2(Archivo archivo) {
        StringBuilder json = new StringBuilder("[");
        NodoArchivo current = archivo.getArchivo();
        while (current != null) {
            json.append(nodoArchivoAJSON(current));
            if (current.getSiguiente() != null) {
                json.append(",");
            }
            current = current.getSiguiente();
        }
        json.append("]");
        return json.toString();
    }

    private static String archivoAJSON(Archivo archivo) {
        List<NodoArchivo> archivosLista = new ArrayList<>();
        NodoArchivo current = archivo.getArchivo();

        // Collect all files into a list
        while (current != null) {
            archivosLista.add(current);
            current = current.getSiguiente();
        }

        // Reverse the list to ensure the new file is at the top
        Collections.reverse(archivosLista);

        // Convert the list to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < archivosLista.size(); i++) {
            json.append(nodoArchivoAJSON(archivosLista.get(i)));
            if (i < archivosLista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }

    private static String nodoArchivoAJSON(NodoArchivo nodo) {
        return "{"
                + "\"archivoNombreID\":\"" + nodo.getArchivoNombreID() + "\","
                + "\"archivoTipo\":\"" + nodo.getArchivoTipo() + "\","
                + "\"archivoSubidoPor\":\"" + nodo.getArchivoSubidoPor() + "\","
                + "\"archivoDiaSubido\":" + nodo.getArchivoDiaSubido() + ","
                + "\"archivoMesSubido\":\"" + nodo.getArchivoMesSubido() + "\","
                + "\"archivoAnioSubido\":" + nodo.getArchivoAnioSubido() + ","
                + "\"archivoPariente\":\"" + nodo.getArchivoPariente() + "\""
                + "}";
    }

    private static Archivo jsonAArchivo(String json) {
        Archivo archivo = new Archivo();
        json = json.trim();
        if (json.length() > 2) { // Verificar si la cadena JSON no está vacía
            json = json.substring(1, json.length() - 1).trim(); // Eliminar corchetes
            if (!json.isEmpty()) {
                String[] nodosJson = json.split("},");
                for (String nodoJson : nodosJson) {
                    if (!nodoJson.endsWith("}")) {
                        nodoJson += "}";
                    }
                    archivo.encolarArchivo(jsonANodoArchivo(nodoJson.trim()));
                }
            }
        }
        return archivo;
    }

    private static NodoArchivo jsonANodoArchivo(String json) {
        json = json.substring(1, json.length() - 1).trim(); // Eliminar llaves
        String[] pairs = json.split(",");
        String archivoNombreID = "", archivoTipo = "", archivoSubidoPor = "", archivoMesSubido = "", archivoPariente = "";
        int archivoDiaSubido = 0, archivoAnioSubido = 0;

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "archivoNombreID":
                    archivoNombreID = value;
                    break;
                case "archivoTipo":
                    archivoTipo = value;
                    break;
                case "archivoSubidoPor":
                    archivoSubidoPor = value;
                    break;
                case "archivoDiaSubido":
                    archivoDiaSubido = Integer.parseInt(value);
                    break;
                case "archivoMesSubido":
                    archivoMesSubido = value;
                    break;
                case "archivoAnioSubido":
                    archivoAnioSubido = Integer.parseInt(value);
                    break;
                case "archivoPariente":
                    archivoPariente = value;
                    break;
            }
        }
        return new NodoArchivo(archivoNombreID, archivoTipo, archivoSubidoPor, archivoDiaSubido, archivoMesSubido, archivoAnioSubido, archivoPariente);
    }
}