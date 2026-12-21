package Others.Easy.Puntuacion_2_0_a_2_9._2_4;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class PoweringTeslopolis {

    // Las 8 direcciones adyacentes (ortogonales y diagonales).
    private static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int rows = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        int cols = Integer.parseInt(st.nextToken());

        char[][] grid = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            String line = st.nextToken();
            int limit = Math.min(cols, line.length());
            for (int c = 0; c < limit; c++) {
                grid[r][c] = line.charAt(c);
            }
        }

        List<String> unpowered = findUnpoweredBuildings(grid, rows, cols);

        StringBuilder out = new StringBuilder();
        if (unpowered.isEmpty()) {
            out.append("True\n");
        } else {
            out.append("False\n");
            for (int i = 0; i < unpowered.size(); i++) {
                out.append(unpowered.get(i)).append('\n');
            }
        }

        System.out.print(out.toString());
    }

    /**
     * Marca la cobertura de todos los transformadores ('T') en las 8 celdas
     * adyacentes y devuelve la lista ordenada (por fila y luego por columna)
     * de edificios ('b') que quedan sin energía.
     */
    private static List<String> findUnpoweredBuildings(char[][] grid, int rows, int cols) {
        boolean[][] powered = new boolean[rows][cols];

        // Paso 1: Propagar energía desde cada ERT ('T') a sus vecinos adyacentes.
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != 'T') {
                    continue;
                }
                for (int d = 0; d < 8; d++) {
                    int nr = r + DR[d];
                    int nc = c + DC[d];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                        powered[nr][nc] = true;
                    }
                }
            }
        }

        // Paso 2: Recorrer en orden numérico (r ascendente, luego c ascendente)
        // para recolectar los edificios ('b') sin alimentar.
        List<String> unpowered = new ArrayList<String>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 'b' && !powered[r][c]) {
                    unpowered.add(r + " " + c);
                }
            }
        }

        return unpowered;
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