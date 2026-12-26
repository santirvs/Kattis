package Others.Easy.Puntuacion_2_0_a_2_9._2_5;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CardTrading {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int totalCards = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        int numTypes = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        int targetCombos = Integer.parseInt(st.nextToken());

        // Conteo inicial de cartas de cada tipo (1..numTypes).
        // El enunciado garantiza que ningún tipo aparece más de 2 veces.
        int[] counts = new int[numTypes];
        for (int i = 0; i < totalCards; i++) {
            st = nextTokenSource(br, st);
            int type = Integer.parseInt(st.nextToken()) - 1;
            counts[type]++;
        }

        long[] comboCosts = new long[numTypes];
        long baseSellGain = 0L;

        for (int i = 0; i < numTypes; i++) {
            st = nextTokenSource(br, st);
            long buyPrice = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            long sellPrice = Long.parseLong(st.nextToken());

            long c = counts[i];

            // Estrategia base: vender todas las cartas de este tipo.
            baseSellGain += c * sellPrice;

            // Si convertimos este tipo en un combo (tener 2 cartas):
            // - Pagamos (2 - c) * buyPrice para completar el par.
            // - Perdemos c * sellPrice que habíamos contado en baseSellGain.
            long missingToPair = 2L - c;
            comboCosts[i] = missingToPair * buyPrice + c * sellPrice;
        }

        // Elegimos los K tipos con menor coste neto para formar combos.
        Arrays.sort(comboCosts);

        long combosCostSum = 0L;
        for (int i = 0; i < targetCombos; i++) {
            combosCostSum += comboCosts[i];
        }

        long maxProfit = baseSellGain - combosCostSum;
        System.out.println(maxProfit);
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