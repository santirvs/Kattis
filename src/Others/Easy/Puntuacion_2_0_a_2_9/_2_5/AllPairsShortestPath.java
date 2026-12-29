package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Problema: All Pairs Shortest Path (caminos mínimos entre todos los pares).
 *
 * Planteamiento general:
 * - Grafo dirigido de n nodos (0..n-1), m aristas con pesos (pueden ser negativos)
 *   y q consultas (u, v). Termina con "0 0 0".
 * - Algoritmo: Floyd-Warshall clasico en O(n^3) por caso, con propagacion
 *   explicita de ciclos negativos para responder "-Infinity", "Impossible" o la
 *   distancia minima.
 *
 * Riesgos numericos y diseno:
 * - Se usa long con INF = Long.MAX_VALUE / 4L para evitar desbordamientos al
 *   sumar dos distancias o comparar candidatos.
 * - Si hay aristas paralelas u -> v, se conserva la de menor peso.
 * - Los bucles negativos (i -> i con w < 0) quedan reflejados en dist[i][i] < 0.
 *
 * Complejidad:
 * - Tiempo: O(n^3 + m + q) por caso.
 * - Espacio: O(n^2) para dist y negInf.
 */
public class AllPairsShortestPath {

    // Cota superior segura para representar "sin camino" evitando overflow en sumas.
    private static final long INF = Long.MAX_VALUE / 4L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = nextTokenSource(br, null);

        // Bucle principal por caso de prueba hasta encontrar la centinela 0 0 0.
        while (st != null) {
            // Fase 1: Lectura de cabecera del caso (n, m, q).
            int n = Integer.parseInt(st.nextToken());
            st = nextTokenSource(br, st);
            int m = Integer.parseInt(st.nextToken());
            st = nextTokenSource(br, st);
            int q = Integer.parseInt(st.nextToken());

            if (n == 0 && m == 0 && q == 0) {
                break;
            }

            // Fase 2: Inicializacion de la matriz de distancias.
            // Invariante: dist[i][i] = 0 (salvo que un bucle negativo lo rebaje),
            // y dist[i][j] = INF para i != j hasta cargar las aristas.
            long[][] dist = new long[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    dist[i][j] = (i == j) ? 0L : INF;
                }
            }

            // Carga de aristas dirigidas; ante aristas multiples nos quedamos con la minima.
            for (int i = 0; i < m; i++) {
                st = nextTokenSource(br, st);
                int u = Integer.parseInt(st.nextToken());
                st = nextTokenSource(br, st);
                int v = Integer.parseInt(st.nextToken());
                st = nextTokenSource(br, st);
                long w = Long.parseLong(st.nextToken());
                if (w < dist[u][v]) {
                    dist[u][v] = w;
                }
            }

            // Fase 3: Relajacion de Floyd-Warshall.
            // Invariante tras la iteracion k: dist[i][j] es el camino minimo de i a j
            // usando unicamente nodos intermedios en {0..k}.
            for (int k = 0; k < n; k++) {
                long[] distK = dist[k];
                for (int i = 0; i < n; i++) {
                    long dik = dist[i][k];
                    if (dik == INF) {
                        continue;
                    }
                    long[] distI = dist[i];
                    for (int j = 0; j < n; j++) {
                        long dkj = distK[j];
                        if (dkj == INF) {
                            continue;
                        }
                        long cand = dik + dkj;
                        if (cand < distI[j]) {
                            distI[j] = cand;
                        }
                    }
                }
            }

            // Fase 4: Deteccion de "-Infinity".
            // Un par (u, v) tiene distancia arbitrariamente pequena si existe algun nodo k
            // perteneciente o alcanzable desde un ciclo negativo (dist[k][k] < 0) tal que
            // u puede llegar a k y k puede llegar a v.
            boolean[][] negInf = new boolean[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][j] == INF) {
                        continue;
                    }
                    for (int k = 0; k < n; k++) {
                        if (dist[k][k] < 0L && dist[i][k] < INF && dist[k][j] < INF) {
                            negInf[i][j] = true;
                            break;
                        }
                    }
                }
            }

            // Fase 5: Respuesta a consultas en O(1) por consulta.
            // Prioridad: -Infinity > Impossible > distancia minima.
            for (int qi = 0; qi < q; qi++) {
                st = nextTokenSource(br, st);
                int u = Integer.parseInt(st.nextToken());
                st = nextTokenSource(br, st);
                int v = Integer.parseInt(st.nextToken());

                if (negInf[u][v]) {
                    out.append("-Infinity\n");
                } else if (dist[u][v] >= INF / 2L) {
                    out.append("Impossible\n");
                } else {
                    out.append(dist[u][v]).append('\n');
                }
            }

            // Separador obligatorio entre casos de prueba.
            out.append('\n');
            st = nextTokenSource(br, st);
        }

        System.out.print(out.toString());
    }

    /**
     * Obtiene el siguiente token valido ignorando lineas vacias o con espacios,
     * manteniendo compatibilidad estricta con Java 1.7.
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