package controlador.usuario;

import modelo.usuario.Usuario;
import modelo.usuario.NodoUsuario;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControladorUsuario {

    public static void serializarUsuario(Usuario usuario, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(usuarioAJSON(usuario));
        }
    }

    public static Usuario deserializarUsuario(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            return jsonAUsuario(json.toString());
        }
    }

    private static String usuarioAJSON(Usuario usuario) {
        List<NodoUsuario> usuariosLista = new ArrayList<>();
        NodoUsuario current = usuario.getUsuario();

        // Collect all users into a list
        while (current != null) {
            usuariosLista.add(current);
            current = current.getAptSiguiente();
        }

        // Reverse the list to ensure the new user is at the top
        Collections.reverse(usuariosLista);

        // Convert the list to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < usuariosLista.size(); i++) {
            json.append(nodoUsuarioAJSON(usuariosLista.get(i)));
            if (i < usuariosLista.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }

    private static String nodoUsuarioAJSON(NodoUsuario nodo) {
        return "{"
                + "\"usuarioNombreID\":\"" + nodo.getUsuarioNombreID() + "\","
                + "\"usuarioNombreCompleto\":\"" + nodo.getUsuarioNombreCompleto() + "\","
                + "\"usuarioContrasena\":\"" + nodo.getUsuarioContrasena() + "\","
                + "\"usuarioCorreo\":\"" + nodo.getUsuarioCorreo() + "\","
                + "\"usuarioTelefono\":\"" + nodo.getUsuarioTelefono() + "\","
                + "\"usuarioTipoDeMemebresia\":\"" + nodo.getUsuarioTipoDeMemebresia() + "\","
                + "\"usuarioMetoDePago\":\"" + nodo.getUsuarioMetoDePago() + "\","
                + "\"usuarioRol\":\"" + nodo.getUsuarioRol().name() + "\""
                + "}";
    }

    private static Usuario jsonAUsuario(String json) {
        Usuario usuario = new Usuario();
        json = json.trim();
        if (json.length() > 2) { // Verificar si la cadena JSON no está vacía
            json = json.substring(1, json.length() - 1).trim(); // Eliminar corchetes
            if (!json.isEmpty()) {
                String[] nodosJson = json.split("},");
                for (String nodoJson : nodosJson) {
                    if (!nodoJson.endsWith("}")) {
                        nodoJson += "}";
                    }
                    usuario.pushUsuario(jsonANodoUsuario(nodoJson.trim()));
                }
            }
        }
        return usuario;
    }

    private static NodoUsuario jsonANodoUsuario(String json) {
        json = json.substring(1, json.length() - 1).trim(); // Eliminar llaves
        String[] pairs = json.split(",");
        String usuarioNombreID = "", usuarioNombreCompleto = "", usuarioContrasena = "",
                usuarioCorreo = "", usuarioTelefono = "", usuarioTipoDeMemebresia = "",
                usuarioMetoDePago = "";
        NodoUsuario.UsuarioRol usuarioRol = null;

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "usuarioNombreID":
                    usuarioNombreID = value;
                    break;
                case "usuarioNombreCompleto":
                    usuarioNombreCompleto = value;
                    break;
                case "usuarioContrasena":
                    usuarioContrasena = value;
                    break;
                case "usuarioCorreo":
                    usuarioCorreo = value;
                    break;
                case "usuarioTelefono":
                    usuarioTelefono = value;
                    break;
                case "usuarioTipoDeMemebresia":
                    usuarioTipoDeMemebresia = value;
                    break;
                case "usuarioMetoDePago":
                    usuarioMetoDePago = value;
                    break;
                case "usuarioRol":
                    usuarioRol = NodoUsuario.UsuarioRol.valueOf(value);
                    break;
            }
        }
        return new NodoUsuario(usuarioNombreID, usuarioNombreCompleto, usuarioContrasena,
                usuarioCorreo, usuarioTelefono, usuarioTipoDeMemebresia, usuarioMetoDePago, usuarioRol);
    }
}