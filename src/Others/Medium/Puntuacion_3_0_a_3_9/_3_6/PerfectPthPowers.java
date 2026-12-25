package Others.Medium.Puntuacion_3_0_a_3_9._3_6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PerfectPthPowers {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        while (true) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }

            long x = Long.parseLong(st.nextToken());
            if (x == 0L) {
                break;
            }

            out.append(maxPthPower(x)).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Devuelve el mayor entero positivo p tal que x = b^p para algún entero b.
     * Utiliza long para manejar de forma segura x = Integer.MIN_VALUE.
     */
    private static int maxPthPower(long x) {
        if (x == 1L || x == -1L) {
            return 1;
        }

        boolean isNegative = (x < 0L);
        long absX = isNegative ? -x : x;

        int g = 0;

        // Extraer el factor primo 2 primero
        if ((absX & 1L) == 0L) {
            int exp = 0;
            while ((absX & 1L) == 0L) {
                absX >>>= 1;
                exp++;
            }
            g = gcd(g, exp);
        }

        // Probar divisores impares desde 3 hasta sqrt(absX)
        for (long d = 3L; d * d <= absX && g != 1; d += 2L) {
            if (absX % d == 0L) {
                int exp = 0;
                while (absX % d == 0L) {
                    absX /= d;
                    exp++;
                }
                g = gcd(g, exp);
            }
        }

        // Si queda un factor primo > 1, su exponente es 1
        if (absX > 1L) {
            return 1;
        }

        // Un número negativo no puede ser potencia par de ningún entero:
        // nos quedamos con el mayor divisor impar de g.
        if (isNegative) {
            while ((g & 1) == 0) {
                g >>>= 1;
            }
        }

        return g;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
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