package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Problema: Clock Pictures
 *
 * Planteamiento (diferencias cíclicas):
 * Rotar la cámara o el reloj desplaza todos los ángulos de las manecillas por
 * una misma constante módulo FULL_CIRCLE (360000), conservando exactamente
 * las distancias angulares consecutivas en sentido horario alrededor del círculo.
 *
 * Pasos:
 * 1. Ordenamos ascendentemente los n ángulos de cada imagen: a[0..n-1] y b[0..n-1].
 * 2. Construimos el arreglo 'gapsA' de tamaño n con los huecos consecutivos:
 *      - gapsA[i] = a[i + 1] - a[i] para 0 <= i < n - 1
 *      - gapsA[n - 1] = (FULL_CIRCLE - a[n - 1]) + a[0]
 *    Hacemos lo mismo para la segunda imagen obteniendo 'gapsB'.
 * 3. Ambas imágenes representan la misma configuración relativa (salvo rotación)
 *    si y solo si 'gapsB' aparece como subarreglo contiguo dentro de
 *    'gapsA + gapsA' (tamaño 2 * n), lo cual verificamos con KMP.
 *
 * Complejidad:
 * - Tiempo: O(n log n) debido a la ordenación de n ángulos; construir las
 *   diferencias toma O(n) y KMP sobre longitud 2 * n toma O(n).
 * - Espacio: O(n) para almacenar los ángulos, diferencias y tabla LPS de KMP.
 */
public class ClockPictures {

    private static final int FULL_CIRCLE = 360000;

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        String first = scanner.next();
        if (first == null) {
            return;
        }

        int n = Integer.parseInt(first);
        int[] anglesA = new int[n];
        int[] anglesB = new int[n];

        for (int i = 0; i < n; i++) {
            anglesA[i] = Integer.parseInt(scanner.next());
        }
        for (int i = 0; i < n; i++) {
            anglesB[i] = Integer.parseInt(scanner.next());
        }

        int[] gapsA = computeCyclicGaps(anglesA);
        int[] gapsB = computeCyclicGaps(anglesB);

        if (isSubarray(doubled(gapsA), gapsB)) {
            System.out.println("possible");
        } else {
            System.out.println("impossible");
        }
    }

    /**
     * Ordena los ángulos en sentido horario y calcula los n huecos angulares
     * consecutivos modulo 360000, cerrando el ciclo desde el último al primero.
     */
    private static int[] computeCyclicGaps(int[] angles) {
        int n = angles.length;
        int[] sorted = Arrays.copyOf(angles, n);
        Arrays.sort(sorted);

        int[] gaps = new int[n];
        for (int i = 0; i < n - 1; i++) {
            gaps[i] = sorted[i + 1] - sorted[i];
        }
        gaps[n - 1] = (FULL_CIRCLE - sorted[n - 1]) + sorted[0];
        return gaps;
    }

    /**
     * Duplica un arreglo de tamaño n en un nuevo arreglo de tamaño 2 * n
     * para buscar cualquier rotación cíclica como subarreglo contiguo.
     */
    private static int[] doubled(int[] arr) {
        int n = arr.length;
        int[] res = new int[2 * n];
        for (int i = 0; i < n; i++) {
            res[i] = arr[i];
            res[i + n] = arr[i];
        }
        return res;
    }

    /**
     * Comprueba si 'pattern' aparece como subarreglo contiguo dentro de 'text'
     * en tiempo lineal O(|text| + |pattern|) usando KMP.
     */
    private static boolean isSubarray(int[] text, int[] pattern) {
        int m = pattern.length;
        if (m == 0) {
            return true;
        }
        if (text.length < m) {
            return false;
        }

        int[] lps = buildLps(pattern);
        int i = 0; // índice en text
        int j = 0; // índice en pattern

        while (i < text.length) {
            if (text[i] == pattern[j]) {
                i++;
                j++;
                if (j == m) {
                    return true;
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return false;
    }

    /**
     * Construye el arreglo LPS (Longest Proper Prefix which is also Suffix)
     * para el patrón de enteros en O(m).
     */
    private static int[] buildLps(int[] pattern) {
        int m = pattern.length;
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern[i] == pattern[len]) {
                len++;
                lps[i] = len;
                i++;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i] = 0;
                i++;
            }
        }
        return lps;
    }

    /**
     * Lector rápido basado en BufferedReader y StringTokenizer.
     */
    private static class FastScanner {
        private final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer st;

        private String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return null;
                }
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
    }
}