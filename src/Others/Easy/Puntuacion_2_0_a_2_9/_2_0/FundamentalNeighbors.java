package Others.Easy.Puntuacion_2_0_a_2_9._2_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class FundamentalNeighbors {

    /**
     * Calcula base^exp de forma exacta usando exponenciación binaria en long.
     */
    private static long powLong(long base, int exp) {
        long result = 1L;
        long currentBase = base;
        int currentExp = exp;

        while (currentExp > 0) {
            if ((currentExp & 1) == 1) {
                result *= currentBase;
            }
            currentExp >>= 1;
            if (currentExp > 0) {
                currentBase *= currentBase;
            }
        }
        return result;
    }

    /**
     * Calcula el "vecino" de n > 1:
     * Si n = p_1^(e_1) * p_2^(e_2) * ... * p_k^(e_k),
     * el vecino es e_1^(p_1) * e_2^(p_2) * ... * e_k^(p_k).
     */
    private static long computeNeighbor(int n) {
        long neighbor = 1L;
        int temp = n;

        // 1. Probar el factor primo 2
        int exp2 = 0;
        while ((temp & 1) == 0) {
            exp2++;
            temp >>= 1;
        }
        if (exp2 > 0) {
            // Primo p = 2, exponente e = exp2 -> aporta exp2^2
            neighbor *= powLong(exp2, 2);
        }

        // 2. Probar divisores impares d = 3, 5, 7, ... hasta sqrt(temp)
        for (int d = 3; (long) d * d <= temp; d += 2) {
            if (temp % d == 0) {
                int exp = 0;
                while (temp % d == 0) {
                    exp++;
                    temp /= d;
                }
                // Primo p = d, exponente e = exp -> aporta exp^d
                neighbor *= powLong(exp, d);
            }
        }

        // 3. Si queda un residuo mayor que 1, es un factor primo con exponente 1:
        //    Primo p = temp, exponente e = 1 -> aporta 1^temp = 1 (no altera el producto)
        return neighbor;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();
        String line;

        // La entrada termina en EOF (end of file), con un entero por línea
        while ((line = reader.readLine()) != null) {
            StringTokenizer st = new StringTokenizer(line);
            while (st.hasMoreTokens()) {
                int n = Integer.parseInt(st.nextToken());
                long neighbor = computeNeighbor(n);
                output.append(n).append(' ').append(neighbor).append('\n');
            }
        }

        System.out.print(output.toString());
    }
}