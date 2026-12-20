package Others.Medium.Puntuacion_3_0_a_3_9._3_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class EmergencyContestRunning {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        long n = Long.parseLong(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        long k = Long.parseLong(st.nextToken());

        System.out.println(shortestPath(n, k));
    }

    /**
     * Calcula la distancia mínima de 0 a n - 1 en O(1) usando long,
     * evitando OutOfMemoryError y desbordamientos en casos grandes.
     */
    private static long shortestPath(long n, long k) {
        if (n <= 1L) {
            return 0L;
        }

        long target = n - 1L;
        long direct = target;

        if (k <= 0L || k > target) {
            return direct;
        }

        long lastMult = (target / k) * k;
        long jumpCost = (lastMult > k) ? 1L : 0L;
        long viaMultiples = k + jumpCost + (target - lastMult);

        return Math.min(direct, viaMultiples);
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