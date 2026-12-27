package Others.Easy.Puntuacion_2_0_a_2_9._2_6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class DingDongDitch {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        int q = Integer.parseInt(st.nextToken());

        // Leer valores de enfado de las N casas
        long[] anger = new long[n];
        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            anger[i] = Long.parseLong(st.nextToken());
        }

        // Ordenar de menor a mayor para tomar siempre las casas más seguras
        Arrays.sort(anger);

        // Sumas prefijas en long para evitar desbordamiento
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + anger[i];
        }

        // Responder cada amigo en O(1)
        for (int i = 0; i < q; i++) {
            st = nextTokenSource(br, st);
            int b = Integer.parseInt(st.nextToken());
            out.append(prefix[b]).append('\n');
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