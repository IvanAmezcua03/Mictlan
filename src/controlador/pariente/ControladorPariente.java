package controlador.pariente;

import modelo.pariente.NodoPariente;
import modelo.pariente.Pariente;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControladorPariente {

    public static void serializarPariente(Pariente pariente, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(parienteAJSON(pariente));
        }
    }

    public static Pariente deserializarPariente(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            return jsonAPariente(json.toString());
        }
    }

    private static String parienteAJSON2(Pariente pariente) {
        StringBuilder json = new StringBuilder("[");
        NodoPariente current = pariente.getPariente();
        while (current != null) {
            json.append(nodoParienteAJSON(current));
            if (current.getAptSiguiente() != null) {
                json.append(",");
            }
            current = current.getAptSiguiente();
        }
        json.append("]");
        return json.toString();
    }

    private static String parienteAJSON(Pariente pariente) {
        List<NodoPariente> parientesLista = new ArrayList<>();
        NodoPariente current = pariente.getPariente();

        // Collect all relatives into a list
        while (current != null) {
            parientesLista.add(current);
            current = current.getAptSiguiente();
        }

        // Reverse the list to ensure the new relative is at the top
        Collections.reverse(parientesLista);

        // Convert the list to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < parientesLista.size(); i++) {
            json.append(nodoParienteAJSON(parientesLista.get(i)));
            if (i < parientesLista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }

    private static String nodoParienteAJSON(NodoPariente nodo) {
        return "{"
                + "\"parienteNombreID\":\"" + nodo.getParienteNombreID() + "\","
                + "\"parienteNombreCompleto\":\"" + nodo.getParienteNombreCompleto() + "\","
                + "\"parienteDiaNacimiento\":" + nodo.getParienteDiaNacimiento() + ","
                + "\"parienteMesNacimiento\":\"" + nodo.getParienteMesNacimiento() + "\","
                + "\"parienteAnioNacimiento\":" + nodo.getParienteAnioNacimiento() + ","
                + "\"parienteDiaFallecimiento\":" + nodo.getParienteDiaFallecimiento() + ","
                + "\"parienteMesFallecimiento\":\"" + nodo.getParienteMesFallecimiento() + "\","
                + "\"parienteAnioFallecimiento\":" + nodo.getParienteAnioFallecimiento() + ","
                + "\"parienteUbicacionEntierro\":\"" + nodo.getParienteUbicacionEntierro() + "\","
                + "\"parienteUbicacionCementerio\":\"" + nodo.getParienteUbicacionCementerio() + "\""
                + "}";
    }

    private static Pariente jsonAPariente(String json) {
        Pariente pariente = new Pariente();
        json = json.trim();
        if (json.length() > 2) { // Verificar si la cadena JSON no está vacía
            json = json.substring(1, json.length() - 1).trim(); // Eliminar corchetes
            if (!json.isEmpty()) {
                String[] nodosJson = json.split("},");
                for (String nodoJson : nodosJson) {
                    if (!nodoJson.endsWith("}")) {
                        nodoJson += "}";
                    }
                    pariente.encolarPariente(jsonANodoPariente(nodoJson.trim()));
                }
            }
        }
        return pariente;
    }

    private static NodoPariente jsonANodoPariente(String json) {
        json = json.substring(1, json.length() - 1).trim(); // Eliminar llaves
        String[] pairs = json.split(",");
        String parienteNombreID = "", parienteNombreCompleto = "", parienteMesNacimiento = "",
                parienteMesFallecimiento = "", parienteUbicacionEntierro = "", parienteUbicacionCementerio = "";
        int parienteDiaNacimiento = 0, parienteAnioNacimiento = 0, parienteDiaFallecimiento = 0, parienteAnioFallecimiento = 0;

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "parienteNombreID":
                    parienteNombreID = value;
                    break;
                case "parienteNombreCompleto":
                    parienteNombreCompleto = value;
                    break;
                case "parienteDiaNacimiento":
                    parienteDiaNacimiento = Integer.parseInt(value);
                    break;
                case "parienteMesNacimiento":
                    parienteMesNacimiento = value;
                    break;
                case "parienteAnioNacimiento":
                    parienteAnioNacimiento = Integer.parseInt(value);
                    break;
                case "parienteDiaFallecimiento":
                    parienteDiaFallecimiento = Integer.parseInt(value);
                    break;
                case "parienteMesFallecimiento":
                    parienteMesFallecimiento = value;
                    break;
                case "parienteAnioFallecimiento":
                    parienteAnioFallecimiento = Integer.parseInt(value);
                    break;
                case "parienteUbicacionEntierro":
                    parienteUbicacionEntierro = value;
                    break;
                case "parienteUbicacionCementerio":
                    parienteUbicacionCementerio = value;
                    break;
            }
        }
        return new NodoPariente(parienteNombreID, parienteNombreCompleto, parienteDiaNacimiento,
                parienteMesNacimiento, parienteAnioNacimiento, parienteDiaFallecimiento,
                parienteMesFallecimiento, parienteAnioFallecimiento, parienteUbicacionEntierro,
                parienteUbicacionCementerio);
    }
}