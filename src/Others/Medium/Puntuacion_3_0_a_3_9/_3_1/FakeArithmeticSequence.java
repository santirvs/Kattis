package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

public class FakeArithmeticSequence {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            a[i] = Long.parseLong(st.nextToken());
        }

        if (n <= 2) {
            System.out.println(n);
            return;
        }

        // Posiciones donde aparece cada valor (en orden ascendente).
        Map<Long, List<Integer>> posMap = new HashMap<Long, List<Integer>>(n * 2);
        for (int i = 0; i < n; i++) {
            List<Integer> list = posMap.get(a[i]);
            if (list == null) {
                list = new ArrayList<Integer>();
                posMap.put(a[i], list);
            }
            list.add(i);
        }

        // dp[i][j] = longitud maxima de subsecuencia valida terminada en (a[i], a[j])
        // con i < j. Al menos vale 2 para cualquier par (i, j).
        int[][] dp = new int[n][n];
        int best = 2;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                dp[i][j] = 2;
                long need = a[j] - a[i];
                List<Integer> candidates = posMap.get(need);
                if (candidates != null) {
                    int idx = upperBoundLessThan(candidates, i) - 1;
                    if (idx >= 0) {
                        int k = candidates.get(idx);
                        int candLen = dp[k][i] + 1;
                        if (candLen > dp[i][j]) {
                            dp[i][j] = candLen;
                        }
                    }
                }
                if (dp[i][j] > best) {
                    best = dp[i][j];
                }
            }
        }

        System.out.println(best);
    }

    /**
     * Devuelve el numero de elementos en 'list' estrictamente menores que 'target'.
     */
    private static int upperBoundLessThan(List<Integer> list, int target) {
        int lo = 0;
        int hi = list.size();
        while (lo < hi) {
            int mid = lo + ((hi - lo) >>> 1);
            if (list.get(mid) < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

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