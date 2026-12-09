package Others.Medium.Puntuacion_3_0_a_3_9._3_0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ExactChange {

    // Cada moneda/billete vale como máximo 10000 centavos y hay como máximo 100 unidades.
    private static final int MAX_COINS = 100;
    private static final int MAX_COIN_VALUE = 10000;
    private static final int MAX_SUM = MAX_COINS * MAX_COIN_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmptyLine(br);
        if (line == null) {
            return;
        }

        int testCases = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            // 1. Leer el precio del artículo en centavos
            int price = Integer.parseInt(nextNonEmptyLine(br).trim());

            // 2. Leer la cantidad de monedas/billetes disponibles
            int n = Integer.parseInt(nextNonEmptyLine(br).trim());
            int[] coins = new int[n];
            for (int i = 0; i < n; i++) {
                coins[i] = Integer.parseInt(nextNonEmptyLine(br).trim());
            }

            // 3. Arreglo DP: dp[s] = mínima cantidad de monedas/billetes para sumar exactamente 's'
            // Un valor mayor que 'n' representa "inalcanzable" (INF).
            int inf = n + 1;
            int[] dp = new int[MAX_SUM + 1];
            Arrays.fill(dp, inf);
            dp[0] = 0;

            // Límite superior útil: no necesitamos calcular sumas mayores a MAX_SUM.
            // (Nota: también se puede acotar con Math.min(MAX_SUM, price + maxCoin),
            // pero MAX_SUM = 1,000,000 es completamente seguro y rápido).
            int currentMaxReachable = 0;

            // 4. Procesar cada moneda/billete individualmente (variante 0/1)
            for (int i = 0; i < n; i++) {
                int coin = coins[i];

                // Recorremos en orden descendente para evitar usar la misma moneda
                // más de una vez en la misma iteración.
                int upperBound = Math.min(currentMaxReachable, MAX_SUM - coin);
                for (int s = upperBound; s >= 0; s--) {
                    if (dp[s] != inf) {
                        int nextSum = s + coin;
                        if (dp[s] + 1 < dp[nextSum]) {
                            dp[nextSum] = dp[s] + 1;
                        }
                    }
                }

                // Actualizamos el alcance máximo conocido para reducir iteraciones innecesarias
                if (currentMaxReachable + coin <= MAX_SUM) {
                    currentMaxReachable += coin;
                } else {
                    currentMaxReachable = MAX_SUM;
                }
            }

            // 5. Buscar el menor monto >= price que se pueda formar exactamente
            int bestAmount = -1;
            int minCoins = inf;
            for (int s = price; s <= MAX_SUM; s++) {
                if (dp[s] != inf) {
                    bestAmount = s;
                    minCoins = dp[s];
                    break;
                }
            }

            out.append(bestAmount).append(' ').append(minCoins).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Lee la siguiente línea no vacía de la entrada estándar.
     * Ayuda a evitar fallos si hay líneas en blanco entre casos de prueba.
     */
    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String s;
        while ((s = br.readLine()) != null) {
            String trimmed = s.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        return null;
    }
}