package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Wheels {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null || line.trim().isEmpty()) return;

        int T = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        while (T-- > 0) {
            line = br.readLine();
            // Saltar posibles líneas vacías entre casos de prueba
            while (line != null && line.trim().isEmpty()) {
                line = br.readLine();
            }
            if (line == null) break;

            int N = Integer.parseInt(line.trim());

            long[] x = new long[N];
            long[] y = new long[N];
            long[] r = new long[N];

            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                x[i] = Long.parseLong(st.nextToken());
                y[i] = Long.parseLong(st.nextToken());
                r[i] = Long.parseLong(st.nextToken());
            }

            /* =========================================================================
             * PLANTEAMIENTO:
             *
             * 1. Modelado como Grafo:
             *    - Vértices: Las N ruedas (indexadas de 0 a N - 1).
             *    - Aristas: Existe una arista entre la rueda i y la rueda j si son
             *      tangentes exteriormente (se tocan sin solaparse):
             *          (x_i - x_j)^2 + (y_i - y_j)^2 == (r_i + r_j)^2
             *      Se usa 'long' al cuadrado para evitar errores de precisión con double.
             *
             * 2. Propagación del Sentido de Giro (BFS):
             *    - dir[i] =  0  -> No alcanzada (not moving)
             *    - dir[i] =  1  -> Sentido horario (clockwise)
             *    - dir[i] = -1  -> Sentido antihorario (counterclockwise)
             *    Cada rueda adyacente gira en sentido opuesto a la que la mueve.
             *
             * 3. Simplificación Telescópica de la Velocidad:
             *    Como la rueda 0 gira a 1 vuelta/min, para cualquier cadena de ruedas
             *    engranadas los radios intermedios se cancelan:
             *          w_i = 1 * (r_0 / r_1) * (r_1 / r_2) * ... * (r_{i-1} / r_i)
             *          w_i = r_0 / r_i
             *    Por lo tanto, NO hace falta multiplicar fracciones durante el BFS;
             *    basta con simplificar r_0 / r_i usando el MCD (gcd).
             * =========================================================================
             */

            // 1. Construir lista de adyacencia comprobando tangencia entre todos los pares
            List<List<Integer>> adj = new ArrayList<List<Integer>>(N);
            for (int i = 0; i < N; i++) {
                adj.add(new ArrayList<Integer>());
            }

            for (int i = 0; i < N; i++) {
                for (int j = i + 1; j < N; j++) {
                    long dx = x[i] - x[j];
                    long dy = y[i] - y[j];
                    long distSq = dx * dx + dy * dy;

                    long sumR = r[i] + r[j];
                    long sumRSq = sumR * sumR;

                    // Si las circunferencias se tocan exactamente en un punto exterior
                    if (distSq == sumRSq) {
                        adj.get(i).add(j);
                        adj.get(j).add(i);
                    }
                }
            }

            // 2. BFS desde la rueda 0 (gira clockwise a 1 vuelta/min)
            int[] dir = new int[N]; // Inicializado en 0 (not moving)
            Queue<Integer> queue = new ArrayDeque<Integer>();

            dir[0] = 1; // 1 = clockwise, -1 = counterclockwise
            queue.add(0);

            while (!queue.isEmpty()) {
                int u = queue.poll();

                for (int v : adj.get(u)) {
                    if (dir[v] == 0) {
                        dir[v] = -dir[u]; // Invierte el sentido de giro respecto a u
                        queue.add(v);
                    }
                }
            }

            // 3. Construcción de la salida
            long r0 = r[0];
            for (int i = 0; i < N; i++) {
                if (dir[i] == 0) {
                    out.append("not moving\n");
                } else {
                    long g = gcd(r0, r[i]);
                    long p = r0 / g;
                    long q = r[i] / g;

                    if (q == 1) {
                        out.append(p);
                    } else {
                        out.append(p).append('/').append(q);
                    }

                    if (dir[i] == 1) {
                        out.append(" clockwise\n");
                    } else {
                        out.append(" counterclockwise\n");
                    }
                }
            }
        }

        // Volcado único de toda la salida
        System.out.print(out.toString());
    }

    /**
     * Algoritmo de Euclides para calcular el Máximo Común Divisor (GCD) en O(log(min(a, b))).
     */
    private static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}