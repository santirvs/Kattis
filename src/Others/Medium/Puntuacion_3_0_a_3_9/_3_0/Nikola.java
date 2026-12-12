package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Problema: Nikola
 *
 * Planteamiento:
 * Tenemos casillas numeradas de 1 a N con peajes cost[1..N].
 * Nikola empieza en la casilla 1 (sin pagar entrada inicial) y su primer salto
 * debe ir obligatoriamente a la casilla 2, con longitud de salto 1.
 * A partir de ahí, si el último salto tuvo longitud j:
 *   - Salto hacia adelante: pasa a ser de longitud j + 1 y lleva a (pos + j + 1),
 *     siempre que (pos + j + 1) <= N.
 *   - Salto hacia atrás: mantiene la longitud j y lleva a (pos - j),
 *     siempre que (pos - j) >= 1.
 * Cada vez que se entra a una casilla se suma su peaje.
 *
 * Programación dinámica (top-down con memoización):
 * Definimos solve(pos, jump) como el costo mínimo adicional para llegar desde
 * el estado (pos, jump) hasta la casilla N.
 *
 * ¿Por qué no hay ciclos infinitos?
 * - Al avanzar, jump aumenta en 1 (jump -> jump + 1).
 * - Al retroceder, jump se mantiene igual pero pos disminuye estrictamente
 *   (pos -> pos - jump, con jump >= 1).
 * El espacio de estados forma un DAG (grafo acíclico dirigido).
 *
 * Complejidad:
 * - Tiempo: O(N^2) en el peor caso (con N <= 1000, a lo sumo ~10^6 estados y
 *   2 transiciones por estado, muy holgado para 1.0 s). En realidad jump está
 *   acotado por ~sqrt(2 * N).
 * - Espacio: O(N^2) para la tabla de memoización (unos pocos MB, muy por debajo
 *   de 1024 MB).
 */
public class Nikola {

    private static final int INF = 1_000_000_000;

    private static int n;
    private static int[] cost;
    private static int[][] memo;

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        String first = scanner.next();
        if (first == null) {
            return;
        }

        n = Integer.parseInt(first);
        cost = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            cost[i] = Integer.parseInt(scanner.next());
        }

        // Caso borde: si N == 1, ya estamos en la casilla final sin saltar.
        if (n == 1) {
            System.out.println(0);
            return;
        }

        // memo[pos][jump] guarda el costo mínimo desde (pos, jump) hasta N.
        // -1 indica estado aún no calculado; INF indica estado sin camino a N.
        memo = new int[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(memo[i], -1);
        }

        // El primer salto es obligatorio de 1 a 2 con longitud 1, pagando cost[2].
        int ans = cost[2] + solve(2, 1);
        System.out.println(ans);
    }

    /**
     * Devuelve el costo mínimo para alcanzar la casilla N estando actualmente
     * en 'pos' tras haber realizado un salto de longitud 'jump'.
     */
    private static int solve(int pos, int jump) {
        if (pos == n) {
            return 0;
        }
        if (memo[pos][jump] != -1) {
            return memo[pos][jump];
        }

        int best = INF;

        // 1. Opción hacia atrás: longitud 'jump', nueva posición 'pos - jump'.
        int backPos = pos - jump;
        if (backPos >= 1) {
            int backCost = solve(backPos, jump);
            if (backCost != INF) {
                best = Math.min(best, cost[backPos] + backCost);
            }
        }

        // 2. Opción hacia adelante: longitud 'jump + 1', nueva posición 'pos + jump + 1'.
        int nextJump = jump + 1;
        int forwardPos = pos + nextJump;
        if (forwardPos <= n) {
            int forwardCost = solve(forwardPos, nextJump);
            if (forwardCost != INF) {
                best = Math.min(best, cost[forwardPos] + forwardCost);
            }
        }

        memo[pos][jump] = best;
        return best;
    }

    /**
     * Lector rápido para leer los enteros de entrada de forma eficiente.
     */
    private static class FastScanner {
        private final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer st;

        private String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return null;
                }
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
    }
}