package Others.Medium.Puntuacion_3_0_a_3_9._3_0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problema: Muddy Hike
 * Enfoque: Camino minimax mediante Dijkstra modificado con multiples origenes y destinos.
 *
 * Planteamiento general:
 * - Queremos ir desde cualquier celda de la columna 0 hasta cualquier celda de la columna C - 1
 *   moviendonos en 4 direcciones (arriba, abajo, izquierda, derecha), minimizando el valor maximo
 *   de la profundidad del barro en las celdas visitadas.
 * - Definimos dist[r][c] como el menor "maximo de barro" posible para alcanzar la celda (r, c)
 *   partiendo desde alguna celda de la columna 0.
 * - La funcion max(a, b) es monotona no decreciente: anadir pasos nunca reduce el maximo acumulado
 *   hasta el momento. Esto permite aplicar Dijkstra extrayendo siempre el estado con menor
 *   coste acumulado actual.
 * - En lugar de lanzar R busquedas desde cada fila de la columna 0, insertamos inicialmente
 *   todas las celdas (r, 0) con coste grid[r][0]. La primera vez que extraigamos de la cola una
 *   celda con c == C - 1, tendremos la respuesta optima garantizada.
 *
 * Complejidad:
 * - Tiempo: O(R * C * log(R * C)) por las operaciones en la cola de prioridad.
 * - Espacio: O(R * C) para la matriz de distancias, la cola y la lectura.
 *
 * Compatibilidad: Java 1.7 (sin lambdas, streams ni operadores de versiones superiores).
 */
public class MuddyHike {

    // Desplazamientos en 4 direcciones: norte, sur, este, oeste.
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, 1, -1};

    // Valor centinela suficientemente grande para representar "infinito"
    // (las profundidades de barro no superan 1_000_000 segun el enunciado).
    private static final int INF = Integer.MAX_VALUE / 4;

    /**
     * Representa un estado en la cola de prioridad de Dijkstra:
     * la celda (r, c) y el maximo barro encontrado en el camino hasta llegar a ella.
     */
    private static class Node {
        final int r;
        final int c;
        final int maxMud;

        Node(int r, int c, int maxMud) {
            this.r = r;
            this.c = c;
            this.maxMud = maxMud;
        }
    }

    /**
     * Lector rapido a nivel de bytes sobre System.in, compatible con Java 1.7.
     */
    private static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) {
                    return -1;
                }
            }
            return buffer[head++];
        }

        int nextInt() throws IOException {
            int c = read();
            while (c <= 32) {
                if (c == -1) {
                    return -1;
                }
                c = read();
            }

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }

            int val = 0;
            while (c > 32) {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner(System.in);
        int rows = scanner.nextInt();
        if (rows == -1) {
            return;
        }
        int cols = scanner.nextInt();

        int[][] grid = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = scanner.nextInt();
            }
        }

        int answer = solveMinimaxMud(grid, rows, cols);
        System.out.println(answer);
    }

    /**
     * Calcula el minimo valor maximo de barro en un camino desde la columna 0
     * hasta la columna (cols - 1).
     */
    private static int solveMinimaxMud(int[][] grid, int rows, int cols) {
        int[][] bestMaxMud = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            Arrays.fill(bestMaxMud[r], INF);
        }

        // Comparador explicito de Java 1.7 para ordenar por maxMud ascendente.
        PriorityQueue<Node> pq = new PriorityQueue<Node>(
                Math.max(1, rows * cols),
                new Comparator<Node>() {
                    @Override
                    public int compare(Node a, Node b) {
                        if (a.maxMud != b.maxMud) {
                            return (a.maxMud < b.maxMud) ? -1 : 1;
                        }
                        if (a.r != b.r) {
                            return (a.r < b.r) ? -1 : 1;
                        }
                        return (a.c < b.c) ? -1 : ((a.c > b.c) ? 1 : 0);
                    }
                }
        );

        // Inicializacion multi-origen: todas las celdas de la primera columna.
        // Si cols == 1, estas celdas ya estan en la columna destino.
        for (int r = 0; r < rows; r++) {
            int startMud = grid[r][0];
            bestMaxMud[r][0] = startMud;
            pq.offer(new Node(r, 0, startMud));
        }

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int r = current.r;
            int c = current.c;
            int curMax = current.maxMud;

            // Entrada obsoleta: ya se encontro una forma mejor de llegar a (r, c).
            if (curMax > bestMaxMud[r][c]) {
                continue;
            }

            // Al extraer el primer estado en la ultima columna con el menor coste posible,
            // ningun camino futuro podra producir un maximo menor que curMax.
            if (c == cols - 1) {
                return curMax;
            }

            // Explorar vecinos ortogonales (norte, sur, este, oeste).
            for (int dir = 0; dir < 4; dir++) {
                int nr = r + DR[dir];
                int nc = c + DC[dir];

                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                    continue;
                }

                // El nuevo maximo al pisar (nr, nc) es el mayor entre el maximo acumulado
                // hasta (r, c) y el barro propio de la celda vecina.
                int nextMax = (curMax > grid[nr][nc]) ? curMax : grid[nr][nc];

                if (nextMax < bestMaxMud[nr][nc]) {
                    bestMaxMud[nr][nc] = nextMax;
                    pq.offer(new Node(nr, nc, nextMax));
                }
            }
        }

        // En una grilla valida con rows >= 1 y cols >= 1 siempre existe ruta.
        return -1;
    }
}