package utilidades;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class RestriccionesTextField {

    // Restricción para sólo letras
    public static void soloLetras(KeyEvent evt) {
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c != (char) KeyEvent.VK_SPACE)) {
            evt.consume();
        }
    }

    // Restricción para sólo números
    public static void soloNumeros(KeyEvent evt) {
        char c = evt.getKeyChar();
        if ((c < '0' || c > '9')) {
            evt.consume();
        }
    }

    // Restricción para un número de teléfono (10 dígitos)
    public static void telefono(KeyEvent evt, JTextField jtfUsuarioTelefono) {
        char c = evt.getKeyChar();
        if ((c < '0' || c > '9') || jtfUsuarioTelefono.getText().length() >= 10) {
            evt.consume();
        }
    }

    // Restricción para un correo electrónico
    public static void email(KeyEvent evt, JTextField jtfUsuarioEmail) {
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c < '0' || c > '9') && (c != '@') && (c != '.') &&
                (c != '_') && (c != '-') || jtfUsuarioEmail.getText().length() >= 50) {
            evt.consume();
        }
    }

    // Restricción para un ID de usuario (15 dígitos ya sean letras, números, _ o -)
    public static void idUsuario(KeyEvent evt, JTextField jtfUsuarioID) {
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c < '0' || c > '9') && (c != '_') && (c != '-') ||
                jtfUsuarioID.getText().length() >= 15) {
            evt.consume();
        }
    }

    // Restricción para una contraseña de usuario (20 dígitos ya sean letras, números, _ o -)
    public static void contrasena(KeyEvent evt, JTextField jtfUsuarioContrasena) {
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c < '0' || c > '9') && (c != '_') && (c != '-') ||
                jtfUsuarioContrasena.getText().length() >= 20) {
            evt.consume();
        }
    }
}
