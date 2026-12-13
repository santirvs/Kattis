package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

/**
 * PROBLEMA: Fire (Escape de un edificio en llamas)
 * Límite: 4 s | 1024 MB | Compatible con Java 1.7
 *
 * PLANTEAMIENTO GENERAL:
 * ----------------------
 * El problema se divide en dos búsquedas en anchura (BFS) en una grilla 2D de
 * alto 'h' y ancho 'w', ya que tanto el fuego como el jugador avanzan a razón
 * de 1 celda ortogonal (Norte, Sur, Este, Oeste) por segundo:
 *
 * 1) BFS MULTI-FUENTE DEL FUEGO:
 *    - El fuego se expande simultáneamente desde todos los focos iniciales ('*').
 *    - Calculamos fireTime[r][c] = primer segundo en que la celda (r, c) arde.
 *    - Los muros ('#') bloquean el fuego y este nunca sale fuera de la grilla.
 *
 * 2) BFS DEL JUGADOR (CAMINO MÁS CORTO DE SALIDA):
 *    - Parte de '@' en el segundo t = 0.
 *    - Para entrar a una celda vecina (nr, nc) en el instante nextTime = t + 1,
 *      debe cumplirse estrictamente: nextTime < fireTime[nr][nc].
 *      * Si nextTime == fireTime[nr][nc], la celda prende fuego justo al llegar
 *        y el enunciado prohíbe entrar.
 *      * En cambio, si ya estabas en (r, c) en el segundo t (con t < fireTime[r][c]),
 *        puedes abandonar (r, c) en t + 1 aunque (r, c) arda en t + 1.
 *    - El escape ocurre en el primer paso que salga fuera de los límites
 *      [0..h-1][0..w-1], tomando curr.time + 1 segundos.
 *
 * COMPLEJIDAD:
 * ------------
 * - Tiempo: O(h * w) por caso de prueba (cada celda se procesa como máximo una
 *   vez en el BFS del fuego y una vez en el BFS del jugador). Con hasta 100
 *   casos de prueba, entra holgadamente en 4 segundos.
 * - Memoria: O(h * w) para la grilla, los tiempos de fuego y visitados (unos
 *   pocos megabytes frente a 1024 MB disponibles).
 */
public class Fire {

    // Vectores de desplazamiento para las 4 direcciones ortogonales:
    // Norte (-1, 0), Sur (+1, 0), Oeste (0, -1), Este (0, +1).
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    // Valor centinela que representa que el fuego nunca alcanza esa celda.
    private static final int INF = 1_000_000_000;

    // Coordenada (fila, columna) para la cola del BFS del fuego.
    private static class Cell {
        final int r;
        final int c;

        Cell(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    // Estado del jugador: posición (r, c) y segundo 'time' en que llegó a ella.
    private static class PlayerState {
        final int r;
        final int c;
        final int time;

        PlayerState(int r, int c, int time) {
            this.r = r;
            this.c = c;
            this.time = time;
        }
    }

    public static void main(String[] args) throws IOException {
        // E/S rápida con BufferedReader y StringBuilder para evitar overhead en 100 casos.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = nextNonEmptyLine(br);
        if (firstLine == null) {
            return;
        }

        int testCases = Integer.parseInt(new StringTokenizer(firstLine).nextToken());
        StringBuilder output = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            String dimLine = nextNonEmptyLine(br);
            if (dimLine == null) {
                break;
            }

            // Atención al orden del enunciado: primero w (ancho = columnas), luego h (alto = filas).
            StringTokenizer st = new StringTokenizer(dimLine);
            int w = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());

            char[][] grid = new char[h][w];
            int[][] fireTime = new int[h][w];

            // ArrayDeque es estándar desde Java 6/7 y es más rápido y ligero que LinkedList.
            Queue<Cell> fireQueue = new ArrayDeque<>();

            int startR = -1;
            int startC = -1;

            // Lectura del mapa y detección simultánea de todos los fuegos ('*') y del inicio ('@').
            for (int r = 0; r < h; r++) {
                String rowLine = nextNonEmptyLine(br);
                if (rowLine == null) {
                    return;
                }
                String trimmed = rowLine.trim();
                for (int c = 0; c < w; c++) {
                    char ch = trimmed.charAt(c);
                    grid[r][c] = ch;
                    fireTime[r][c] = INF;

                    if (ch == '*') {
                        // Todos los focos iniciales comienzan a arder en t = 0.
                        // Encolarlos todos antes de iniciar el BFS garantiza propagación simultánea.
                        fireTime[r][c] = 0;
                        fireQueue.offer(new Cell(r, c));
                    } else if (ch == '@') {
                        startR = r;
                        startC = c;
                    }
                }
            }

            // FASE 1: Precalcular el tiempo mínimo de llegada del fuego a cada celda.
            computeFireTimes(grid, fireTime, fireQueue, h, w);

            // FASE 2: Buscar el camino más corto del jugador hacia fuera del edificio.
            int escapeTime = bfsEscape(grid, fireTime, h, w, startR, startC);

            if (escapeTime >= 0) {
                output.append(escapeTime).append('\n');
            } else {
                output.append("IMPOSSIBLE\n");
            }
        }

