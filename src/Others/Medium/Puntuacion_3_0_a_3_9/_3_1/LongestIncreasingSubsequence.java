package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class LongestIncreasingSubsequence {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        // El enunciado indica que la entrada termina en EOF (end of file).
        while (true) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            int n = Integer.parseInt(st.nextToken());

            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                st = nextTokenSource(br, st);
                if (st == null) {
                    return;
                }
                a[i] = Integer.parseInt(st.nextToken());
            }

            int[] lisIndices = findLISIndices(a, n);

            // Primera línea por caso: longitud de la LIS.
            out.append(lisIndices.length).append('\n');

            // Segunda línea por caso: índices (0-based) en orden ascendente.
            for (int i = 0; i < lisIndices.length; i++) {
                if (i > 0) {
                    out.append(' ');
                }
                out.append(lisIndices[i]);
            }
            out.append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Encuentra los índices (en base 0 y en orden ascendente) de una subsecuencia
     * estrictamente creciente de longitud máxima en el arreglo 'a' de tamaño 'n'.
     * Complejidad temporal: O(n log n). Complejidad espacial: O(n).
     */
    private static int[] findLISIndices(int[] a, int n) {
        if (n == 0) {
            return new int[0];
        }

        // tailVal[len - 1]: menor valor final posible para una subsecuencia
        // estrictamente creciente de longitud 'len' formada hasta ahora.
        int[] tailVal = new int[n];

        // tailIdx[len - 1]: índice en 'a' del elemento final correspondiente a tailVal[len - 1].
        int[] tailIdx = new int[n];

        // parent[i]: índice del elemento anterior a 'a[i]' en la subsecuencia que termina en 'i',
        // o -1 si 'a[i]' inicia la subsecuencia.
        int[] parent = new int[n];

        // lisLen: longitud actual de la subsecuencia creciente más larga encontrada.
        int lisLen = 0;

        for (int i = 0; i < n; i++) {
            int x = a[i];

            // Buscamos la primera posición en [0, lisLen - 1] donde tailVal[pos] >= x.
            // Usamos >= porque la secuencia debe ser ESTRICTAMENTE creciente:
            // un valor igual no puede ir después de otro igual como incremento.
            int pos = lowerBound(tailVal, lisLen, x);

            // Si pos > 0, el elemento que precede a 'x' en la subsecuencia de longitud (pos + 1)
            // es el mejor final de longitud 'pos', es decir, tailIdx[pos - 1].
            parent[i] = (pos > 0) ? tailIdx[pos - 1] : -1;

            // Actualizamos el mejor final (mínimo valor posible y su índice) para la longitud (pos + 1).
            tailVal[pos] = x;
            tailIdx[pos] = i;

            // Si 'x' era mayor que todos los finales actuales, extendemos la longitud máxima.
            if (pos == lisLen) {
                lisLen++;
            }
        }

        // Reconstruimos los índices retrocediendo desde el último elemento de la LIS.
        int[] result = new int[lisLen];
        int curr = tailIdx[lisLen - 1];
        for (int k = lisLen - 1; k >= 0; k--) {
            result[k] = curr;
            curr = parent[curr];
        }

        return result;
    }

    /**
     * Búsqueda binaria sobre el prefijo ordenado arr[0 .. size - 1]:
     * devuelve el menor índice en [0, size] tal que arr[idx] >= target.
     */
    private static int lowerBound(int[] arr, int size, int target) {
        int left = 0;
        int right = size;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    /**
     * Garantiza tener un StringTokenizer con al menos un token disponible
     * leyendo líneas no vacías de BufferedReader hasta EOF.
     */
    private static StringTokenizer nextTokenSource(BufferedReader br, StringTokenizer current)
            throws IOException {
        while (current == null || !current.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            String trimmed = line.trim();
            if (trimmed.length() > 0) {
                current = new StringTokenizer(trimmed);
            }
        }
        return current;
    }
}