package Others.Medium.Puntuacion_3_0_a_3_9._3_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class CookieSelection {

    // Mitad inferior: max-heap para acceder en O(1) al mayor de los elementos pequeños.
    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());

    // Mitad superior: min-heap para acceder en O(1) al menor de los elementos grandes.
    // Su cima (peek) es siempre la galleta que se envía cuando llega '#'.
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    /**
     * Inserta una nueva galleta de diámetro 'x' manteniendo el invariante:
     * 1) Todos los elementos en 'lower' son <= todos los elementos en 'upper'.
     * 2) upper.size() - lower.size() pertenece a {0, 1}.
     */
    public void addCookie(int x) {
        // Si 'upper' está vacío o x es mayor/igual que el mínimo de 'upper',
        // x pertenece a la mitad superior; en caso contrario, a la inferior.
        if (upper.isEmpty() || x >= upper.peek()) {
            upper.offer(x);
        } else {
            lower.offer(x);
        }
        rebalance();
    }

    /**
     * Extrae y devuelve el diámetro de la galleta solicitada por '#':
     * - Si N es impar, corresponde a la posición (N + 1) / 2 (1-indexed),
     *   que coincide con upper.peek() cuando upper tiene tamaño (N + 1) / 2.
     * - Si N es par, la mediana está entre N/2 y N/2 + 1; el menor mayor que
     *   la mediana es N/2 + 1, que coincide con upper.peek() cuando ambos
     *   montículos tienen tamaño N / 2.
     */
    public int selectCookie() {
        int chosen = upper.poll();
        // Tras sacar de 'upper', 'lower' podría tener un elemento más que 'upper'.
        rebalance();
        return chosen;
    }

    /**
     * Restaura el invariante de tamaños:
     * - 'upper' puede tener como máximo 1 elemento más que 'lower'.
     * - 'lower' nunca puede tener más elementos que 'upper'.
     */
    private void rebalance() {
        if (upper.size() > lower.size() + 1) {
            lower.offer(upper.poll());
        } else if (lower.size() > upper.size()) {
            upper.offer(lower.poll());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        CookieSelection selector = new CookieSelection();

        String line;
        while ((line = br.readLine()) != null) {
            StringTokenizer st = new StringTokenizer(line);
            while (st.hasMoreTokens()) {
                String token = st.nextToken();
                if ("#".equals(token)) {
                    out.append(selector.selectCookie()).append('\n');
                } else {
                    int diameter = Integer.parseInt(token);
                    selector.addCookie(diameter);
                }
            }
        }

        System.out.print(out.toString());
    }
}