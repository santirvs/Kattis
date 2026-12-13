package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DivisorCounts {

    public static void main(String[] args) throws IOException {
        // 1. Lectura rápida de entrada en Java 1.7:
        // Evitamos Scanner porque su análisis con expresiones regulares añade sobrecarga
        // cuando hay muchos datos o múltiples casos en otros jueces.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = readNextTokenLine(br);
        if (line == null) {
            return;
        }

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());

        // Caso borde: si n <= 0, no hay enteros positivos en [1, n].
        if (n <= 0) {
            return;
        }

        // 2. Planteamiento del arreglo de conteo:
        // divCount[x] almacenará la cantidad de divisores positivos de x (para 1 <= x <= n).
        // Usamos un arreglo primitivo int[] (no Integer[]) para evitar autoboxing
        // y mantener el uso de memoria bajo (aprox. 4 bytes * (n + 1)).
        int[] divCount = new int[n + 1];

        // 3. Conteo por múltiplos (criba armónica):
        // En lugar de buscar los divisores de cada número x (lo que tomaría O(sqrt(x))
        // por número), recorremos cada posible divisor d desde 1 hasta n y sumamos 1
        // a todos sus múltiplos m = d, 2d, 3d, ..., <= n.
        //
        // ¿Por qué es rápido?
        // El número total de iteraciones del bucle interno es:
        // floor(n/1) + floor(n/2) + ... + floor(n/n) = O(n log n).
        for (int d = 1; d <= n; d++) {
            // Cuidado con desbordamiento si d es grande: usamos long o avanzamos con m += d
            // sabiendo que d <= n (si n es cercano a Integer.MAX_VALUE no cabría en memoria).
            for (int m = d; m <= n; m += d) {
                divCount[m]++;
            }
        }

        // 4. Salida rápida por bloques:
        // Hacer System.out.println() millones de veces puede ser lento.
        // Acumulamos las líneas en un StringBuilder y las volcamos en bloques
        // para no disparar el consumo de memoria si n es muy grande.
        StringBuilder sb = new StringBuilder();
        final int FLUSH_THRESHOLD = 100000;

        for (int x = 1; x <= n; x++) {
            sb.append(divCount[x]).append('\n');

            if (x % FLUSH_THRESHOLD == 0) {
                System.out.print(sb.toString());
                sb.setLength(0);
            }
        }

        // Imprimir las líneas restantes que no completaron el último bloque.
        if (sb.length() > 0) {
            System.out.print(sb.toString());
        }
    }

    /**
     * Lee líneas de la entrada ignorando posibles líneas vacías o espacios extra.
     */
    private static String readNextTokenLine(BufferedReader br) throws IOException {
        String s;
        while ((s = br.readLine()) != null) {
            if (!s.trim().isEmpty()) {
                return s;
            }
        }
        return null;
    }
}