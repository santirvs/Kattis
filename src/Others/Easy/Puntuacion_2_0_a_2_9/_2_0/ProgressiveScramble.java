package Others.Easy.Puntuacion_2_0_a_2_9._2_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ProgressiveScramble {

    // Alfabeto de 27 símbolos: índice 0 para espacio (' ') y 1..26 para 'a'..'z'
    private static final String ALPHABET = " abcdefghijklmnopqrstuvwxyz";
    private static final int MOD = 27;

    /**
     * Convierte un carácter permitido (' ' o 'a'..'z') a su valor numérico en [0, 26].
     */
    private static int charToValue(char c) {
        if (c == ' ') {
            return 0;
        }
        return (c - 'a') + 1;
    }

    /**
     * Convierte un valor numérico en [0, 26] a su carácter correspondiente.
     */
    private static char valueToChar(int value) {
        return ALPHABET.charAt(value);
    }

    /**
     * Cifra un mensaje usando sumas acumuladas módulo 27:
     *   s_0 = u_0
     *   s_i = s_{i-1} + u_i
     *   salida_i = ALPHABET[s_i mod 27]
     */
    private static String encrypt(String message) {
        StringBuilder result = new StringBuilder(message.length());
        int runningSum = 0;

        for (int i = 0; i < message.length(); i++) {
            int u = charToValue(message.charAt(i));
            runningSum = (runningSum + u) % MOD;
            result.append(valueToChar(runningSum));
        }

        return result.toString();
    }

    /**
     * Descifra un mensaje invirtiendo la suma acumulada módulo 27:
     *   u_0 = v_0 mod 27
     *   u_i = (v_i - v_{i-1}) mod 27   (ajustado para evitar residuos negativos)
     */
    private static String decrypt(String message) {
        StringBuilder result = new StringBuilder(message.length());
        int prevValue = 0;

        for (int i = 0; i < message.length(); i++) {
            int currentValue = charToValue(message.charAt(i));
            // En Java, el operador % puede devolver valores negativos si currentValue < prevValue.
            // Sumar MOD antes de aplicar % MOD garantiza un resultado positivo en [0, 26].
            int originalValue = (currentValue - prevValue + MOD) % MOD;
            result.append(valueToChar(originalValue));
            prevValue = currentValue;
        }

        return result.toString();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = reader.readLine();
        if (firstLine == null || firstLine.trim().length() == 0) {
            return;
        }

        int n = Integer.parseInt(firstLine.trim());
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < n; i++) {
            String line = reader.readLine();
            if (line == null) {
                break;
            }

            // Cada línea tiene el formato: "<modo> <mensaje>"
            // Carácter 0: 'e' o 'd'
            // Carácter 1: un único espacio separador (' ')
            // Subcadena desde índice 2 hasta el final: el mensaje exacto (con todos sus espacios)
            char mode = line.charAt(0);
            String message = line.substring(2);

            if (mode == 'e') {
                output.append(encrypt(message)).append('\n');
            } else {
                output.append(decrypt(message)).append('\n');
            }
        }

        System.out.print(output.toString());
    }
}