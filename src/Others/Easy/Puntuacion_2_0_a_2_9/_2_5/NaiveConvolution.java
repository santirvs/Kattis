package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class NaiveConvolution {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        int m = Integer.parseInt(st.nextToken());

        BigInteger[] a = new BigInteger[n];
        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            a[i] = new BigInteger(st.nextToken());
        }

        BigInteger[] b = new BigInteger[m];
        for (int j = 0; j < m; j++) {
            st = nextTokenSource(br, st);
            b[j] = new BigInteger(st.nextToken());
        }

        BigInteger[] c = new BigInteger[n + m - 1];
        for (int k = 0; k < c.length; k++) {
            c[k] = BigInteger.ZERO;
        }

        for (int i = 0; i < n; i++) {
            BigInteger ai = a[i];
            if (ai.signum() == 0) {
                continue;
            }
            for (int j = 0; j < m; j++) {
                BigInteger bj = b[j];
                if (bj.signum() == 0) {
                    continue;
                }
                int idx = i + j;
                c[idx] = c[idx].add(ai.multiply(bj));
            }
        }

        int last = c.length - 1;
        while (last > 0 && c[last].signum() == 0) {
            last--;
        }

        StringBuilder out = new StringBuilder();
        for (int k = 0; k <= last; k++) {
            if (k > 0) {
                out.append(' ');
            }
            out.append(c[k].toString());
        }
        out.append('\n');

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