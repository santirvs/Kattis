package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Problema: Playfair Cipher.
 *
 * Planteamiento general:
 * - Construye una tabla 5x5 a partir de la frase clave (sin espacios, sin duplicados
 *   y omitiendo 'q'), completando con el resto del alfabeto 'a'-'z' en orden.
 * - Elimina espacios del texto plano y forma digrafos de manera incremental:
 *   * Si queda un unico caracter, se empareja con 'x' y avanza 1.
 *   * Si dos caracteres consecutivos son iguales, se empareja el primero con 'x'
 *     y avanza 1 (alterando los digrafos restantes segun especifica el enunciado).
 *   * Si son distintos, se cifran juntos y avanza 2.
 * - Aplica las reglas de misma fila, misma columna o rectangulo y emite en MAYUSCULAS.
 *
 * Riesgos y casos borde:
 * - Se usa BufferedReader.readLine() directamente (no StringTokenizer) para conservar
 *   el contenido exacto de cada linea y evitar problemas con saltos de linea.
 * - El enunciado garantiza que no hay "xx" ni 'x' final que provoquen bucles,
 *   y el avance explicito por indice garantiza terminacion en O(L).
 *
 * Complejidad:
 * - Tiempo: O(K + L) donde K es la longitud de la clave y L la del texto.
 * - Espacio: O(L) para el texto sin espacios y la salida.
 */
public class PlayFairCipher {

    private static final int SIZE = 5;

    public static void main(String[] args) throws IOException {
        // Fase 1: Lectura de las dos lineas de entrada (clave y texto plano).
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String keyLine = br.readLine();
        String textLine = br.readLine();
        if (keyLine == null || textLine == null) {
            return;
        }

        // Fase 2: Construccion de la matriz 5x5 y tablas de posicion (fila/columna).
        char[][] board = new char[SIZE][SIZE];
        int[] rowOf = new int[26];
        int[] colOf = new int[26];
        boolean[] used = new boolean[26];
        used['q' - 'a'] = true; // 'q' no participa en el alfabeto de Playfair.

        int cell = 0;

        // 2a. Insertar letras unicas de la clave en orden de aparicion.
        for (int i = 0; i < keyLine.length(); i++) {
            char ch = keyLine.charAt(i);
            if (ch == ' ' || ch == 'q') {
                continue;
            }
            int idx = ch - 'a';
            if (!used[idx]) {
                used[idx] = true;
                int r = cell / SIZE;
                int c = cell % SIZE;
                board[r][c] = ch;
                rowOf[idx] = r;
                colOf[idx] = c;
                cell++;
            }
        }

        // 2b. Rellenar las casillas restantes con el alfabeto 'a'-'z' (sin 'q').
        for (int idx = 0; idx < 26; idx++) {
            if (!used[idx]) {
                used[idx] = true;
                int r = cell / SIZE;
                int c = cell % SIZE;
                char ch = (char) ('a' + idx);
                board[r][c] = ch;
                rowOf[idx] = r;
                colOf[idx] = c;
                cell++;
            }
        }

        // Fase 3: Eliminar espacios del texto plano para formar el flujo de caracteres.
        StringBuilder clean = new StringBuilder(textLine.length());
        for (int i = 0; i < textLine.length(); i++) {
            char ch = textLine.charAt(i);
            if (ch != ' ') {
                clean.append(ch);
            }
        }

        // Fase 4: Segmentacion incremental y cifrado digrafo a digrafo.
        StringBuilder cipher = new StringBuilder(clean.length() * 2);
        int len = clean.length();
        int i = 0;

        while (i < len) {
            char first = clean.charAt(i);
            char second;

            // Invariante: si no hay pareja o ambos son iguales, se inserta 'x' tras
            // 'first' y solo se consume 'first' (i += 1); en caso contrario, se
            // consumen ambos caracteres (i += 2).
            if (i + 1 >= len || clean.charAt(i + 1) == first) {
                second = 'x';
                i += 1;
            } else {
                second = clean.charAt(i + 1);
                i += 2;
            }

            int idx1 = first - 'a';
            int idx2 = second - 'a';
            int r1 = rowOf[idx1];
            int c1 = colOf[idx1];
            int r2 = rowOf[idx2];
            int c2 = colOf[idx2];

            char enc1;
            char enc2;

            if (r1 == r2) {
                // Misma fila: desplazar una columna a la derecha con wrap-around.
                enc1 = board[r1][(c1 + 1) % SIZE];
                enc2 = board[r2][(c2 + 1) % SIZE];
            } else if (c1 == c2) {
                // Misma columna: desplazar una fila hacia abajo con wrap-around.
                enc1 = board[(r1 + 1) % SIZE][c1];
                enc2 = board[(r2 + 1) % SIZE][c2];
            } else {
                // Rectangulo: intercambiar columnas manteniendo la fila de cada letra.
                enc1 = board[r1][c2];
                enc2 = board[r2][c1];
            }

            // Fase 5: Salida en mayusculas.
            cipher.append(Character.toUpperCase(enc1));
            cipher.append(Character.toUpperCase(enc2));
        }

        System.out.println(cipher.toString());
    }
}