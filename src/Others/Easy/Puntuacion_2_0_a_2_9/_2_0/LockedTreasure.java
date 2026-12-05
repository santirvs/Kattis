package Others.Easy.Puntuacion_2_0_a_2_9._2_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class LockedTreasure {

    // Cota superior estándar para n en el problema (1 <= m <= n <= 30)
    private static final int MAX_N = 30;

    // Tabla de coeficientes binomiales: comb[n][k] representa n sobre k
    private static final long[][] comb = new long[MAX_N + 1][MAX_N + 1];

    /**
     * Precalcula los coeficientes binomiales hasta MAX_N usando el Triángulo de Pascal:
     *   C(i, 0) = C(i, i) = 1
     *   C(i, j) = C(i - 1, j - 1) + C(i - 1, j)
     */
    private static void buildPascalTriangle() {
        for (int i = 0; i <= MAX_N; i++) {
            comb[i][0] = 1L;
            comb[i][i] = 1L;
            for (int j = 1; j < i; j++) {
                comb[i][j] = comb[i - 1][j - 1] + comb[i - 1][j];
            }
        }
    }

    /**
     * Calcula el número mínimo de candados necesarios para que cualquier grupo
     * de al menos 'm' entre 'n' bandidos abra la puerta, y ningún grupo
     * de tamaño menor a 'm' pueda abrirla.
     *
     * Cada subconjunto S de tamaño (m - 1) requiere un candado propio cuya llave
     * se entrega a todos los bandidos que NO pertenecen a S.
     */
    private static long minLocks(int n, int m) {
        int forbiddenGroupSize = m - 1;
        if (forbiddenGroupSize < 0 || forbiddenGroupSize > n) {
            return 0L;
        }
        return comb[n][forbiddenGroupSize];
    }

    public static void main(String[] args) throws IOException {
        buildPascalTriangle();

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = reader.readLine();
        if (firstLine == null) {
            return;
        }

        StringTokenizer st = new StringTokenizer(firstLine);
        while (!st.hasMoreTokens()) {
            firstLine = reader.readLine();
            if (firstLine == null) {
                return;
            }
            st = new StringTokenizer(firstLine);
        }

        int testCases = Integer.parseInt(st.nextToken());
        StringBuilder output = new StringBuilder();
        int processed = 0;

        while (processed < testCases) {
            String line = reader.readLine();
            if (line == null) {
                break;
            }
            st = new StringTokenizer(line);
            while (st.hasMoreTokens() && processed < testCases) {
                int n = Integer.parseInt(st.nextToken());
                int m = Integer.parseInt(st.nextToken());
                output.append(minLocks(n, m)).append('\n');
                processed++;
            }
        }

        System.out.print(output.toString());
    }
}