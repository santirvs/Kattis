package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CheatingABooleanTree {

    // Valor sentinela suficientemente grande para representar "IMPOSIBLE",
    // pero lo bastante pequeño para que INF + INF + 1 no desborde un int.
    private static final int INF = 1000000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) return;

        int numCases = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        for (int tc = 1; tc <= numCases; tc++) {
            line = br.readLine();
            while (line != null && line.trim().isEmpty()) {
                line = br.readLine();
            }
            if (line == null) break;

            StringTokenizer st = new StringTokenizer(line);
            int M = Integer.parseInt(st.nextToken()); // Número total de nodos (impar)
            int V = Integer.parseInt(st.nextToken()); // Valor deseado para la raíz (0 o 1)

            int interiorCount = (M - 1) / 2;

            // Arreglos indexados desde 1 hasta M
            int[] gate = new int[interiorCount + 1];       // 1 = AND, 0 = OR
            int[] changeable = new int[interiorCount + 1]; // 1 = cambiable, 0 = fija
            int[][] dp = new int[M + 1][2];                // dp[i][v] = costo mínimo para que el nodo i valga v

            // 1. Lectura de los nodos internos (1 .. (M - 1) / 2)
            for (int i = 1; i <= interiorCount; i++) {
                st = new StringTokenizer(br.readLine());
                gate[i] = Integer.parseInt(st.nextToken());
                changeable[i] = Integer.parseInt(st.nextToken());
            }

            // 2. Lectura y casos base de las hojas ((M - 1) / 2 + 1 .. M)
            for (int i = interiorCount + 1; i <= M; i++) {
                int val = Integer.parseInt(br.readLine().trim());
                dp[i][val] = 0;       // Ya tiene este valor con 0 cambios
                dp[i][1 - val] = INF; // Imposible cambiar el valor de una hoja
            }

            /* =========================================================================
             * PLANTEAMIENTO DE TREE DP (BOTTOM-UP):
             *
             * Al recorrer los nodos internos desde `interiorCount` bajando hasta `1`,
             * garantizamos que ambos hijos (left = 2*i, right = 2*i + 1) ya fueron
             * completamente calculados.
             *
             * Para cada combinación de valores de los hijos (a, b) en {0, 1} x {0, 1}:
             *   - Sin cambiar la compuerta (costo +0): evaluamos con gate[i].
             *   - Cambiando la compuerta (solo si changeable[i] == 1, costo +1):
             *     evaluamos con la compuerta opuesta (1 - gate[i]).
             * =========================================================================
             */

            for (int i = interiorCount; i >= 1; i--) {
                int left = 2 * i;
                int right = 2 * i + 1;

                dp[i][0] = INF;
                dp[i][1] = INF;

                for (int a = 0; a <= 1; a++) {
                    if (dp[left][a] >= INF) continue;
                    for (int b = 0; b <= 1; b++) {
                        if (dp[right][b] >= INF) continue;

                        int childrenCost = dp[left][a] + dp[right][b];

                        // Opción 1: Mantener la compuerta original (costo +0)
                        int resKeep = (gate[i] == 1) ? (a & b) : (a | b);
                        if (childrenCost < dp[i][resKeep]) {
                            dp[i][resKeep] = childrenCost;
                        }

                        // Opción 2: Cambiar la compuerta (costo +1) si está permitido
                        if (changeable[i] == 1) {
                            int flippedGate = 1 - gate[i];
                            int resFlip = (flippedGate == 1) ? (a & b) : (a | b);
                            int costFlip = childrenCost + 1;
                            if (costFlip < dp[i][resFlip]) {
                                dp[i][resFlip] = costFlip;
                            }
                        }
                    }
                }
            }

            // 3. Formateo de salida exacto: "Case #X: Y"
            out.append("Case #").append(tc).append(": ");
            if (dp[1][V] >= INF) {
                out.append("IMPOSSIBLE\n");
            } else {
                out.append(dp[1][V]).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}