package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Solución para "Peg Game for Two".
 *
 * Representación del tablero (15 casillas, índice 0..14):
 *
 *             0
 *           1   2
 *         3   4   5
 *       6   7   8   9
 *    10  11  12  13  14
 *
 * Estrategia:
 * - Juego de suma cero con información perfecta.
 * - Precalculamos los 36 movimientos dirigidos válidos (origen, medio, destino)
 *   para no comprobar límites de matriz en cada nodo del árbol de búsqueda.
 * - Usamos Negamax con backtracking in-place:
 *     solve(board) = max sobre saltos válidos (A -> salta sobre B -> hueco)
 *                    de: (A * B) - solve(board tras el salto)
 *   Si no hay saltos válidos, la partida termina y devolvemos 0.
 */
public class PegGameForTwo {

    private static final int ROWS = 5;
    private static final int CELLS = 15;

    // 6 direcciones posibles en coordenadas triangulares (r, c) con 0 <= c <= r:
    // izquierda, derecha, arriba-izq, arriba-der, abajo-izq, abajo-der.
    private static final int[] DR = { 0,  0, -1, -1,  1,  1};
    private static final int[] DC = {-1,  1, -1,  0,  0,  1};

    // Lista precalculada de saltos: cada fila es {origen, medio, destino}.
    // En un triángulo de lado 5 hay exactamente 36 saltos dirigidos posibles.
    private static final int[][] MOVES = precomputeMoves();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        int[] board = new int[CELLS];
        for (int i = 0; i < CELLS; i++) {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return;
                }
                st = new StringTokenizer(line);
            }
            board[i] = Integer.parseInt(st.nextToken());
        }

        // Jacquez mueve primero; solve(board) devuelve (Jacquez - Alia).
        int bestDiff = solve(board);
        System.out.println(bestDiff);
    }

    /**
     * Negamax recursivo con backtracking in-place.
     *
     * @param board Estado actual del tablero (0 = hueco, >0 = valor de la ficha).
     * @return Máxima diferencia de puntuación (jugador_actual - oponente)
     *         alcanzable desde este estado con juego óptimo de ambos lados.
     */
    private static int solve(int[] board) {
        int best = Integer.MIN_VALUE;
        boolean hasMove = false;

        for (int i = 0; i < MOVES.length; i++) {
            int from = MOVES[i][0];
            int mid  = MOVES[i][1];
            int to   = MOVES[i][2];

            // Salto válido si hay ficha en 'from' y 'mid', y 'to' está vacío.
            int pegFrom = board[from];
            int pegMid  = board[mid];
            if (pegFrom != 0 && pegMid != 0 && board[to] == 0) {
                hasMove = true;

                // Aplicamos el movimiento
                board[from] = 0;
                board[mid] = 0;
                board[to] = pegFrom;

                int gain = pegFrom * pegMid;
                int diff = gain - solve(board);
                if (diff > best) {
                    best = diff;
                }

                // Deshacemos el movimiento (backtracking)
                board[from] = pegFrom;
                board[mid] = pegMid;
                board[to] = 0;
            }
        }

        // Caso base: si el jugador actual no tiene saltos disponibles, la partida termina.
        return hasMove ? best : 0;
    }

    /**
     * Convierte coordenadas triangulares (r, c) a índice lineal 0..14.
     * La fila r empieza en el índice r * (r + 1) / 2.
     */
    private static int toIndex(int r, int c) {
        return (r * (r + 1)) / 2 + c;
    }

    private static boolean isInside(int r, int c) {
        return r >= 0 && r < ROWS && c >= 0 && c <= r;
    }

    /**
     * Genera la tabla estática con todos los saltos dirigidos válidos en el tablero.
     */
    private static int[][] precomputeMoves() {
        int count = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c <= r; c++) {
                for (int d = 0; d < 6; d++) {
                    int r2 = r + 2 * DR[d];
                    int c2 = c + 2 * DC[d];
                    if (isInside(r2, c2)) {
                        count++;
                    }
                }
            }
        }

        int[][] moves = new int[count][3];
        int idx = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c <= r; c++) {
                for (int d = 0; d < 6; d++) {
                    int r1 = r + DR[d];
                    int c1 = c + DC[d];
                    int r2 = r + 2 * DR[d];
                    int c2 = c + 2 * DC[d];
                    if (isInside(r2, c2)) {
                        moves[idx][0] = toIndex(r, c);
                        moves[idx][1] = toIndex(r1, c1);
                        moves[idx][2] = toIndex(r2, c2);
                        idx++;
                    }
                }
            }
        }
        return moves;
    }
}