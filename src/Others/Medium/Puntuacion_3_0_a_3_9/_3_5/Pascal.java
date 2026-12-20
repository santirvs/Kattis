package Others.Medium.Puntuacion_3_0_a_3_9._3_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Pascal {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        // Usamos long para evitar desbordamientos si N es grande.
        long n = Long.parseLong(st.nextToken());

        long counter = solveCounter(n);
        System.out.println(counter);
    }

    /**
     * Calcula el valor final de 'counter' del programa en Pascal sin simular
     * el bucle desde N - 1 hasta 1.
     *
     * Justificación matemática:
     * - Si N == 1, el rango 0 downto 1 está vacío -> 0.
     * - Si N > 1, el bucle se detiene en el mayor divisor propio d < N.
     *   El número de iteraciones ejecutadas es (N - 1) - d + 1 = N - d.
     * - El mayor divisor propio de N es d = N / p, donde p es el menor factor
     *   primo de N (si N es primo, p = N y d = 1).
     */
    private static long solveCounter(long n) {
        if (n <= 1L) {
            return 0L;
        }

        // Buscamos el menor factor primo p de n probando divisores i desde 2.
        // Usamos i <= n / i en lugar de i * i <= n para evitar overflow.
        for (long i = 2L; i <= n / i; i++) {
            if (n % i == 0L) {
                // i es el menor factor primo; el mayor divisor propio es n / i.
                long greatestProperDivisor = n / i;
                return n - greatestProperDivisor;
            }
        }

        // Si no hay divisores en [2, sqrt(n)], n es primo: su mayor divisor
        // propio es 1, por lo que el bucle recorre n - 1 valores.
        return n - 1L;
    }

    /**
     * Obtiene el siguiente token de la entrada estándar ignorando líneas vacías,
     * compatible con Java 1.7.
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