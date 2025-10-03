package controlador.solicitud;

import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControladorSolicitud {

    public static void serializarSolicitud(Solicitud solicitud, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(solicitudAJSON(solicitud));
        }
    }

    public static Solicitud deserializarSolicitud(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            return jsonASolicitud(json.toString());
        }
    }

    private static String solicitudAJSON(Solicitud solicitud) {
        List<NodoSolicitud> solicitudLista = new ArrayList<>();
        NodoSolicitud current = solicitud.getSolicitud();

        // Collect all requests into a list
        while (current != null) {
            solicitudLista.add(current);
            current = current.getSiguiente();
        }

        // Reverse the list to ensure the new request is at the top
        Collections.reverse(solicitudLista);

        // Convert the list to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < solicitudLista.size(); i++) {
            json.append(nodoSolicitudAJSON(solicitudLista.get(i)));
            if (i < solicitudLista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }

    private static String nodoSolicitudAJSON(NodoSolicitud nodo) {
        return "{"
                + "\"solicitudID\":\"" + nodo.getSolicitudID() + "\","
                + "\"solicitudTipo\":\"" + nodo.getSolicitudTipo() + "\","
                + "\"solicitud\":\"" + nodo.getSolicitud() + "\","
                + "\"solicitudEstado\":\"" + nodo.getSolicitudEstado() + "\","
                + "\"solicitudUsuarioID\":\"" + nodo.getSolicitudUsuarioID() + "\""
                + "}";
    }

    private static Solicitud jsonASolicitud(String json) {
        Solicitud solicitud = new Solicitud();
        json = json.trim();
        if (json.length() > 2) { // Verify if the JSON string is not empty
            json = json.substring(1, json.length() - 1).trim(); // Remove brackets
            if (!json.isEmpty()) {
                String[] nodosJson = json.split("},");
                for (String nodoJson : nodosJson) {
                    if (!nodoJson.endsWith("}")) {
                        nodoJson += "}";
                    }
                    solicitud.agregarSolicitud(jsonANodoSolicitud(nodoJson.trim()));
                }
            }
        }
        return solicitud;
    }

    private static NodoSolicitud jsonANodoSolicitud(String json) {
        json = json.substring(1, json.length() - 1).trim(); // Remove braces
        String[] pairs = json.split(",");
        String solicitudID = "", solicitudTipo = "", solicitud = "", solicitudEstado = "", solicitudUsuarioID = "";

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            if (keyValue.length < 2) {
                continue; // Skip if the pair does not contain both key and value
            }
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "solicitudID":
                    solicitudID = value;
                    break;
                case "solicitudTipo":
                    solicitudTipo = value;
                    break;
                case "solicitud":
                    solicitud = value;
                    break;
                case "solicitudEstado":
                    solicitudEstado = value;
                    break;
                case "solicitudUsuarioID":
                    solicitudUsuarioID = value;
                    break;
            }
        }
        return new NodoSolicitud(solicitudID, solicitudTipo, solicitud, solicitudEstado, solicitudUsuarioID);
    }
}