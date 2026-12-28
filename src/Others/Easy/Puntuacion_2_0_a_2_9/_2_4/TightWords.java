package Others.Easy.Puntuacion_2_0_a_2_9._2_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.StringTokenizer;

public class TightWords {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = nextTokenSource(br, null);

        while (st != null) {
            int k = Integer.parseInt(st.nextToken());
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            int n = Integer.parseInt(st.nextToken());

            int alphabet = k + 1;
            double[] dp = new double[alphabet];
            for (int d = 0; d < alphabet; d++) {
                dp[d] = 1.0;
            }

            // DP en 1D sobre la longitud actual (2 .. n)
            for (int len = 2; len <= n; len++) {
                double[] next = new double[alphabet];
                for (int d = 0; d < alphabet; d++) {
                    double ways = dp[d];
                    if (d > 0) {
                        ways += dp[d - 1];
                    }
                    if (d + 1 < alphabet) {
                        ways += dp[d + 1];
                    }
                    next[d] = ways;
                }
                dp = next;
            }

            double tightCount = 0.0;
            for (int d = 0; d < alphabet; d++) {
                tightCount += dp[d];
            }

            double totalCount = Math.pow((double) alphabet, (double) n);
            double percentage = (tightCount * 100.0) / totalCount;

            out.append(String.format(Locale.US, "%.9f%n", percentage));
            st = nextTokenSource(br, st);
        }

        System.out.print(out.toString());
    }

    /**
     * Obtiene el siguiente token ignorando líneas vacías, compatible con Java 1.7.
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