package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BusTicket {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        // s: precio de un billete sencillo
        // p: precio de un abono de periodo
        // m: duración del abono en días (cubre desde d hasta d + m - 1)
        // n: número total de viajes planificados
        long s = Long.parseLong(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        long p = Long.parseLong(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        long m = Long.parseLong(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        int n = Integer.parseInt(st.nextToken());

        if (n <= 0) {
            System.out.println(0);
            return;
        }

        long[] days = new long[n];
        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            days[i] = Long.parseLong(st.nextToken());
        }

        long answer = minTripCost(s, p, m, n, days);
        System.out.println(answer);
    }

    /**
     * Calcula el coste mínimo para cubrir los n viajes mediante programación
     * dinámica en O(n) con dos punteros.
     *
     * dp[i] = coste mínimo para cubrir los viajes [i .. n - 1].
     * Caso base: dp[n] = 0 (no quedan viajes por pagar).
     */
    private static long minTripCost(long s, long p, long m, int n, long[] days) {
        long[] dp = new long[n + 1];
        dp[n] = 0L;

        // nextIdx apuntará siempre al primer índice >= i cuyo día sea >= days[i] + m.
        // Como days está ordenado de forma no decreciente y vamos de derecha a izquierda,
        // nextIdx solo disminuye a lo largo de todo el algoritmo -> O(n) total.
        int nextIdx = n;

        for (int i = n - 1; i >= 0; i--) {
            long limitDay = days[i] + m;

            // Retrocedemos nextIdx mientras el viaje anterior aún esté fuera del rango del abono.
            while (nextIdx > i && days[nextIdx - 1] >= limitDay) {
                nextIdx--;
            }

            // Opción 1: pagar un billete sencillo para el viaje i.
            long costSingle = s + dp[i + 1];

            // Opción 2: activar un abono en days[i], que cubre [i .. nextIdx - 1].
            long costPeriod = p + dp[nextIdx];

            dp[i] = Math.min(costSingle, costPeriod);
        }

        return dp[0];
    }

    /**
     * Obtiene el siguiente token de la entrada estándar ignorando líneas vacías,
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