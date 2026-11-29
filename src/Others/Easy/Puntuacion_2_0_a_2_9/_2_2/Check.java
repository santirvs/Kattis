package Others.Easy.Puntuacion_2_0_a_2_9._2_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Check {

    private static final int BOARD_SIZE = 8;

    // 4 direcciones ortogonales: arriba, abajo, izquierda, derecha
    private static final int[] ORTHO_DR = {-1, 1, 0, 0};
    private static final int[] ORTHO_DC = {0, 0, -1, 1};

    // 4 direcciones diagonales: arriba-izq, arriba-der, abajo-izq, abajo-der
    private static final int[] DIAG_DR = {-1, -1, 1, 1};
    private static final int[] DIAG_DC = {-1, 1, -1, 1};

    // 8 saltos posibles de un caballo
    private static final int[] KNIGHT_DR = {-2, -2, -1, -1, 1, 1, 2, 2};
    private static final int[] KNIGHT_DC = {-1, 1, -2, 2, -2, 2, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        // Leer el número de casos de prueba (saltando posibles líneas vacías)
        String firstLine = nextNonEmptyLine(br);
        if (firstLine == null) {
            return;
        }
        st = new StringTokenizer(firstLine);
        int testCases = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            char[][] board = new char[BOARD_SIZE][BOARD_SIZE];
            int kingRow = -1;
            int kingCol = -1;

            // Leer las 8 filas del tablero actual
            for (int r = 0; r < BOARD_SIZE; r++) {
                String rowLine = nextNonEmptyLine(br);
                if (rowLine == null) {
                    return;
                }
                rowLine = rowLine.trim();
                for (int c = 0; c < BOARD_SIZE; c++) {
                    char piece = rowLine.charAt(c);
                    board[r][c] = piece;
                    if (piece == 'K') {
                        kingRow = r;
                        kingCol = c;
                    }
                }
            }

            // Determinar si el rey blanco está en jaque
            boolean inCheck = (kingRow != -1) && isKingInCheck(board, kingRow, kingCol);
            out.append(inCheck ? "Yes" : "No").append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Lee líneas de la entrada hasta encontrar una no vacía tras recortar espacios.
     * Esto permite manejar con seguridad la línea vacía entre casos de prueba.
     */
    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().length() > 0) {
                return line;
            }
        }
        return null;
    }

    /**
     * Comprueba si la pieza en (kr, kc) es atacada por alguna pieza negra.
     */
    private static boolean isKingInCheck(char[][] board, int kr, int kc) {
        // 1. Comprobar ataques ortogonales (torre 'r' o reina 'q')
        for (int d = 0; d < 4; d++) {
            int r = kr + ORTHO_DR[d];
            int c = kc + ORTHO_DC[d];
            while (isInside(r, c)) {
                char piece = board[r][c];
                if (piece != '.') {
                    if (piece == 'r' || piece == 'q') {
                        return true;
                    }
                    // Cualquier otra pieza bloquea la línea de visión en esta dirección
                    break;
                }
                r += ORTHO_DR[d];
                c += ORTHO_DC[d];
            }
        }

        // 2. Comprobar ataques diagonales (alfil 'b' o reina 'q')
        for (int d = 0; d < 4; d++) {
            int r = kr + DIAG_DR[d];
            int c = kc + DIAG_DC[d];
            while (isInside(r, c)) {
                char piece = board[r][c];
                if (piece != '.') {
                    if (piece == 'b' || piece == 'q') {
                        return true;
                    }
                    // Cualquier otra pieza bloquea la diagonal en esta dirección
                    break;
                }
                r += DIAG_DR[d];
                c += DIAG_DC[d];
            }
        }

        // 3. Comprobar ataques de caballos negros ('n')
        for (int i = 0; i < 8; i++) {
            int r = kr + KNIGHT_DR[i];
            int c = kc + KNIGHT_DC[i];
            if (isInside(r, c) && board[r][c] == 'n') {
                return true;
            }
        }

        // 4. Comprobar ataques de peones negros ('p')
        // En el tablero, la fila 0 es la superior (a8) y la fila 7 la inferior (h1).
        // Un peón negro avanza hacia abajo (+1 en fila) y captura en (pr + 1, pc +/- 1).
        // Por tanto, ataca (kr, kc) si está en (kr - 1, kc - 1) o (kr - 1, kc + 1).
        int pawnRow = kr - 1;
        if (isInside(pawnRow, kc - 1) && board[pawnRow][kc - 1] == 'p') {
            return true;
        }
        if (isInside(pawnRow, kc + 1) && board[pawnRow][kc + 1] == 'p') {
            return true;
        }

        return false;
    }

    /**
     * Verifica que la coordenada (r, c) esté dentro de los límites 8x8.
     */
    private static boolean isInside(int r, int c) {
        return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
    }
}