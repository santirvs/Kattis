package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * Problema: On Average They're Purple
 * Enfoque: Camino mas corto mediante BFS desde el nodo 1 hasta el nodo N.
 *
 * Planteamiento general:
 * - Sea d la longitud (en numero de aristas) de un camino minimo entre el nodo 1 y el nodo N
 *   en el grafo no dirigido y conexo.
 * - Cota superior: un camino de d aristas tiene d - 1 pares de aristas consecutivas, por lo que
 *   nunca puede tener mas de d - 1 cambios de color. Como Bob busca minimizar los cambios entre
 *   todos los caminos de 1 a N, el minimo que el obtendra es como mucho d - 1.
 * - Cota inferior (estrategia de Alice): sea dist[x] la distancia minima desde 1 hasta x.
 *   Alice asigna a cada arista (u, v) un color segun la paridad de min(dist[u], dist[v])
 *   (por ejemplo, par -> color 0, impar -> color 1). Cualquier camino de 1 (dist = 0) a N
 *   (dist = d) debe atravesar al menos una arista con min(dist) = 0, otra con min(dist) = 1,
 *   ..., hasta min(dist) = d - 1. Al alternar la paridad en cada etapa, Bob se ve obligado a
 *   hacer al menos d - 1 cambios de color.
 * - Por tanto, la respuesta optima es siempre d - 1 (con d >= 1, ya que el grafo es conexo y
 *   tiene M >= 1 aristas).
 *
 * Complejidad:
 * - Tiempo: O(N + M) para construir el grafo y recorrerlo con BFS.
 * - Espacio: O(N + M) para las listas de adyacencia, distancias y cola.
 *
 * Compatibilidad: Java 1.7 (sin lambdas, streams ni operadores de versiones superiores).
 */
public class OnAverageTheyArePurple {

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
        int n = scanner.nextInt();
        if (n == -1) {
            return;
        }
        int m = scanner.nextInt();

        // Listas de adyacencia para nodos numerados de 1 a n.
        List<List<Integer>> adj = new ArrayList<List<Integer>>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int shortestEdges = bfsShortestPathEdges(adj, 1, n);
        int maxForcedChanges = shortestEdges - 1;
        System.out.println(maxForcedChanges);
    }

    /**
     * Calcula la longitud minima en numero de aristas desde el nodo start hasta el nodo target
     * mediante busqueda en anchura (BFS).
     */
    private static int bfsShortestPathEdges(List<List<Integer>> adj, int start, int target) {
        int n = adj.size() - 1;
        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<Integer>();
        dist[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            int currentDist = dist[u];

            // Al ser un grafo no ponderado, la primera vez que alcanzamos target
            // obtenemos su distancia minima exacta en numero de aristas.
            if (u == target) {
                return currentDist;
            }

            List<Integer> neighbors = adj.get(u);
            for (int i = 0; i < neighbors.size(); i++) {
                int v = neighbors.get(i);
                if (dist[v] == -1) {
                    dist[v] = currentDist + 1;
                    queue.offer(v);
                }
            }
        }

        // En un grafo conexo con start != target siempre se alcanza target.
        return 0;
    }
}