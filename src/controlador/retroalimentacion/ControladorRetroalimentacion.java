package controlador.retroalimentacion;

import modelo.retroalimentacion.NodoRetroalimentacion;
import modelo.retroalimentacion.Retroalimentacion;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControladorRetroalimentacion {

    public static void serializarRetroalimentacion(Retroalimentacion retroalimentacion, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(retroalimentacionAJSON(retroalimentacion));
        }
    }

    public static Retroalimentacion deserializarRetroalimentacion(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            return jsonARetroalimentacion(json.toString());
        }
    }

    private static String retroalimentacionAJSON(Retroalimentacion retroalimentacion) {
        List<NodoRetroalimentacion> retroalimentacionLista = new ArrayList<>();
        NodoRetroalimentacion current = retroalimentacion.getRetroalimentacion();

        // Collect all feedback into a list
        while (current != null) {
            retroalimentacionLista.add(current);
            current = current.getSiguiente();
        }

        // Reverse the list to ensure the new feedback is at the top
        Collections.reverse(retroalimentacionLista);

        // Convert the list to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < retroalimentacionLista.size(); i++) {
            json.append(nodoRetroalimentacionAJSON(retroalimentacionLista.get(i)));
            if (i < retroalimentacionLista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }

    private static String nodoRetroalimentacionAJSON(NodoRetroalimentacion nodo) {
        return "{"
                + "\"retroalimentacionID\":\"" + nodo.getRetroalimentacionID() + "\","
                + "\"retroalimentacion\":\"" + nodo.getRetroalimentacion() + "\","
                + "\"retroalimentacionEstado\":\"" + nodo.getRetroalimentacionEstado() + "\","
                + "\"retroalimentacionUsuarioID\":\"" + nodo.getRetroalimentacionUsuarioID() + "\""
                + "}";
    }

    private static Retroalimentacion jsonARetroalimentacion(String json) {
        Retroalimentacion retroalimentacion = new Retroalimentacion();
        json = json.trim();
        if (json.length() > 2) { // Verify if the JSON string is not empty
            json = json.substring(1, json.length() - 1).trim(); // Remove brackets
            if (!json.isEmpty()) {
                String[] nodosJson = json.split("},");
                for (String nodoJson : nodosJson) {
                    if (!nodoJson.endsWith("}")) {
                        nodoJson += "}";
                    }
                    retroalimentacion.agregarRetroalimentacion(jsonANodoRetroalimentacion(nodoJson.trim()));
                }
            }
        }
        return retroalimentacion;
    }

    private static NodoRetroalimentacion jsonANodoRetroalimentacion(String json) {
        json = json.substring(1, json.length() - 1).trim(); // Remove braces
        String[] pairs = json.split(",");
        String retroalimentacionID = "", retroalimentacion = "", retroalimentacionEstado = "", retroalimentacionUsuarioID = "";

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "retroalimentacionID":
                    retroalimentacionID = value;
                    break;
                case "retroalimentacion":
                    retroalimentacion = value;
                    break;
                case "retroalimentacionEstado":
                    retroalimentacionEstado = value;
                    break;
                case "retroalimentacionUsuarioID":
                    retroalimentacionUsuarioID = value;
                    break;
            }
        }
        return new NodoRetroalimentacion(retroalimentacionID, retroalimentacion, retroalimentacionEstado, retroalimentacionUsuarioID);
    }
}