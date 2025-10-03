package utilidades;

import java.util.Random;
public class GenerarID {
    public String generarID() {
        StringBuilder id = new StringBuilder(12);
        Random random = new Random();
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";

        for (int i = 0; i < 12; i++) {
            if (i % 2 == 0) {
                id.append(numbers.charAt(random.nextInt(numbers.length())));
            } else {
                id.append(letters.charAt(random.nextInt(letters.length())));
            }
        }

        return id.toString();
    }
}
