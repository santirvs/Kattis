package Others.Easy.Puntuacion_2_0_a_2_9._2_6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class DungeonMaster {

    // Las 6 direcciones ortogonales en 3D: (dl, dr, dc)
    // dl: nivel (arriba / abajo)
    // dr: fila  (norte / sur)
    // dc: col   (oeste / este)
    private static final int[] DL = {-1, 1, 0, 0, 0, 0};
    private static final int[] DR = {0, 0, -1, 1, 0, 0};
    private static final int[] DC = {0, 0, 0, 0, -1, 1};

    // Representa un estado (celda) en la mazmorra 3D y los minutos transcurridos desde 'S'.
    private static class Node {
        final int l;
        final int r;
        final int c;
        final int dist;

        Node(int l, int r, int c, int dist) {
            this.l = l;
            this.r = r;
            this.c = c;
            this.dist = dist;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        while (true) {
            // 1. Leer L, R y C ignorando posibles líneas en blanco entre mazmorras.
            String dimLine = nextNonEmptyLine(br);
            if (dimLine == null) {
                break;
            }

            StringTokenizer st = new StringTokenizer(dimLine);
            if (!st.hasMoreTokens()) {
                continue;
            }
            int L = Integer.parseInt(st.nextToken());
            int R = Integer.parseInt(st.nextToken());
            int C = Integer.parseInt(st.nextToken());

            // Condición de terminación de la entrada.
            if (L == 0 && R == 0 && C == 0) {
                break;
            }

            char[][][] grid = new char[L][R][C];
            int startL = -1, startR = -1, startC = -1;

            // 2. Leer los L niveles. Cada nivel tiene R filas de C caracteres,
            // seguido de una línea en blanco.
            for (int l = 0; l < L; l++) {
                for (int r = 0; r < R; r++) {
                    String rowLine = nextNonEmptyLine(br);
                    if (rowLine == null) {
                        return;
                    }
                    // Si hay espacios laterales sueltos, tomamos los primeros C caracteres no blancos.
                    String trimmed = rowLine.trim();
                    for (int c = 0; c < C; c++) {
                        char ch = trimmed.charAt(c);
                        grid[l][r][c] = ch;
                        if (ch == 'S') {
                            startL = l;
                            startR = r;
                            startC = c;
                        }
                    }
                }
                // Consumir la línea en blanco tras cada nivel (si existe).
                br.readLine();
            }

            // 3. Ejecutar BFS 3D desde ('S') para encontrar el camino más corto a 'E'.
            int minutes = bfsEscape(grid, L, R, C, startL, startR, startC);

            if (minutes >= 0) {
                output.append("Escaped in ").append(minutes).append(" minute(s).\n");
            } else {
                output.append("Trapped!\n");
            }
        }

        System.out.print(output.toString());
    }

    /**
     * Búsqueda en anchura (BFS) en una grilla 3D de dimensiones L x R x C.
     * Cada paso a una celda ortogonalmente adyacente vacía ('.' o 'E') cuesta 1 minuto.
     *
     * @return mínimo de minutos hasta 'E', o -1 si es inalcanzable.
     */
    private static int bfsEscape(char[][][] grid, int L, int R, int C,
                                 int startL, int startR, int startC) {
        if (startL < 0) {
            return -1;
        }
        if (grid[startL][startR][startC] == 'E') {
            return 0;
        }

        boolean[][][] visited = new boolean[L][R][C];
        // ArrayDeque es rápido y está disponible en Java 1.7 (evita la sincronización de LinkedList).
        Queue<Node> queue = new ArrayDeque<>();

        visited[startL][startR][startC] = true;
        queue.offer(new Node(startL, startR, startC, 0));

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            for (int dir = 0; dir < 6; dir++) {
                int nl = curr.l + DL[dir];
                int nr = curr.r + DR[dir];
                int nc = curr.c + DC[dir];

                // Verificar límites de la grilla 3D.
                if (nl < 0 || nl >= L || nr < 0 || nr >= R || nc < 0 || nc >= C) {
                    continue;
                }

                // Ignorar celdas ya visitadas o bloqueadas por roca ('#').
                if (visited[nl][nr][nc] || grid[nl][nr][nc] == '#') {
                    continue;
                }

                int nextDist = curr.dist + 1;

                // Como BFS explora en orden no decreciente de distancia,
                // la primera vez que tocamos 'E' garantiza el tiempo mínimo.
                if (grid[nl][nr][nc] == 'E') {
                    return nextDist;
                }

                visited[nl][nr][nc] = true;
                queue.offer(new Node(nl, nr, nc, nextDist));
            }
        }

        return -1;
    }

    /**
     * Devuelve la siguiente línea no vacía de la entrada, o null al llegar a EOF.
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