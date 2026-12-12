package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Problema: How many 0's?
 *
 * Planteamiento:
 * Queremos contar el total de dígitos '0' escritos en la representación decimal
 * de todos los enteros en el intervalo cerrado [m, n], con 0 <= m <= n < 2^32.
 * La lectura termina cuando m < 0.
 *
 * Definimos countZerosUpTo(x) como el número total de ceros en los números de
 * 0 a x (sin ceros a la izquierda, salvo el propio 0). Entonces:
 *   - Si m == 0: respuesta = countZerosUpTo(n)
 *   - Si m >  0: respuesta = countZerosUpTo(n) - countZerosUpTo(m - 1)
 *
 * Conteo por posición decimal (place = 1, 10, 100, ...):
 * Para cada posición de peso 'place', dividimos x en tres partes:
 *   - higher = x / (place * 10)  -> dígitos a la izquierda de la posición actual
 *   - curr   = (x / place) % 10  -> dígito exactamente en la posición actual
 *   - lower  = x % place         -> dígitos a la derecha de la posición actual
 *
 * Solo contamos ceros cuando higher >= 1 para evitar ceros a la izquierda:
 *   - Si curr == 0: hay (higher - 1) bloques completos previos de tamaño 'place',
 *     más el bloque parcial actual con valores de 0 a lower -> (higher - 1) * place + lower + 1.
 *   - Si curr >  0: hay 'higher' bloques completos donde la posición actual es 0,
 *     cada uno con 'place' combinaciones a la derecha -> higher * place.
 *
 * Al final sumamos 1 por el cero explícito del número 0.
 *
 * Tipos de datos y complejidad:
 * - n puede llegar a 4294967295 (2^32 - 1) y el conteo acumulado alcanza
 *   3825876150, por lo que usamos 'long' en todo el cálculo.
 * - Tiempo: O(log10(n)) por caso (a lo sumo 10 iteraciones por consulta).
 * - Espacio: O(1) memoria auxiliar.
 */
public class HowMany0s {

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        StringBuilder out = new StringBuilder();

        while (true) {
            String first = scanner.next();
            if (first == null) {
                break;
            }

            long m = Long.parseLong(first);
            long n = Long.parseLong(scanner.next());

            if (m < 0) {
                break;
            }

            long ans = countZerosUpTo(n);
            if (m > 0) {
                ans -= countZerosUpTo(m - 1);
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Calcula cuántos dígitos '0' aparecen al escribir todos los enteros
     * desde 0 hasta x inclusive (con x >= 0).
     */
    private static long countZerosUpTo(long x) {
        if (x < 0) {
            return 0L;
        }

        // El propio número '0' aporta un dígito '0'.
        long total = 1L;
        long place = 1L;

        while (true) {
            long step = place * 10L;
            long higher = x / step;
            if (higher == 0L) {
                // No quedan dígitos no nulos a la izquierda de esta posición;
                // las posiciones más altas tampoco tendrán ceros no líderes.
                break;
            }

            long curr = (x / place) % 10L;
            long lower = x % place;

            if (curr == 0L) {
                total += (higher - 1L) * place + lower + 1L;
            } else {
                total += higher * place;
            }

            // Evitamos desbordamiento si place llegara a superar el rango de x.
            if (place > x / 10L) {
                break;
            }
            place = step;
        }

        return total;
    }

    /**
     * Lector rápido para leer pares (m, n) de forma eficiente.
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