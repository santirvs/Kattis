package Others.Easy.Puntuacion_2_0_a_2_9._2_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class HydrasHeads {

    // Límite superior razonable para cabezas y colas durante la exploración BFS
    private static final int MAX_STATE = 200;

    /**
     * Representa un estado de la hidra con 'heads' cabezas y 'tails' colas.
     */
    private static class State {
        final int heads;
        final int tails;

        State(int heads, int tails) {
            this.heads = heads;
            this.tails = tails;
        }
    }

    /**
     * Calcula el mínimo número de movimientos para llevar (startHeads, startTails)
     * hasta (0, 0), o devuelve -1 si no es posible.
     */
    private static int minMovesToKillHydra(int startHeads, int startTails) {
        if (startHeads == 0 && startTails == 0) {
            return 0;
        }

        boolean[][] visited = new boolean[MAX_STATE + 1][MAX_STATE + 1];
        int[][] dist = new int[MAX_STATE + 1][MAX_STATE + 1];

        Queue<State> queue = new LinkedList<State>();

        if (startHeads <= MAX_STATE && startTails <= MAX_STATE) {
            visited[startHeads][startTails] = true;
            dist[startHeads][startTails] = 0;
            queue.add(new State(startHeads, startTails));
        }

        while (!queue.isEmpty()) {
            State current = queue.poll();
            int h = current.heads;
            int t = current.tails;
            int currentDist = dist[h][t];

            // Generamos los posibles estados siguientes según los 4 movimientos:
            // 1) Cortar 1 cabeza (h >= 1) -> crece 1 cabeza: (h, t)
            // 2) Cortar 1 cola (t >= 1) -> crecen 2 colas: (h, t + 1)
            // 3) Cortar 2 cabezas (h >= 2) -> no crece nada: (h - 2, t)
            // 4) Cortar 2 colas (t >= 2) -> crece 1 cabeza: (h + 1, t - 2)
            int[] nextH = new int[4];
            int[] nextT = new int[4];
            int count = 0;

            if (h >= 1) {
                nextH[count] = h;
                nextT[count] = t;
                count++;
            }
            if (t >= 1) {
                nextH[count] = h;
                nextT[count] = t + 1;
                count++;
            }
            if (h >= 2) {
                nextH[count] = h - 2;
                nextT[count] = t;
                count++;
            }
            if (t >= 2) {
                nextH[count] = h + 1;
                nextT[count] = t - 2;
                count++;
            }

            for (int i = 0; i < count; i++) {
                int nh = nextH[i];
                int nt = nextT[i];

                // Condición de victoria: 0 cabezas y 0 colas
                if (nh == 0 && nt == 0) {
                    return currentDist + 1;
                }

                // Ignorar estados fuera de rango o ya visitados
                if (nh < 0 || nt < 0 || nh > MAX_STATE || nt > MAX_STATE) {
                    continue;
                }
                if (!visited[nh][nt]) {
                    visited[nh][nt] = true;
                    dist[nh][nt] = currentDist + 1;
                    queue.add(new State(nh, nt));
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();
        StringTokenizer st = null;
        String line;

        while ((line = reader.readLine()) != null) {
            st = new StringTokenizer(line);
            while (st.hasMoreTokens()) {
                int h = Integer.parseInt(st.nextToken());
                if (!st.hasMoreTokens()) {
                    // Si por algún motivo el segundo número está en la siguiente línea
                    while ((line = reader.readLine()) != null) {
                        st = new StringTokenizer(line);
                        if (st.hasMoreTokens()) {
                            break;
                        }
                    }
                    if (st == null || !st.hasMoreTokens()) {
                        break;
                    }
                }
                int t = Integer.parseInt(st.nextToken());

                // La entrada termina en una línea con dos ceros: "0 0"
                if (h == 0 && t == 0) {
                    System.out.print(output.toString());
                    return;
                }

                output.append(minMovesToKillHydra(h, t)).append('\n');
            }
        }

        System.out.print(output.toString());
    }
}