        System.out.print(output.toString());
    }

    /**
     * FASE 1: BFS multi-fuente para propagar el fuego por toda la planta.
     *
     * Por qué funciona:
     * Al inicializar la cola con todas las celdas '*' en tiempo 0 y expandir
     * por capas de +1 segundo, la primera vez que se visita una celda abierta
     * se obtiene el segundo exacto en que el fuego más cercano la alcanza.
     */
    private static void computeFireTimes(char[][] grid, int[][] fireTime,
                                         Queue<Cell> queue, int h, int w) {
        while (!queue.isEmpty()) {
            Cell curr = queue.poll();
            int nextTime = fireTime[curr.r][curr.c] + 1;

            for (int dir = 0; dir < 4; dir++) {
                int nr = curr.r + DR[dir];
                int nc = curr.c + DC[dir];

                // El fuego queda contenido dentro de los límites del edificio y no atraviesa muros.
                if (nr < 0 || nr >= h || nc < 0 || nc >= w || grid[nr][nc] == '#') {
                    continue;
                }

                // Si encontramos un tiempo menor de llegada del fuego, actualizamos y encolamos.
                if (fireTime[nr][nc] > nextTime) {
                    fireTime[nr][nc] = nextTime;
                    queue.offer(new Cell(nr, nc));
                }
            }
        }
    }

    /**
     * FASE 2: BFS del jugador desde '@' en t = 0 hasta cruzar cualquier borde.
     *
     * Por qué funciona:
     * Como cada movimiento cuesta 1 segundo, explorar en anchura garantiza que
     * el primer movimiento que cruza fuera de [0..h-1][0..w-1] corresponde al
     * menor tiempo posible de escape.
     *
     * @return mínimo número de segundos para salir del edificio, o -1 si es imposible.
     */
    private static int bfsEscape(char[][] grid, int[][] fireTime,
                                 int h, int w, int startR, int startC) {
        if (startR < 0 || fireTime[startR][startC] <= 0) {
            return -1;
        }

        // visited[r][c] evita reencolar celdas ya alcanzadas antes (un tiempo mayor nunca mejora).
        boolean[][] visited = new boolean[h][w];
        Queue<PlayerState> queue = new ArrayDeque<>();

        visited[startR][startC] = true;
        queue.offer(new PlayerState(startR, startC, 0));

        while (!queue.isEmpty()) {
            PlayerState curr = queue.poll();
            int nextTime = curr.time + 1;

            for (int dir = 0; dir < 4; dir++) {
                int nr = curr.r + DR[dir];
                int nc = curr.c + DC[dir];

                // Si (nr, nc) está fuera del mapa, el jugador ha salido del edificio a salvo.
                if (nr < 0 || nr >= h || nc < 0 || nc >= w) {
                    return nextTime;
                }

                // No se puede atravesar muros ni repetir celdas ya visitadas.
                if (visited[nr][nc] || grid[nr][nc] == '#') {
                    continue;
                }

                // Regla crítica del enunciado:
                // Solo se puede entrar a (nr, nc) en nextTime si el fuego llega DESPUÉS.
                if (nextTime < fireTime[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.offer(new PlayerState(nr, nc, nextTime));
                }
            }
        }

        // La cola se vació sin lograr cruzar ningún borde del edificio.
        return -1;
    }

    /**
     * Lee la siguiente línea no vacía de la entrada estándar para tolerar
     * posibles líneas en blanco entre casos de prueba.
     */
    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                return line;
            }
        }
        return null;
    }
}