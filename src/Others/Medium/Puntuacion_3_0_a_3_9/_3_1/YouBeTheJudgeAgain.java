package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class YouBeTheJudgeAgain {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int k = Integer.parseInt(st.nextToken());
        if (k < 0 || k >= 31) {
            System.out.println(0);
            return;
        }

        int n = 1 << k;
        long totalCells = (long) n * (long) n;

        // Con exactamente una casilla vacía (0), el área cubierta por trominós es n^2 - 1.
        // Cada trominó ocupa 3 celdas, por lo que debe ser divisible entre 3.
        if ((totalCells - 1L) % 3L != 0L) {
            System.out.println(0);
            return;
        }

        long expectedPiecesLong = (totalCells - 1L) / 3L;
        if (expectedPiecesLong > Integer.MAX_VALUE - 1) {
            System.out.println(0);
            return;
        }
        int expectedPieces = (int) expectedPiecesLong;

        int[][] grid = new int[n][n];
        int zeroCount = 0;
        boolean invalidId = false;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                st = nextTokenSource(br, st);
                if (st == null) {
                    System.out.println(0);
                    return;
                }
                int val = Integer.parseInt(st.nextToken());
                grid[r][c] = val;

                if (val == 0) {
                    zeroCount++;
                } else if (val < 1 || val > expectedPieces) {
                    invalidId = true;
                }
            }
        }

        if (invalidId || zeroCount != 1) {
            System.out.println(0);
            return;
        }

        boolean valid = isValidLTrominoTiling(grid, n, expectedPieces);
        System.out.println(valid ? 1 : 0);
    }

    /**
     * Verifica que cada identificador en [1, expectedPieces] aparezca exactamente
     * 3 veces y que su rectángulo envolvente (bounding box) sea exactamente 2x2.
     * Como no hay celdas repetidas y son 3 celdas dentro de un 2x2, siempre forman
     * una L (nunca 3 colineales ni desconexas).
     */
    private static boolean isValidLTrominoTiling(int[][] grid, int n, int expectedPieces) {
        int[] count = new int[expectedPieces + 1];
        int[] minR = new int[expectedPieces + 1];
        int[] maxR = new int[expectedPieces + 1];
        int[] minC = new int[expectedPieces + 1];
        int[] maxC = new int[expectedPieces + 1];

        Arrays.fill(minR, n);
        Arrays.fill(minC, n);
        Arrays.fill(maxR, -1);
        Arrays.fill(maxC, -1);

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int id = grid[r][c];
                if (id == 0) {
                    continue;
                }
                if (id < 1 || id > expectedPieces) {
                    return false;
                }

                count[id]++;
                if (count[id] > 3) {
                    return false;
                }

                if (r < minR[id]) {
                    minR[id] = r;
                }
                if (r > maxR[id]) {
                    maxR[id] = r;
                }
                if (c < minC[id]) {
                    minC[id] = c;
                }
                if (c > maxC[id]) {
                    maxC[id] = c;
                }
            }
        }

        for (int id = 1; id <= expectedPieces; id++) {
            if (count[id] != 3) {
                return false;
            }
            if ((maxR[id] - minR[id]) != 1 || (maxC[id] - minC[id]) != 1) {
                return false;
            }
        }

        return true;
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