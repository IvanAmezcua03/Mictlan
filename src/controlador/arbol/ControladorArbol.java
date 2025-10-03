package controlador.arbol;

import modelo.arbol.NodoArbol;
import modelo.arbol.Arbol;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControladorArbol {

    public static void serializarArbol(Arbol arbol, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(arbolAJSON(arbol));
        }
    }

    public static Arbol deserializarArbol(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            return jsonAArbol(json.toString());
        }
    }

    private static String arbolAJSON2(Arbol arbol) {
        StringBuilder json = new StringBuilder("[");
        NodoArbol current = arbol.getArbol();
        while (current != null) {
            json.append(nodoArbolAJSON(current));
            if (current.getAptSiguiente() != null) {
                json.append(",");
            }
            current = current.getAptSiguiente();
        }
        json.append("]");
        return json.toString();
    }

    private static String arbolAJSON(Arbol arbol) {
        List<NodoArbol> arbolesLista = new ArrayList<>();
        NodoArbol current = arbol.getArbol();

        // Collect all trees into a list
        while (current != null) {
            arbolesLista.add(current);
            current = current.getAptSiguiente();
        }

        // Reverse the list to ensure the new tree is at the top
        Collections.reverse(arbolesLista);

        // Convert the list to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < arbolesLista.size(); i++) {
            json.append(nodoArbolAJSON(arbolesLista.get(i)));
            if (i < arbolesLista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }

    private static String nodoArbolAJSON(NodoArbol nodo) {
        return "{"
                + "\"arbolNombreID\":\"" + nodo.getArbolNombreID() + "\","
                + "\"arbolTipo\":\"" + nodo.getArbolTipo() + "\","
                + "\"arbolDiaPlantado\":" + nodo.getArbolDiaPlantado() + ","
                + "\"arbolMesPlantado\":\"" + nodo.getArbolMesPlantado() + "\","
                + "\"arbolAnioPlantado\":\"" + nodo.getArbolAnioPlantado() + "\","
                + "\"arbolEdad\":\"" + nodo.getArbolEdad() + "\","
                + "\"arbolEstado\":\"" + nodo.getArbolEstado() + "\","
                + "\"arbolPariente\":\"" + nodo.getArbolPariente() + "\""
                + "}";
    }

    private static Arbol jsonAArbol(String json) {
        Arbol arbol = new Arbol();
        json = json.trim();
        if (json.length() > 2) { // Verificar si la cadena JSON no está vacía
            json = json.substring(1, json.length() - 1).trim(); // Eliminar corchetes
            if (!json.isEmpty()) {
                String[] nodosJson = json.split("},");
                for (String nodoJson : nodosJson) {
                    if (!nodoJson.endsWith("}")) {
                        nodoJson += "}";
                    }
                    arbol.encolarArbol(jsonANodoArbol(nodoJson.trim()));
                }
            }
        }
        return arbol;
    }

    private static NodoArbol jsonANodoArbol(String json) {
        json = json.substring(1, json.length() - 1).trim(); // Eliminar llaves
        String[] pairs = json.split(",");
        String arbolNombreID = "", arbolTipo = "", arbolMesPlantado = "", arbolEdad = "",
                arbolEstado = "", arbolPariente = "";
        int arbolDiaPlantado = 0, arbolAnioPlantado = 0;

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "arbolNombreID":
                    arbolNombreID = value;
                    break;
                case "arbolTipo":
                    arbolTipo = value;
                    break;
                case "arbolDiaPlantado":
                    arbolDiaPlantado = Integer.parseInt(value);
                    break;
                case "arbolMesPlantado":
                    arbolMesPlantado = value;
                    break;
                case "arbolAnioPlantado":
                    arbolAnioPlantado = Integer.parseInt(value);
                    break;
                case "arbolEdad":
                    arbolEdad = value;
                    break;
                case "arbolEstado":
                    arbolEstado = value;
                    break;
                case "arbolPariente":
                    arbolPariente = value;
                    break;
            }
        }
        return new NodoArbol(arbolNombreID, arbolTipo, arbolDiaPlantado, arbolMesPlantado, arbolAnioPlantado, arbolEdad, arbolEstado, arbolPariente);
    }
}