package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.StringTokenizer;

public class ExchangeRates {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        while (true) {
            // Leer n (número de días predichos)
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return;
                }
                line = line.trim();
                if (!line.isEmpty()) {
                    st = new StringTokenizer(line);
                }
            }

            int days = Integer.parseInt(st.nextToken());
            if (days == 0) {
                break; // Centinela de fin de entrada
            }

            // Saldo inicial: $1000.00 CAD = 100,000 centavos de CAD, y 0 centavos de USD
            long maxCadCents = 100000L;
            long maxUsdCents = 0L;

            for (int d = 0; d < days; d++) {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();
                    if (line == null) {
                        return;
                    }
                    line = line.trim();
                    if (!line.isEmpty()) {
                        st = new StringTokenizer(line);
                    }
                }

                // Precio de 1 USD en CAD en el día d
                double rate = Double.parseDouble(st.nextToken());

                // 1. Intentar cambiar todo el saldo de CAD a USD (comisión del 3% => queda 0.97)
                //    (maxCadCents / 100.0) / rate = dólares USD; * 100.0 = centavos USD
                long candidateUsd = (long) Math.floor((maxCadCents / rate) * 0.97);
                if (candidateUsd > maxUsdCents) {
                    maxUsdCents = candidateUsd;
                }

                // 2. Intentar cambiar todo el saldo de USD a CAD (comisión del 3% => queda 0.97)
                //    (maxUsdCents / 100.0) * rate = dólares CAD; * 100.0 = centavos CAD
                long candidateCad = (long) Math.floor((maxUsdCents * rate) * 0.97);
                if (candidateCad > maxCadCents) {
                    maxCadCents = candidateCad;
                }
            }

            // Convertir centavos de CAD a dólares y formatear a 2 decimales con punto decimal
            System.out.printf(Locale.US, "%.2f%n", maxCadCents / 100.0);
        }
    }
}