package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class DrivingRange {

    /* =========================================================================
     * LECTOR RÁPIDO DE BYTES (FastInput):
     * Para M <= 1,000,000 líneas (3,000,000 enteros), BufferedReader +
     * StringTokenizer genera millones de objetos String. Leer directamente con
     * un búfer de bytes reduce el tiempo de I/O drásticamente en Java 1.7.
     * =========================================================================
     */
    static class FastInput {
        private final InputStream in = System.in;
        private final byte[] buffer = new byte[1 << 16]; // Búfer de 64 KB
        private int ptr = 0;
        private int len = 0;

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        public int nextInt() throws IOException {
            int c = readByte();
            while (c <= ' ') {
                if (c == -1) return -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val;
        }
    }

    // Representación ligera de una carretera (arista no dirigida)
    static class Edge implements Comparable<Edge> {
        int u;
        int v;
        int w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }

        @Override
        public int compareTo(Edge other) {
            // Orden ascendente por longitud (seguro porque los pesos son positivos <= 10^9)
            return Integer.compare(this.w, other.w);
        }
    }

    // Estructura DSU (Disjoint Set Union / Union-Find)
    static class DSU {
        int[] parent;
        int[] size;
        int components;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            components = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        // Encuentra la raíz con compresión de caminos iterativa (evita StackOverflow)
        int find(int x) {
            int root = x;
            while (parent[root] != root) {
                root = parent[root];
            }
            while (parent[x] != root) {
                int next = parent[x];
                parent[x] = root;
                x = next;
            }
            return root;
        }

        // Une dos componentes usando unión por tamaño; retorna true si se fusionaron
        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return false;

            if (size[rootA] < size[rootB]) {
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
            components--;
            return true;
        }
    }

    public static void main(String[] args) throws IOException {
        FastInput in = new FastInput();

        int N = in.nextInt();
        if (N == -1) return;
        int M = in.nextInt();

        /* =========================================================================
         * PLANTEAMIENTO (Minimum Bottleneck Spanning Tree / Kruskal):
         *
         * 1. Equivalencia con MST:
         *    Necesitamos la mínima autonomía R tal que el subgrafo de aristas con
         *    peso <= R sea conexo. Esto equivale exactamente a encontrar el peso de
         *    la arista MÁS LARGA de un Árbol de Expansión Mínima (MST).
         *
         * 2. Casos Borde:
         *    - Si N <= 1: no hace falta viajar entre ciudades distintas -> 0.
         *    - Si M < N - 1: es imposible conectar N vértices con menos de N - 1
         *      aristas -> "IMPOSSIBLE".
         *
         * 3. Algoritmo de Kruskal:
         *    - Ordenamos las M carreteras de menor a mayor longitud.
         *    - Con el DSU vamos uniendo ciudades.
         *    - En el momento exacto en que el número de componentes llega a 1,
         *      la longitud de la carretera actual es la respuesta mínima posible R.
         *    - Las aristas paralelas (ej. 1-2 de peso 4 y 2-1 de peso 5) y los
         *      bucles se ignoran automáticamente al comprobar rootA == rootB.
         * =========================================================================
         */

        if (N <= 1) {
            System.out.println(0);
            return;
        }

        // Aunque sepamos que es imposible, si es entrada única podemos terminar ya
        if (M < N - 1) {
            System.out.println("IMPOSSIBLE");
            return;
        }

        Edge[] edges = new Edge[M];
        for (int i = 0; i < M; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            int w = in.nextInt();
            edges[i] = new Edge(u, v, w);
        }

        // Ordenar todas las aristas de menor a mayor peso en O(M log M)
        Arrays.sort(edges);

        DSU dsu = new DSU(N);
        int maxEdgeInMST = -1;

        for (int i = 0; i < M; i++) {
            Edge e = edges[i];
            if (dsu.union(e.u, e.v)) {
                maxEdgeInMST = e.w;
                // Parada temprana: en cuanto todo el continente está conectado, terminamos
                if (dsu.components == 1) {
                    break;
                }
            }
        }

        if (dsu.components == 1) {
            System.out.println(maxEdgeInMST);
        } else {
            System.out.println("IMPOSSIBLE");
        }
    }
}