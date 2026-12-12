package Others.Easy.Puntuacion_2_0_a_2_9._2_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Problema: Espresso Bucks
 *
 * Planteamiento general:
 * Dada una cuadrícula de n x m donde '.' representa tierra y '#' representa agua,
 * debemos colocar cafeterías ('E') en algunas celdas de tierra de modo que:
 *   1. Toda celda de tierra tenga una 'E' en ella misma o en una vecina ortogonal
 *      (arriba, abajo, izquierda, derecha) -> conjunto dominante sobre la tierra.
 *   2. Ninguna celda con 'E' sea adyacente ortogonalmente a otra celda con 'E'
 *      -> conjunto independiente sobre la tierra.
 *
 * Enfoque voraz (greedy):
 * Recorremos la cuadrícula fila por fila y columna por columna. Al visitar una
 * celda de tierra (r, c), comprobamos sus 4 vecinas ortogonales dentro de los
 * límites del mapa. Si ninguna vecina ya contiene 'E', colocamos 'E' en (r, c);
 * en caso contrario, la dejamos como '.'.
 *
 * Justificación de validez:
 * - Independencia: solo colocamos 'E' en (r, c) si ninguna vecina ortogonal
 *   tiene 'E', por lo que nunca se forman dos 'E' adyacentes.
 * - Dominación: si una celda de tierra (r, c) no recibe 'E', es porque al
 *   recorrerla ya existía una 'E' en alguna vecina previa, o bien una vecina
 *   posterior colocará 'E' (en cuyo caso (r, c) quedará adyacente a ella).
 *   En ambos casos, (r, c) queda cubierta.
 *
 * Complejidad:
 * - Tiempo: O(n * m), ya que cada celda se visita una vez y se revisan a lo
 *   sumo 4 direcciones constantes.
 * - Espacio: O(n * m) para almacenar la cuadrícula.
 */
public class EspressoBucks {

    // Desplazamientos ortogonales: arriba, abajo, izquierda, derecha.
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        String first = scanner.next();
        if (first == null) {
            return;
        }

        int n = Integer.parseInt(first);
        int m = Integer.parseInt(scanner.next());

        char[][] grid = new char[n][m];
        for (int r = 0; r < n; r++) {
            String row = scanner.next();
            for (int c = 0; c < m; c++) {
                grid[r][c] = row.charAt(c);
            }
        }

        // Recorrido en orden lexicográfico de coordenadas (fila, columna).
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (grid[r][c] == '.' && canPlaceCoffeeShop(grid, n, m, r, c)) {
                    grid[r][c] = 'E';
                }
            }
        }

        // Construimos la salida completa antes de imprimir para mayor eficiencia.
        StringBuilder out = new StringBuilder(n * (m + 1));
        for (int r = 0; r < n; r++) {
            out.append(grid[r]);
            out.append('\n');
        }
        System.out.print(out.toString());
    }

    /**
     * Comprueba si es válido colocar una cafetería ('E') en la celda (r, c)
     * verificando que ninguna vecina ortogonal dentro del tablero tenga ya 'E'.
     */
    private static boolean canPlaceCoffeeShop(char[][] grid, int n, int m, int r, int c) {
        for (int d = 0; d < 4; d++) {
            int nr = r + DR[d];
            int nc = c + DC[d];

            if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
                if (grid[nr][nc] == 'E') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Lector rápido basado en BufferedReader y StringTokenizer para manejar
     * entradas de forma ágil dentro del límite de tiempo.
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