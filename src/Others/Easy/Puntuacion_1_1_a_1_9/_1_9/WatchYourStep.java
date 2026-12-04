package Others.Easy.Puntuacion_1_1_a_1_9._1_9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

/**
 * Solución para el problema "Watch Your Step" en Java 1.7.
 *
 * Planteamiento matemático:
 * 1. Para ir de (xA, yA) a (xB, yB) moviéndose únicamente hacia la derecha (+x)
 *    y hacia arriba (+y), se necesitan dx = (xB - xA) pasos a la derecha y
 *    dy = (yB - yA) pasos hacia arriba. Si dx < 0 o dy < 0, existen 0 caminos.
 * 2. En caso contrario, el número total de caminos sin obstáculos es el coeficiente
 *    binomial C(dx + dy, dx).
 * 3. Para evitar las dos minas M1 y M2 aplicamos el Principio de Inclusión-Exclusión:
 *      Total = caminos(S -> T)
 *            - caminos(S -> M1 -> T)
 *            - caminos(S -> M2 -> T)
 *            + caminos(S -> M1 -> M2 -> T)
 *            + caminos(S -> M2 -> M1 -> T)
 *    donde caminos(A -> B -> C) = caminos(A -> B) * caminos(B -> C).
 * 4. Se utiliza BigInteger para evitar desbordamientos en los coeficientes binomiales
 *    cuando las coordenadas sean grandes.
 */
public class WatchYourStep {

    /**
     * Calcula el coeficiente binomial C(n, k) de forma exacta usando BigInteger.
     */
    private static BigInteger binomial(long n, long k) {
        if (k < 0 || k > n) {
            return BigInteger.ZERO;
        }
        // Aprovechamos la simetría C(n, k) = C(n, n - k) para hacer menos iteraciones.
        if (k > n - k) {
            k = n - k;
        }

        BigInteger result = BigInteger.ONE;
        for (long i = 1; i <= k; i++) {
            // En cada paso i, el producto acumulado es siempre divisible exactamente por i.
            result = result.multiply(BigInteger.valueOf(n - i + 1))
                    .divide(BigInteger.valueOf(i));
        }
        return result;
    }

    /**
     * Calcula el número de caminos monótonos (solo derecha y arriba) desde (x1, y1) hasta (x2, y2).
     */
    private static BigInteger countPaths(long x1, long y1, long x2, long y2) {
        long dx = x2 - x1;
        long dy = y2 - y1;

        // No está permitido retroceder hacia la izquierda ni hacia abajo.
        if (dx < 0 || dy < 0) {
            return BigInteger.ZERO;
        }

        return binomial(dx + dy, dx);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) {
            return;
        }

        StringTokenizer st = new StringTokenizer(line);

        // Coordenadas iniciales S = (sx, sy)
        long sx = Long.parseLong(st.nextToken());
        long sy = Long.parseLong(st.nextToken());

        // Coordenadas de destino T = (tx, ty)
        long tx = Long.parseLong(st.nextToken());
        long ty = Long.parseLong(st.nextToken());

        // Coordenadas de la primera mina M1 = (m1x, m1y)
        long m1x = Long.parseLong(st.nextToken());
        long m1y = Long.parseLong(st.nextToken());

        // Coordenadas de la segunda mina M2 = (m2x, m2y)
        long m2x = Long.parseLong(st.nextToken());
        long m2y = Long.parseLong(st.nextToken());

        // 1. Todos los caminos posibles de S a T sin restricciones
        BigInteger totalPaths = countPaths(sx, sy, tx, ty);

        // 2. Caminos que pasan por la mina M1: (S -> M1) * (M1 -> T)
        BigInteger throughM1 = countPaths(sx, sy, m1x, m1y)
                .multiply(countPaths(m1x, m1y, tx, ty));

        // 3. Caminos que pasan por la mina M2: (S -> M2) * (M2 -> T)
        BigInteger throughM2 = countPaths(sx, sy, m2x, m2y)
                .multiply(countPaths(m2x, m2y, tx, ty));

        // 4. Caminos que pasan primero por M1 y luego por M2: (S -> M1) * (M1 -> M2) * (M2 -> T)
        BigInteger throughM1ThenM2 = countPaths(sx, sy, m1x, m1y)
                .multiply(countPaths(m1x, m1y, m2x, m2y))
                .multiply(countPaths(m2x, m2y, tx, ty));

        // 5. Caminos que pasan primero por M2 y luego por M1: (S -> M2) * (M2 -> M1) * (M1 -> T)
        BigInteger throughM2ThenM1 = countPaths(sx, sy, m2x, m2y)
                .multiply(countPaths(m2x, m2y, m1x, m1y))
                .multiply(countPaths(m1x, m1y, tx, ty));

        // Aplicamos inclusión-exclusión:
        // Total - M1 - M2 + (M1 -> M2) + (M2 -> M1)
        BigInteger validPaths = totalPaths
                .subtract(throughM1)
                .subtract(throughM2)
                .add(throughM1ThenM2)
                .add(throughM2ThenM1);

        System.out.println(validPaths);
    }
}