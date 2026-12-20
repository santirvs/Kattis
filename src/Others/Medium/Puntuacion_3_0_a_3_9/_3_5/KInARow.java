package Others.Medium.Puntuacion_3_0_a_3_9._3_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class KInARow {

    // Las 4 direcciones necesarias para detectar una racha:
    // horizontal, vertical, diagonal principal (arriba-izq a abajo-der) y antidiagonal.
    private static final int[] DR = {0, 1, 1, 1};
    private static final int[] DC = {1, 0, 1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int games = Integer.parseInt(st.nextToken());
        int hanselWins = 0;
        int gretelWins = 0;

        for (int g = 0; g < games; g++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            // En el caso de muestra "4 7 4", hay 7 líneas de 4 caracteres cada una:
            // el primer entero es el ancho (cols) y el segundo es el alto (rows).
            int cols = Integer.parseInt(st.nextToken());

            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            int rows = Integer.parseInt(st.nextToken());

            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            int k = Integer.parseInt(st.nextToken());

            char[][] board = new char[rows][cols];
            for (int r = 0; r < rows; r++) {
                st = nextTokenSource(br, st);
                if (st == null) {
                    return;
                }
                String rowLine = st.nextToken();
                int limit = Math.min(cols, rowLine.length());
                for (int c = 0; c < limit; c++) {
                    board[r][c] = rowLine.charAt(c);
                }
            }

            char winner = findWinner(board, rows, cols, k);
            if (winner == 'x') {
                hanselWins++;
            } else if (winner == 'o') {
                gretelWins++;
            }
        }

        System.out.println(hanselWins + ":" + gretelWins);
    }

    /**
     * Determina si 'x' o 'o' ha conseguido al menos 'k' fichas consecutivas
     * en alguna de las 4 direcciones del tablero. Devuelve '.' si nadie gana.
     */
    private static char findWinner(char[][] board, int rows, int cols, int k) {
        if (k <= 0) {
            return '.';
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char player = board[r][c];
                if (player != 'x' && player != 'o') {
                    continue;
                }

                for (int dir = 0; dir < 4; dir++) {
                    int dr = DR[dir];
                    int dc = DC[dir];

                    // Poda rápida: si no caben k fichas desde (r, c) en esta dirección,
                    // no hace falta recorrer el rayo completo.
                    int endR = r + (k - 1) * dr;
                    int endC = c + (k - 1) * dc;
                    if (endR < 0 || endR >= rows || endC < 0 || endC >= cols) {
                        continue;
                    }

                    int count = 1;
                    int nr = r + dr;
                    int nc = c + dc;
                    while (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                            && board[nr][nc] == player) {
                        count++;
                        if (count >= k) {
                            return player;
                        }
                        nr += dr;
                        nc += dc;
                    }

                    if (count >= k) {
                        return player;
                    }
                }
            }
        }

        return '.';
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