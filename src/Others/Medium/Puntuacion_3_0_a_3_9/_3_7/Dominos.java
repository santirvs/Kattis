package Others.Medium.Puntuacion_3_0_a_3_9._3_7;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class Dominos {

    static class FR_Int {
        private final InputStream in = System.in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;
            }
            return buffer[head++];
        }

        public int nextInt() throws IOException {
            int c = read();
            while (c != -1 && c <= 32) {
                c = read();
            }
            if (c == -1) return -1;

            boolean negativo = false;
            if (c == '-') {
                negativo = true;
                c = read();
            }

            int res = 0;
            while (c > 32) {
                res = res * 10 + (c - '0');
                c = read();
            }
            return negativo ? -res : res;
        }
    }

    static class TarjanSCC {
        private final int n;
        private final List<List<Integer>> adj;
        private int timer = 0;
        private int sccCount = 0;
        private final int[] disc;
        private final int[] low;
        private final int[] sccId;
        private final boolean[] onStack;
        private final Deque<Integer> stack = new ArrayDeque<>();

        public TarjanSCC(int n, List<List<Integer>> adj) {
            this.n = n;
            this.adj = adj;
            this.disc = new int[n + 1];
            this.low = new int[n + 1];
            this.sccId = new int[n + 1];
            this.onStack = new boolean[n + 1];
            Arrays.fill(disc, -1);
            Arrays.fill(sccId, -1);
        }

        public int run() {
            for (int i = 1; i <= n; i++) {
                if (disc[i] == -1) {
                    dfs(i);
                }
            }

            int[] inDegree = new int[sccCount];
            for (int u = 1; u <= n; u++) {
                int sccU = sccId[u];
                for (int v : adj.get(u)) {
                    int sccV = sccId[v];
                    if (sccU != sccV) {
                        inDegree[sccV]++;
                    }
                }
            }

            int ans = 0;
            for (int i = 0; i < sccCount; i++) {
                if (inDegree[i] == 0) {
                    ans++;
                }
            }
            return ans;
        }

        private void dfs(int u) {
            disc[u] = low[u] = timer++;
            stack.push(u);
            onStack[u] = true;

            for (int v : adj.get(u)) {
                if (disc[v] == -1) {
                    dfs(v);
                    low[u] = Math.min(low[u], low[v]);
                } else if (onStack[v]) {
                    low[u] = Math.min(low[u], disc[v]);
                }
            }

            if (low[u] == disc[u]) {
                while (true) {
                    int v = stack.pop();
                    onStack[v] = false;
                    sccId[v] = sccCount;
                    if (v == u) break;
                }
                sccCount++;
            }
        }
    }

    public static void main(String[] args) throws IOException {
        FR_Int sc = new FR_Int();
        int numCasos = sc.nextInt();
        if (numCasos == -1) return;

        StringBuilder out = new StringBuilder();
        while (numCasos-- > 0) {
            int numPiezas = sc.nextInt();
            int numLineasCaso = sc.nextInt();

            List<List<Integer>> adj = new ArrayList<>(numPiezas + 1);
            for (int i = 0; i <= numPiezas; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < numLineasCaso; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                adj.get(u).add(v);
            }

            TarjanSCC solver = new TarjanSCC(numPiezas, adj);
            out.append(solver.run()).append('\n');
        }

        System.out.print(out);
    }
}