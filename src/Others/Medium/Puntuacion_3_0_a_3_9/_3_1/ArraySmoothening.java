package Others.Medium.Puntuacion_3_0_a_3_9._3_1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * PROBLEMA: Array Smoothening
 * Límite: 1 s | 1024 MB | Compatible con Java 1.7
 *
 * PLANTEAMIENTO GENERAL:
 * ----------------------
 * Dado un arreglo 'a' de tamaño 'n' y un entero 'k', debemos eliminar exactamente
 * 'k' elementos para minimizar la frecuencia máxima de cualquier valor restante.
 *
 * 1) CONTEO DE FRECUENCIAS:
 *    - En lugar de trabajar con los valores originales (que pueden ser grandes o
 *      dispersos), nos importa cuántas veces aparece cada valor distinto.
 *    - Ordenamos una copia del arreglo (o usamos ordenación primitiva) para agrupar
 *      valores iguales en O(n log n) sin depender del rango de los números ni
 *      generar sobrecarga de HashMap/autoboxing.
 *    - Guardamos en 'freqs' la frecuencia de cada valor distinto.
 *
 * 2) MONOTONÍA Y BÚSQUEDA BINARIA SOBRE LA RESPUESTA:
 *    - Supongamos que queremos que ningún valor supere una frecuencia máxima 'M'
 *      (con 0 <= M <= maxFreq).
 *    - Si un valor tiene frecuencia 'f':
 *        * Si f <= M: no necesitamos borrar ninguna de sus copias.
 *        * Si f > M: debemos borrar exactamente (f - M) copias para bajarlo a M.
 *    - El número mínimo de eliminaciones necesarias para lograr tope 'M' es:
 *        removals(M) = sum_{f > M} (f - M)
 *    - 'removals(M)' es no creciente conforme aumenta 'M': a mayor tope permitido,
 *      hacen falta menos o iguales eliminaciones.
 *    - Por tanto, podemos buscar binariamente el menor 'M' en [0, maxFreq] tal que
 *      removals(M) <= k.
 *
 * 3) ELIMINACIÓN EXACTA DE 'k' ELEMENTOS:
 *    - Si alcanzamos el tope 'M' usando 'S <= k' eliminaciones, los 'k - S'
 *      borrados restantes pueden aplicarse a elementos de valores con frecuencia
 *      <= M (o a copias extra que no superen M), manteniendo la frecuencia
 *      máxima en 'M' (o menos).
 *
 * COMPLEJIDAD:
 * ------------
 * - Tiempo: O(n log n) por la ordenación inicial + O(m log(maxFreq)) para la
 *   búsqueda binaria, donde m <= n es el número de valores distintos y maxFreq <= n.
 *   En Java 1.7, con E/S rápida, entra holgadamente en 1 segundo.
 * - Memoria: O(n) en arreglos primitivos (pocos megabytes frente a 1024 MB).
 */
public class ArraySmoothening {

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner(System.in);

        String nToken = scanner.next();
        if (nToken == null) {
            return;
        }
        int n = Integer.parseInt(nToken);
        long k = Long.parseLong(scanner.next());

        if (n <= 0) {
            System.out.println(0);
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(scanner.next());
        }

        // Si se eliminan todos los elementos (o más que n), no queda ninguno.
        if (k >= n) {
            System.out.println(0);
            return;
        }

        // Paso 1: Ordenar para agrupar elementos iguales contiguos y contar frecuencias.
        // Arrays.sort sobre int[] usa Dual-Pivot Quicksort en Java 7 (sin autoboxing).
        Arrays.sort(arr);

        int[] freqs = new int[n];
        int distinctCount = 0;
        int maxFreq = 0;

        int i = 0;
        while (i < n) {
            int j = i + 1;
            while (j < n && arr[j] == arr[i]) {
                j++;
            }
            int count = j - i;
            freqs[distinctCount++] = count;
            if (count > maxFreq) {
                maxFreq = count;
            }
            i = j;
        }

        // Paso 2: Búsqueda binaria sobre la frecuencia máxima posible M en [0, maxFreq].
        int low = 0;
        int high = maxFreq;
        int answer = maxFreq;

        while (low <= high) {
            int mid = low + ((high - low) >>> 1);
            long neededRemovals = countRemovalsForCap(freqs, distinctCount, mid);

            if (neededRemovals <= k) {
                // Es factible dejar la frecuencia máxima en 'mid'; probamos un tope menor.
                answer = mid;
                high = mid - 1;
            } else {
                // Hacen falta más de 'k' eliminaciones para bajar a 'mid'; subimos el tope.
                low = mid + 1;
            }
        }

        System.out.println(answer);
    }

    /**
     * Calcula cuántas eliminaciones son necesarias como mínimo para que ningún
     * valor tenga una frecuencia mayor que 'cap'.
     */
    private static long countRemovalsForCap(int[] freqs, int distinctCount, int cap) {
        long removals = 0L;
        for (int idx = 0; idx < distinctCount; idx++) {
            int f = freqs[idx];
            if (f > cap) {
                removals += (long) (f - cap);
            }
        }
        return removals;
    }

    /**
     * Lector rápido basado en BufferedReader y StringTokenizer para archivos grandes.
     */
    private static class FastScanner {
        private final BufferedReader br;
        private StringTokenizer st;

        FastScanner(java.io.InputStream in) {
            this.br = new BufferedReader(new InputStreamReader(in));
        }

        String next() throws IOException {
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