package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Posterize {

    private static final long INF = Long.MAX_VALUE / 4;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) return;

        StringTokenizer st = new StringTokenizer(line);
        int D = Integer.parseInt(st.nextToken()); // Número de intensidades distintas
        int K = Integer.parseInt(st.nextToken()); // Número máximo de valores permitidos

        long[] r = new long[D];
        long[] p = new long[D];

        for (int i = 0; i < D; i++) {
            st = new StringTokenizer(br.readLine());
            r[i] = Long.parseLong(st.nextToken());
            p[i] = Long.parseLong(st.nextToken());
        }

        // Caso trivial: si podemos elegir al menos tantos colores como los existentes,
        // el error cuadrático mínimo es exactamente 0.
        if (K >= D) {
            System.out.println(0);
            return;
        }

        /* =========================================================================
         * 1. SUMAS PREFIJAS PARA CÁLCULO DE ERROR EN O(1):
         *
         * Expandimos la suma de errores cuadráticos para un valor candidato v:
         *   sum p_i * (r_i - v)^2 = sum(p_i * r_i^2) - 2*v*sum(p_i * r_i) + v^2*sum(p_i)
         *
         * Al usar enteros de 64 bits (long), evitamos errores de precisión de double
         * y posibles desbordamientos (overflow) de int.
         * =========================================================================
         */
        long[] sumP = new long[D + 1];
        long[] sumPR = new long[D + 1];
        long[] sumPR2 = new long[D + 1];

        for (int i = 0; i < D; i++) {
            sumP[i + 1] = sumP[i] + p[i];
            sumPR[i + 1] = sumPR[i] + p[i] * r[i];
            sumPR2[i + 1] = sumPR2[i] + p[i] * r[i] * r[i];
        }

        /* =========================================================================
         * 2. PRECÁLCULO DE cost[l][r] EN O(D^2):
         *
         * El entero v que minimiza el error en el intervalo [l..r] es siempre el
         * más cercano a la media ponderada (sumPR / sumP). Como la división entera
         * trunca hacia abajo (floor), basta con probar v1 = floor(mean) y
         * v2 = v1 + 1 (ceil, si es <= 255).
         * =========================================================================
         */
        long[][] cost = new long[D][D];

        for (int left = 0; left < D; left++) {
            for (int right = left; right < D; right++) {
                long sP = sumP[right + 1] - sumP[left];
                long sPR = sumPR[right + 1] - sumPR[left];
                long sPR2 = sumPR2[right + 1] - sumPR2[left];

                long v1 = sPR / sP; // floor(media ponderada)
                long err1 = sPR2 - 2L * v1 * sPR + v1 * v1 * sP;

                long bestErr = err1;

                if (v1 < 255) {
                    long v2 = v1 + 1; // ceil(media ponderada)
                    long err2 = sPR2 - 2L * v2 * sPR + v2 * v2 * sP;
                    if (err2 < bestErr) {
                        bestErr = err2;
                    }
                }

                cost[left][right] = bestErr;
            }
        }

        /* =========================================================================
         * 3. PROGRAMACIÓN DINÁMICA EN O(K * D^2):
         *
         * dp[k][i] = mínimo error cuadrático al agrupar las primeras i intensidades
         *            (índices 0 .. i-1) utilizando exactamente k valores permitidos.
         *
         * - Caso base (k = 1): todo el prefijo [0 .. i-1] va en un único grupo.
         * - Transición: probamos todos los posibles puntos de corte j, donde los
         *   primeros k - 1 grupos cubren [0 .. j-1] y el último grupo cubre [j .. i-1].
         * =========================================================================
         */
        long[][] dp = new long[K + 1][D + 1];

        for (int k = 0; k <= K; k++) {
            for (int i = 0; i <= D; i++) {
                dp[k][i] = INF;
            }
        }

        // Caso base: 1 solo valor permitido
        for (int i = 1; i <= D; i++) {
            dp[1][i] = cost[0][i - 1];
        }

        // Transiciones para k = 2 .. K
        for (int k = 2; k <= K; k++) {
            for (int i = k; i <= D; i++) {
                long best = INF;
                for (int j = k - 1; j < i; j++) {
                    long candidate = dp[k - 1][j] + cost[j][i - 1];
                    if (candidate < best) {
                        best = candidate;
                    }
                }
                dp[k][i] = best;
            }
        }

        // Respuesta final: agrupar las D intensidades usando K valores permitidos
        System.out.println(dp[K][D]);
    }
}