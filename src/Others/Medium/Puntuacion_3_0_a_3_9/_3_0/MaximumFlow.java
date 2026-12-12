package Others.Medium.Puntuacion_3_0_a_3_9._3_0;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

/**
 * Problema: Maximum Flow
 *
 * Planteamiento:
 * Dado un grafo dirigido con n nodos (0..n-1) y m aristas con capacidad c >= 0,
 * hallamos el flujo máximo f de s a t y mostramos una descomposición en k pares
 * ordenados (u, v) con flujo neto positivo x > 0.
 *
 * Algoritmo de Dinic:
 * 1. Cada arista directa u -> v de capacidad cap se almacena junto con su
 *    arista inversa v -> u (capacidad inicial 0), enlazadas por índice ('rev').
 * 2. BFS asigna a cada nodo alcanzable desde s un nivel (distancia mínima en
 *    aristas residuales con cap - flow > 0). Si t no es alcanzable, terminamos.
 * 3. DFS envía flujo bloqueante por el grafo de niveles (solo de nivel[u] a
 *    nivel[v] == nivel[u] + 1), usando el arreglo 'ptr' para no reexplorar
 *    aristas saturadas o sin salida en la fase actual.
 *
 * Agrupación de aristas en la salida:
 * - Si hay múltiples aristas directas con el mismo par (u, v), el enunciado
 *   exige emitir cada par (u, v) a lo sumo una vez con flujo > 0.
 * - Acumulamos el flujo positivo de cada arista directa original en una matriz
 *   pairFlow[u][v] y contamos cuántas parejas tienen pairFlow[u][v] > 0.
 *
 * Complejidad:
 * - Tiempo: O(E * sqrt(V)) en redes unitarias/bipartitas y O(V^2 * E) en general.
 * - Espacio: O(V + E) para el grafo residual más O(V^2) para agrupar pares (u, v).
 */
public class MaximumFlow {

    private static final long INF = Long.MAX_VALUE / 4;

    private static class Edge {
        final int to;
        final int rev;
        final long cap;
        final boolean isForward;
        long flow;

        Edge(int to, int rev, long cap, boolean isForward) {
            this.to = to;
            this.rev = rev;
            this.cap = cap;
            this.isForward = isForward;
            this.flow = 0L;
        }
    }

    private static class Dinic {
        private final int n;
        private final List<Edge>[] adj;
        private final int[] level;
        private final int[] ptr;

        @SuppressWarnings("unchecked")
        Dinic(int n) {
            this.n = n;
            this.adj = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                this.adj[i] = new ArrayList<Edge>();
            }
            this.level = new int[n];
            this.ptr = new int[n];
        }

        void addEdge(int from, int to, long cap) {
            Edge fwd = new Edge(to, adj[to].size(), cap, true);
            Edge bwd = new Edge(from, adj[from].size(), 0L, false);
            adj[from].add(fwd);
            adj[to].add(bwd);
        }

        private boolean bfs(int s, int t) {
            Arrays.fill(level, -1);
            Queue<Integer> q = new ArrayDeque<Integer>();
            level[s] = 0;
            q.add(s);

            while (!q.isEmpty()) {
                int u = q.poll();
                for (int i = 0; i < adj[u].size(); i++) {
                    Edge e = adj[u].get(i);
                    if (level[e.to] < 0 && e.cap - e.flow > 0L) {
                        level[e.to] = level[u] + 1;
                        q.add(e.to);
                    }
                }
            }
            return level[t] >= 0;
        }

        private long dfs(int u, int t, long pushed) {
            if (pushed == 0L || u == t) {
                return pushed;
            }
            for (int cid = ptr[u]; cid < adj[u].size(); cid++, ptr[u] = cid) {
                Edge e = adj[u].get(cid);
                if (level[e.to] != level[u] + 1 || e.cap - e.flow <= 0L) {
                    continue;
                }
                long available = e.cap - e.flow;
                long tr = dfs(e.to, t, Math.min(pushed, available));
                if (tr > 0L) {
                    e.flow += tr;
                    adj[e.to].get(e.rev).flow -= tr;
                    return tr;
                }
            }
            return 0L;
        }

        long maxFlow(int s, int t) {
            if (s == t) {
                return 0L;
            }
            long totalFlow = 0L;
            while (bfs(s, t)) {
                Arrays.fill(ptr, 0);
                while (true) {
                    long pushed = dfs(s, t, INF);
                    if (pushed == 0L) {
                        break;
                    }
                    totalFlow += pushed;
                }
            }
            return totalFlow;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        String first = scanner.next();
        if (first == null) {
            return;
        }

        int n = Integer.parseInt(first);
        int m = Integer.parseInt(scanner.next());
        int s = Integer.parseInt(scanner.next());
        int t = Integer.parseInt(scanner.next());

        Dinic dinic = new Dinic(n);
        for (int i = 0; i < m; i++) {
            int u = Integer.parseInt(scanner.next());
            int v = Integer.parseInt(scanner.next());
            long c = Long.parseLong(scanner.next());
            dinic.addEdge(u, v, c);
        }

        long flowValue = dinic.maxFlow(s, t);

        // Agrupamos el flujo positivo de todas las aristas directas por par (u, v).
        long[][] pairFlow = new long[n][n];
        int usedEdgesCount = 0;

        for (int u = 0; u < n; u++) {
            for (int i = 0; i < dinic.adj[u].size(); i++) {
                Edge e = dinic.adj[u].get(i);
                if (e.isForward && e.flow > 0L) {
                    if (pairFlow[u][e.to] == 0L) {
                        usedEdgesCount++;
                    }
                    pairFlow[u][e.to] += e.flow;
                }
            }
        }

        StringBuilder out = new StringBuilder();
        out.append(n).append(' ').append(flowValue).append(' ').append(usedEdgesCount).append('\n');

        for (int u = 0; u < n; u++) {
            for (int v = 0; v < n; v++) {
                if (pairFlow[u][v] > 0L) {
                    out.append(u).append(' ').append(v).append(' ').append(pairFlow[u][v]).append('\n');
                }
            }
        }

        System.out.print(out.toString());
    }

    /**
     * Lector rápido para entradas de redes de flujo.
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