package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CollectingBeepers {

    // Valor suficientemente grande para representar un estado aún no alcanzable
    // sin provocar desbordamiento al sumar distancias.
    private static final int INF = 1000000000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int scenarios = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        for (int s = 0; s < scenarios; s++) {
            // Leemos las dimensiones del mundo (xSize, ySize).
            // No limitan la fórmula de distancia Manhattan, pero forman parte de la entrada.
            st = nextTokenSource(br, st);
            int xSize = Integer.parseInt(st.nextToken());
            st = nextTokenSource(br, st);
            int ySize = Integer.parseInt(st.nextToken());

            // Leemos la posición inicial de Karel (nodo 0).
            st = nextTokenSource(br, st);
            int startX = Integer.parseInt(st.nextToken());
            st = nextTokenSource(br, st);
            int startY = Integer.parseInt(st.nextToken());

            // Leemos el número de beepers.
            st = nextTokenSource(br, st);
            int numBeepers = Integer.parseInt(st.nextToken());

            // Guardamos el inicio en el índice 0 y los beepers en los índices 1..numBeepers.
            int[] xs = new int[numBeepers + 1];
            int[] ys = new int[numBeepers + 1];
            xs[0] = startX;
            ys[0] = startY;

            for (int i = 1; i <= numBeepers; i++) {
                st = nextTokenSource(br, st);
                xs[i] = Integer.parseInt(st.nextToken());
                st = nextTokenSource(br, st);
                ys[i] = Integer.parseInt(st.nextToken());
            }

            int minDistance = solveTSP(numBeepers, xs, ys);
            out.append(minDistance).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Resuelve el problema del viajante (TSP) mediante Programación Dinámica con
     * máscara de bits (Held-Karp).
     *
     * @param numBeepers Cantidad de beepers a recoger (índices 1..numBeepers).
     * @param xs         Coordenadas X (índice 0 = inicio de Karel).
     * @param ys         Coordenadas Y (índice 0 = inicio de Karel).
     * @return Longitud mínima del recorrido cerrado que visita todos los beepers.
     */
    private static int solveTSP(int numBeepers, int[] xs, int[] ys) {
        // Caso trivial: si no hay beepers, Karel no necesita moverse.
        if (numBeepers == 0) {
            return 0;
        }

        int totalNodes = numBeepers + 1;

        // Paso 1: Precalcular la matriz de distancias Manhattan entre todos los pares de puntos.
        // dist[u][v] = |xs[u] - xs[v]| + |ys[u] - ys[v]|
        int[][] dist = new int[totalNodes][totalNodes];
        for (int u = 0; u < totalNodes; u++) {
            for (int v = 0; v < totalNodes; v++) {
                dist[u][v] = Math.abs(xs[u] - xs[v]) + Math.abs(ys[u] - ys[v]);
            }
        }

        // Paso 2: Inicializar la tabla DP.
        // dp[mask][last] = coste mínimo para haber recogido exactamente el subconjunto de beepers
        // indicado por 'mask', terminando en el beeper 'last' (0 <= last < numBeepers,
        // que corresponde al nodo 'last + 1' en xs/ys/dist).
        int totalMasks = 1 << numBeepers;
        int[][] dp = new int[totalMasks][numBeepers];
        for (int mask = 0; mask < totalMasks; mask++) {
            Arrays.fill(dp[mask], INF);
        }

        // Caso base: partimos desde el inicio (nodo 0) y recogemos un primer beeper 'i'.
        for (int i = 0; i < numBeepers; i++) {
            int singleMask = 1 << i;
            dp[singleMask][i] = dist[0][i + 1];
        }

        // Paso 3: Transiciones de la DP.
        // Recorremos las máscaras en orden creciente: como añadir un bit siempre produce
        // una máscara estrictamente mayor, garantizamos haber calculado antes los estados previos.
        for (int mask = 1; mask < totalMasks; mask++) {
            for (int last = 0; last < numBeepers; last++) {
                // Si el bit 'last' no está activo en 'mask' o el estado es inalcanzable, omitimos.
                if ((mask & (1 << last)) == 0 || dp[mask][last] == INF) {
                    continue;
                }

                // Probamos avanzar hacia cualquier beeper 'next' que aún no haya sido recogido.
                for (int next = 0; next < numBeepers; next++) {
                    if ((mask & (1 << next)) != 0) {
                        continue;
                    }

                    int nextMask = mask | (1 << next);
                    int candidateCost = dp[mask][last] + dist[last + 1][next + 1];

                    if (candidateCost < dp[nextMask][next]) {
                        dp[nextMask][next] = candidateCost;
                    }
                }
            }
        }

        // Paso 4: Cerrar el ciclo regresando desde el último beeper visitado al inicio (nodo 0).
        int fullMask = totalMasks - 1;
        int bestTour = INF;
        for (int last = 0; last < numBeepers; last++) {
            int tourCost = dp[fullMask][last] + dist[last + 1][0];
            if (tourCost < bestTour) {
                bestTour = tourCost;
            }
        }

        return bestTour;
    }

    /**
     * Garantiza tener un StringTokenizer con tokens disponibles leyendo líneas
     * no vacías desde BufferedReader cuando sea necesario.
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