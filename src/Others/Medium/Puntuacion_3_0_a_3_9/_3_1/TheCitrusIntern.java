package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class TheCitrusIntern {

    // Valor infinito suficientemente grande para que no desborde al sumar costes en long.
    private static final long INF = Long.MAX_VALUE / 4L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        if (n <= 0) {
            System.out.println(0);
            return;
        }

        long[] cost = new long[n];
        boolean[] hasParent = new boolean[n];

        // Lista de adyacencia para los subordinados directos de cada miembro.
        @SuppressWarnings("unchecked")
        List<Integer>[] children = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            children[i] = new ArrayList<Integer>();
        }

        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            cost[i] = Long.parseLong(st.nextToken());

            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            int numSubs = Integer.parseInt(st.nextToken());

            for (int j = 0; j < numSubs; j++) {
                st = nextTokenSource(br, st);
                if (st == null) {
                    return;
                }
                int sub = Integer.parseInt(st.nextToken());
                children[i].add(Integer.valueOf(sub));
                hasParent[sub] = true;
            }
        }

        // La raíz es el único miembro sin supervisor inmediato.
        int root = 0;
        for (int i = 0; i < n; i++) {
            if (!hasParent[i]) {
                root = i;
                break;
            }
        }

        long minCost = solveTreeDP(n, root, cost, children);
        System.out.println(minCost);
    }

    /**
     * Calcula el coste mínimo de infiltración usando programación dinámica en árbol
     * con recorrido iterativo en postorden (evita StackOverflowError en árboles profundos).
     */
    private static long solveTreeDP(int n, int root, long[] cost, List<Integer>[] children) {
        // Paso 1: Obtener un orden de visita de raíz a hojas mediante pila explícita.
        int[] order = new int[n];
        int[] stack = new int[n];
        int top = 0;
        int idx = 0;

        stack[top++] = root;
        while (top > 0) {
            int u = stack[--top];
            order[idx++] = u;
            List<Integer> subs = children[u];
            for (int i = 0; i < subs.size(); i++) {
                stack[top++] = subs.get(i).intValue();
            }
        }

        // Estados DP para cada nodo u:
        // in[u]  = u está sobornado (cubre a u, a su padre y a todos sus hijos).
        // cov[u] = u NO está sobornado, pero su padre SÍ lo está (u ya queda cubierto).
        // unc[u] = u NO está sobornado y su padre TAMPOCO (al menos un hijo debe estar en in[]).
        long[] in = new long[n];
        long[] cov = new long[n];
        long[] unc = new long[n];

        // Paso 2: Procesar el árbol en orden inverso (postorden: hijos antes que padres).
        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            List<Integer> subs = children[u];

            if (subs.isEmpty()) {
                // Caso base (hoja sin subordinados):
                // - Si se soborna: paga cost[u].
                // - Si la cubre el padre: coste 0.
                // - Si no la cubre el padre: imposible (no tiene hijos que la cubran).
                in[u] = cost[u];
                cov[u] = 0L;
                unc[u] = INF;
                continue;
            }

            long sumForIn = cost[u];   // Los hijos no pueden sobornarse, pero sí quedan cubiertos (cov).
            long sumForFree = 0L;      // Base para cov[u] y unc[u]: cada hijo elige min(in[v], unc[v]).
            long minExtraDelta = INF;  // Mínimo sobrecoste para forzar a al menos un hijo a in[v].
            boolean pickedAnyIn = false;

            for (int j = 0; j < subs.size(); j++) {
                int v = subs.get(j).intValue();

                // Si u se soborna, v NO puede sobornarse, pero v ya queda cubierto por u.
                // Como cov[v] <= unc[v] siempre (tener padre sobornado no empeora el óptimo),
                // sumamos min(cov[v], unc[v]).
                long bestChildCoveredByParent = Math.min(cov[v], unc[v]);
                sumForIn += bestChildCoveredByParent;

                // Si u NO se soborna, cada hijo v debe quedar válido por su cuenta (in[v] o unc[v]).
                long bestChildIndependent = Math.min(in[v], unc[v]);
                sumForFree += bestChildIndependent;

                if (in[v] <= unc[v]) {
                    pickedAnyIn = true;
                } else {
                    long delta = in[v] - unc[v];
                    if (delta < minExtraDelta) {
                        minExtraDelta = delta;
                    }
                }
            }

            in[u] = sumForIn;
            cov[u] = sumForFree;

            // Para unc[u], al menos un hijo v debe estar sobornado (in[v]).
            if (pickedAnyIn) {
                unc[u] = sumForFree;
            } else {
                unc[u] = sumForFree + minExtraDelta;
            }
        }

        // La raíz no tiene padre que la cubra, así que solo son válidos in[root] y unc[root].
        return Math.min(in[root], unc[root]);
    }

    /**
     * Lee el siguiente token de la entrada estándar ignorando líneas vacías,
     * compatible con Java 1.7.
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