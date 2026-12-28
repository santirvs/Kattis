package Others.Medium.Puntuacion_3_0_a_3_9._3_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class AlgebraicTeamwork {

    private static final long MOD = 1000000007L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int t = Integer.parseInt(st.nextToken());
        int[] ns = new int[t];
        int maxN = 1;

        for (int i = 0; i < t; i++) {
            st = nextTokenSource(br, st);
            int n = Integer.parseInt(st.nextToken());
            ns[i] = n;
            if (n > maxN) {
                maxN = n;
            }
        }

        // Precalculo de factoriales modulo 10^9 + 7
        long[] fact = new long[maxN + 1];
        fact[0] = 1L;
        for (int i = 1; i <= maxN; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < t; i++) {
            // La unica permutacion idempotente (f(f(x)) = f(x)) es la identidad.
            long ans = fact[ns[i]] - 1L;
            if (ans < 0L) {
                ans += MOD;
            }
            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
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