package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class RationalArithmetic {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int numOps = Integer.parseInt(st.nextToken());

        for (int i = 0; i < numOps; i++) {
            st = nextTokenSource(br, st);
            long x1 = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            long y1 = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            char op = st.nextToken().charAt(0);
            st = nextTokenSource(br, st);
            long x2 = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            long y2 = Long.parseLong(st.nextToken());

            long num = 0L;
            long den = 1L;

            if (op == '+') {
                num = x1 * y2 + x2 * y1;
                den = y1 * y2;
            } else if (op == '-') {
                num = x1 * y2 - x2 * y1;
                den = y1 * y2;
            } else if (op == '*') {
                num = x1 * x2;
                den = y1 * y2;
            } else if (op == '/') {
                num = x1 * y2;
                den = y1 * x2;
            }

            // ==========================================================
            // RACIONALIZACIÓN / REDUCCIÓN A FORMA IRREDUCIBLE
            // ==========================================================

            // Paso 1: Caso especial cuando el numerador es 0.
            // Matemáticamente 0 / den siempre se simplifica a 0 / 1
            // (con el denominador positivo).
            if (num == 0L) {
                den = 1L;
            } else {
                // Paso 2: Normalización del signo.
                // El signo negativo nunca debe quedar en el denominador.
                // - Si den < 0 y num > 0 -> ambos se invierten (el '-' sube al numerador).
                // - Si den < 0 y num < 0 -> ambos se invierten (la fracción queda positiva).
                if (den < 0L) {
                    num = -num;
                    den = -den;
                }

                // Paso 3: Cálculo del Máximo Común Divisor (MCD).
                // Usamos el valor absoluto de num porque den ya es positivo (> 0)
                // y el algoritmo de Euclides requiere entradas no negativas.
                long absNum = (num < 0L) ? -num : num;
                long g = gcd(absNum, den);

                // Paso 4: Reducción de la fracción.
                // Al dividir ambos términos por su MCD, obtenemos la fracción
                // equivalente más pequeña posible (gcd(|num|, den) == 1).
                num /= g;
                den /= g;
            }

            out.append(num).append(" / ").append(den).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Algoritmo de Euclides iterativo para calcular el MCD(a, b).
     * Propiedad: gcd(a, b) = gcd(b, a % b) hasta que b sea 0.
     * En ese momento, 'a' contiene el máximo común divisor.
     */
    private static long gcd(long a, long b) {
        while (b != 0L) {
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }

    /**
     * Obtiene el siguiente token ignorando líneas vacías, compatible con Java 1.7.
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