package Others.Easy.Puntuacion_2_0_a_2_9._2_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AnIndustrialSpy {

    // Cota superior: con hasta 7 dígitos, el mayor número posible es 9,999,999 (< 10^7)
    private static final int MAX_VAL = 10_000_000;
    private static final boolean[] isPrime = new boolean[MAX_VAL];

    /**
     * Precalcula la primalidad de todos los enteros en [0, MAX_VAL)
     * mediante la Criba de Eratóstenes una sola vez al inicio.
     */
    private static void buildSieve() {
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int p = 2; (long) p * p < MAX_VAL; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple < MAX_VAL; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }
    }

    /**
     * Explora todas las permutaciones de subconjuntos no vacíos de 'digits'
     * acumulando el valor entero en 'current'.
     */
    private static void backtrack(
            char[] digits,
            boolean[] used,
            int current,
            boolean hasDigit,
            Set<Integer> foundPrimes
    ) {
        // Si ya se ha tomado al menos un dígito, comprobamos si 'current' es primo.
        // Los ceros iniciales no afectan el valor numérico (ej. "011" -> 11).
        if (hasDigit && current < MAX_VAL && isPrime[current]) {
            foundPrimes.add(current);
        }

        for (int i = 0; i < digits.length; i++) {
            if (used[i]) {
                continue;
            }

            // Poda de duplicados en el mismo nivel:
            // Si 'digits' está ordenado y el dígito actual es igual al anterior,
            // solo permitimos usarlo si el anterior ya fue usado en esta rama.
            if (i > 0 && digits[i] == digits[i - 1] && !used[i - 1]) {
                continue;
            }

            used[i] = true;
            int nextValue = current * 10 + (digits[i] - '0');
            backtrack(digits, used, nextValue, true, foundPrimes);
            used[i] = false;
        }
    }

    /**
     * Calcula cuántos números primos distintos pueden formarse con los dígitos de 's'.
     */
    private static int countDistinctPrimes(String s) {
        char[] digits = s.trim().toCharArray();
        // Ordenar permite aplicar la poda limpia de dígitos repetidos
        Arrays.sort(digits);

        boolean[] used = new boolean[digits.length];
        Set<Integer> foundPrimes = new HashSet<Integer>();

        backtrack(digits, used, 0, false, foundPrimes);
        return foundPrimes.size();
    }

    public static void main(String[] args) throws IOException {
        buildSieve();

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = reader.readLine();
        if (firstLine == null || firstLine.trim().length() == 0) {
            return;
        }

        int testCases = Integer.parseInt(firstLine.trim());
        StringBuilder output = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            String line = reader.readLine();
            if (line != null) {
                output.append(countDistinctPrimes(line)).append('\n');
            }
        }

        System.out.print(output.toString());
    }
}