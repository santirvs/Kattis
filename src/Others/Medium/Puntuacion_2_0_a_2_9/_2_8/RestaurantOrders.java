package Others.Medium.Puntuacion_2_0_a_2_9._2_8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class RestaurantOrders {

    // Límite máximo estándar de un pedido en Kattis (30,000 SEK)
    private static final int MAX_SUMA = 30000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 1. Leer número de platos del menú (n)
        String sN = nextToken(br);
        if (sN == null) {
            return;
        }
        int n = Integer.parseInt(sN);

        // Guardamos los precios en índices 1..n para coincidir con el numerado del menú
        int[] costo = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            costo[i] = Integer.parseInt(nextToken(br));
        }

        // 2. Leer número de pedidos (m) y sus totales
        int m = Integer.parseInt(nextToken(br));
        int[] pedidos = new int[m];
        int maxPedido = 0;

        for (int j = 0; j < m; j++) {
            pedidos[j] = Integer.parseInt(nextToken(br));
            if (pedidos[j] > maxPedido) {
                maxPedido = pedidos[j];
            }
        }

        // Solo necesitamos calcular la tabla DP hasta el mayor pedido consultado
        int limite = Math.min(MAX_SUMA, maxPedido);

        /*
         * estados[x]:
         *   0 -> Imposible formar la suma x
         *   1 -> Existe UNA única combinación (multiconjunto) que suma x
         *   2 -> Existen DOS o más combinaciones que suman x (Ambiguous)
         *
         * ultimoPlato[x]:
         *   Guarda el índice (1..n) del último plato usado para formar x
         *   cuando estados[x] == 1.
         */
        int[] estados = new int[limite + 1];
        int[] ultimoPlato = new int[limite + 1];

        // Caso base: sumar 0 tiene exactamente 1 forma (no pedir ningún plato)
        estados[0] = 1;
        ultimoPlato[0] = -1;

        /*
         * Bucle exterior por plato (1..n) y bucle interior creciente por suma:
         * - Recorrer los platos afuera garantiza que cada combinación se considere
         *   como un multiconjunto sin importar el orden en que se añadan platos
         *   (evita contar "4 luego 5" y "5 luego 4" como pedidos distintos).
         * - Recorrer 'x' en sentido ascendente permite reutilizar el mismo plato
         *   múltiples veces en un mismo pedido (Unbounded Knapsack).
         */
        for (int i = 1; i <= n; i++) {
            int precio = costo[i];
            for (int x = precio; x <= limite; x++) {
                int estadoPrevio = estados[x - precio];

                if (estadoPrevio == 0) {
                    continue;
                }

                if (estadoPrevio == 2) {
                    // Si ya había múltiples formas de llegar a (x - precio),
                    // añadir este plato genera múltiples formas de llegar a x.
                    estados[x] = 2;
                } else {
                    // estadoPrevio == 1: hay exactamente 1 forma de llegar a (x - precio)
                    if (estados[x] == 0) {
                        // Primera vez que alcanzamos x: sigue siendo único
                        estados[x] = 1;
                        ultimoPlato[x] = i;
                    } else {
                        // Ya existía al menos una forma distinta de llegar a x
                        // (por ejemplo, usando platos anteriores o repetidos):
                        // ahora hay >= 2 formas -> Ambiguous.
                        estados[x] = 2;
                    }
                }
            }
        }

        // 3. Responder cada pedido a partir de la tabla DP precalculada
        StringBuilder salida = new StringBuilder();

        for (int j = 0; j < m; j++) {
            int objetivo = pedidos[j];

            if (estados[objetivo] == 0) {
                salida.append("Impossible\n");
            } else if (estados[objetivo] == 2) {
                salida.append("Ambiguous\n");
            } else {
                // estados[objetivo] == 1: reconstruimos el pedido único
                List<Integer> platosElegidos = new ArrayList<Integer>();
                int actual = objetivo;

                while (actual > 0) {
                    int plato = ultimoPlato[actual];
                    platosElegidos.add(plato);
                    actual -= costo[plato];
                }

                // El enunciado pide los números de los platos en orden ascendente
                Collections.sort(platosElegidos);

                for (int k = 0; k < platosElegidos.size(); k++) {
                    if (k > 0) {
                        salida.append(' ');
                    }
                    salida.append(platosElegidos.get(k));
                }
                salida.append('\n');
            }
        }

        System.out.print(salida.toString());
    }

    // Lector auxiliar compatible con Java 1.7 para leer tokens separados por espacios/saltos
    private static StringTokenizer st = null;

    private static String nextToken(BufferedReader br) throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String linea = br.readLine();
            if (linea == null) {
                return null;
            }
            st = new StringTokenizer(linea);
        }
        return st.nextToken();
    }
}