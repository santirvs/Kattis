package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.StringTokenizer;

/**
 * Solución para "Secret Santa".
 *
 * Estrategia matemática:
 * Buscamos la probabilidad de que, en una permutación aleatoria uniforme de N
 * elementos, al menos un elemento quede en su posición original (punto fijo).
 *
 * 1. Evento complementario (desarreglos / derangements):
 *    P(al menos 1 punto fijo) = 1 - P(ningún punto fijo)
 *
 *    El número de permutaciones sin puntos fijos (D_N) por Inclusión-Exclusión es:
 *      D_N = N! * sum_{k=0}^{N} (-1)^k / k!
 *
 *    Dividiendo entre el total de permutaciones N!:
 *      P(ningún punto fijo) = sum_{k=0}^{N} (-1)^k / k!
 *
 * 2. Serie para la probabilidad buscada:
 *    P(N) = 1 - sum_{k=0}^{N} (-1)^k / k!
 *         = sum_{k=1}^{N} (-1)^(k-1) / k!
 *         = 1/1! - 1/2! + 1/3! - 1/4! + ... + (-1)^(N-1) / N!
 *
 * 3. Límite de convergencia y precisión IEEE 754 (double):
 *    Como lim_{N->inf} sum_{k=0}^{N} (-1)^k / k! = 1/e, se cumple:
 *      lim_{N->inf} P(N) = 1 - 1/e ≈ 0.6321205588285577
 *
 *    En una serie alternada decreciente en módulo, el error absoluto al truncar
 *    en el término k es menor o igual que el módulo del siguiente término:
 *      |error| <= 1 / (k + 1)!
 *
 *    Para k = 20, 1 / 21! ≈ 1.957e-20, que es menor que el épsilon de máquina
 *    de un double (~2.22e-16). Además, 21! desbordaría un tipo long de 64 bits
 *    si calculáramos factoriales enteros, pero actualizando el término en punto
 *    flotante como:
 *      term = -term / k   (comenzando con term = 1.0 para k = 1)
 *    evitamos factoriales, desbordamientos y bucles largos para N grandes.
 *
 * Complejidad:
 * - Tiempo: O(1) — como máximo 20 iteraciones independientemente de N.
 * - Espacio: O(1).
 */
public class SecretSanta {

    // A partir de k = 20, el residuo 1/21! está por debajo de la resolución
    // útil de un double estándar (53 bits de mantisa).
    private static final int MAX_TERMS = 20;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String token = nextToken(br, st);
        if (token == null) {
            return;
        }

        // Usamos long para soportar valores grandes de N (por ejemplo, hasta 10^12 o más).
        long n = Long.parseLong(token);
        double probability = computeSelfGiftProbability(n);

        // Se usa Locale.US para garantizar el punto decimal '.' independientemente
        // de la configuración regional del sistema.
        System.out.printf(Locale.US, "%.8f%n", probability);
    }

    /**
     * Lee el siguiente token no vacío de la entrada estándar usando
     * BufferedReader y StringTokenizer.
     */
    private static String nextToken(BufferedReader br, StringTokenizer st) throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    /**
     * Calcula la probabilidad de que al menos una persona reciba su propio nombre
     * para N participantes.
     */
    private static double computeSelfGiftProbability(long n) {
        if (n <= 0) {
            return 0.0;
        }

        int limit = (n < MAX_TERMS) ? (int) n : MAX_TERMS;

        double sum = 0.0;
        // Para k = 1, el término es (-1)^(1-1) / 1! = +1.0.
        double term = 1.0;

        for (int k = 1; k <= limit; k++) {
            sum += term;
            // Siguiente término: (-1)^k / (k+1)! = term * (-1) / (k + 1).
            term = -term / (k + 1);
        }

        return sum;
    }
}