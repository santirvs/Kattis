package Others.Medium.Puntuacion_4_0_a_4_9._4_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SixSeven {

    private static final int TARGET = 67;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String lineN = br.readLine();
        if (lineN == null || lineN.trim().isEmpty()) return;

        int N = Integer.parseInt(lineN.trim());
        String s = br.readLine().trim();

        // 1. Mapeo de cada carta a su valor numérico
        int[] val = new int[N];
        for (int i = 0; i < N; i++) {
            val[i] = cardValue(s.charAt(i));
        }

        /* =========================================================================
         * PLANTEAMIENTO CON BITMASK DP + PODA (PRUNING):
         *
         * 1. Definición del Estado:
         *    dp[mask][v] = true si es posible obtener exactamente el valor `v`
         *                  (1 <= v <= 67) usando todas las cartas cuyos bits
         *                  están encendidos en `mask`.
         *
         * 2. Poda por Monotonía:
         *    Todas las cartas tienen valor >= 1. Por tanto, cualquier operación
         *    de suma (+) o multiplicación (*) entre enteros positivos NUNCA
         *    disminuye el valor: a + b >= max(a, b) y a * b >= max(a, b).
         *    Cualquier resultado intermedio > 67 jamás podrá reducirse a 67,
         *    por lo que se descarta de inmediato.
         *
         * 3. Representación de Paréntesis:
         *    Particionar `mask` en dos submáscaras disjuntas y no vacías
         *    (`sub` y `other = mask ^ sub`) equivale exactamente a formar dos
         *    subexpresiones independientes entre paréntesis y combinarlas en la
         *    raíz del árbol de expresión mediante '+' o '*'.
         *
         * 4. Optimización de Conmutatividad:
         *    Como '+' y '*' son conmutativos, no necesitamos probar (sub, other)
         *    y luego (other, sub). Exigimos que `sub < other` para reducir el
         *    trabajo a la mitad.
         * =========================================================================
         */

        int totalMasks = 1 << N;
        boolean[][] dp = new boolean[totalMasks][TARGET + 1];

        // Guardamos también los valores alcanzables de cada máscara en una lista compacta
        // para no tener que iterar siempre de 1 a 67 en los subconjuntos pequeños.
        int[][] vals = new int[totalMasks][];
        int[] count = new int[totalMasks];

        // 2. Casos Base: subconjuntos de una sola carta (potencias de 2)
        for (int i = 0; i < N; i++) {
            int singleMask = 1 << i;
            dp[singleMask][val[i]] = true;
            vals[singleMask] = new int[] { val[i] };
            count[singleMask] = 1;
        }

        // 3. Transiciones en orden creciente de máscara
        for (int mask = 1; mask < totalMasks; mask++) {
            // Saltar los casos base (máscaras con un solo bit encendido)
            if ((mask & (mask - 1)) == 0) continue;

            // Arreglo temporal para recolectar los valores únicos alcanzables en `mask`
            int[] tempVals = new int[TARGET + 1];
            int c = 0;

            // Iterar sobre todas las submáscaras propias no vacías `sub` de `mask`
            for (int sub = (mask - 1) & mask; sub > 0; sub = (sub - 1) & mask) {
                int other = mask ^ sub;

                // Evitar combinaciones espejo (sub, other) vs (other, sub)
                if (sub > other) continue;

                int[] leftVals = vals[sub];
                int[] rightVals = vals[other];
                int leftCount = count[sub];
                int rightCount = count[other];

                // Combinar cada valor de `sub` con cada valor de `other`
                for (int i = 0; i < leftCount; i++) {
                    int a = leftVals[i];
                    for (int j = 0; j < rightCount; j++) {
                        int b = rightVals[j];

                        // Operación Suma: a + b
                        int sum = a + b;
                        if (sum <= TARGET && !dp[mask][sum]) {
                            dp[mask][sum] = true;
                            tempVals[c++] = sum;
                        }

                        // Operación Multiplicación: a * b
                        int prod = a * b;
                        if (prod <= TARGET && !dp[mask][prod]) {
                            dp[mask][prod] = true;
                            tempVals[c++] = prod;
                        }
                    }
                }
            }

            // Almacenar únicamente los valores alcanzables de esta máscara
            vals[mask] = tempVals;
            count[mask] = c;
        }

        // 4. Salida: verificar si 67 es alcanzable usando todas las N cartas
        int fullMask = totalMasks - 1;
        if (dp[fullMask][TARGET]) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    /**
     * Convierte el carácter de una carta en su valor numérico estándar (1 a 13).
     */
    private static int cardValue(char c) {
        if (c == 'A') return 1;
        if (c == 'T') return 10;
        if (c == 'J') return 11;
        if (c == 'Q') return 12;
        if (c == 'K') return 13;
        return c - '0'; // '2'..'9' -> 2..9
    }
}