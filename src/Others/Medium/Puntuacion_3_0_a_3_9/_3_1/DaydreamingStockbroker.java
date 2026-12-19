package Others.Medium.Puntuacion_3_0_a_3_9._3_1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DaydreamingStockbroker {

    // Capital inicial y límite máximo de acciones según la formulación estándar del problema.
    private static final long INITIAL_CASH = 100L;
    private static final long MAX_SHARES = 100000L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int days = Integer.parseInt(st.nextToken());
        long[] prices = new long[days];

        for (int i = 0; i < days; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            prices[i] = Long.parseLong(st.nextToken());
        }

        long maxMoney = maximizeMoney(prices, INITIAL_CASH, MAX_SHARES);
        System.out.println(maxMoney);
    }

    /**
     * Calcula el máximo efectivo final posible conociendo los precios diarios.
     *
     * Idea voraz:
     * - Sin comisiones y con precios conocidos, cualquier tramo ascendente (prices[t + 1] > prices[t])
     *   permite comprar hoy hasta el tope MAX_SHARES (o lo que alcance el efectivo) y vender mañana.
     * - Si el precio baja o se mantiene, no conviene comprar hoy para el día siguiente.
     */
    private static long maximizeMoney(long[] prices, long initialCash, long maxShares) {
        int days = prices.length;
        if (days == 0) {
            return initialCash;
        }

        long cash = initialCash;
        long ownedShares = 0L;

        for (int t = 0; t < days - 1; t++) {
            long todayPrice = prices[t];
            long tomorrowPrice = prices[t + 1];

            // Si ya teníamos acciones y el precio va a bajar o mantenerse,
            // las vendemos hoy para asegurar su valor antes de la caída.
            if (ownedShares > 0L && tomorrowPrice <= todayPrice) {
                cash += ownedShares * todayPrice;
                ownedShares = 0L;
            }

            // Si mañana el precio sube, compramos tantas acciones como podamos
            // respetando el límite máximo de cartera (maxShares).
            if (tomorrowPrice > todayPrice) {
                long roomInPortfolio = maxShares - ownedShares;
                long affordableShares = cash / todayPrice;
                long toBuy = Math.min(roomInPortfolio, affordableShares);

                if (toBuy > 0L) {
                    cash -= toBuy * todayPrice;
                    ownedShares += toBuy;
                }
            }
        }

        // Liquidamos cualquier acción restante en el último día.
        if (ownedShares > 0L) {
            cash += ownedShares * prices[days - 1];
            ownedShares = 0L;
        }

        return cash;
    }

    /**
     * Lee tokens de la entrada estándar ignorando líneas vacías,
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