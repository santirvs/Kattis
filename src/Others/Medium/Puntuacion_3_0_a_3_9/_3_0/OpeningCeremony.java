package Others.Medium.Puntuacion_3_0_a_3_9._3_0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class OpeningCeremony {
    public static void main(String[] args) throws IOException {
        /*
         * PLANTEAMIENTO DEL PROBLEMA:
         * Tenemos n edificios con alturas h[0..n-1] y dos tipos de carga:
         * 1) Disparo vertical: elimina por completo 1 edificio en 1 carga.
         * 2) Disparo horizontal: reduce en 1 la altura de todos los edificios que
         *    aún tengan altura > 0 (en 1 carga).
         *
         * Observación clave:
         * Si ordenamos las alturas de menor a mayor (h[0] <= h[1] <= ... <= h[n-1])
         * y decidimos derribar verticalmente los k edificios más altos:
         * - Esos k edificios consumen exactamente k cargas verticales.
         * - Quedan (n - k) edificios más bajos, cuya altura máxima es h[n - k - 1].
         * - Para dejar a esos (n - k) edificios en altura 0 usando disparos
         *   horizontales, bastan exactamente h[n - k - 1] cargas (cada disparo
         *   horizontal baja 1 piso a todos los que sigan en pie, así que el más
         *   alto de los restantes marca el número de disparos horizontales necesarios).
         *
         * Por tanto, para un k fijo (0 <= k <= n), el coste total es:
         *     coste(k) = k + maxRestante(k)
         * Solo tenemos que probar todos los k posibles y quedarnos con el mínimo.
         */

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        // Leer n de forma segura aunque haya saltos de línea o espacios extra
        while (!st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return;
            st = new StringTokenizer(line);
        }
        int n = Integer.parseInt(st.nextToken());

        // Leer las n alturas de los edificios
        int[] h = new int[n];
        int read = 0;
        while (read < n) {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            if (st.hasMoreTokens()) {
                h[read++] = Integer.parseInt(st.nextToken());
            }
        }

        // Ordenar de menor a mayor para identificar fácilmente los k edificios más altos
        // y la altura máxima del grupo restante.
        Arrays.sort(h);

        // Caso base k = 0: no hacemos disparos verticales; eliminamos todos los
        // edificios solo con disparos horizontales, tantos como la altura máxima h[n - 1].
        int ans = (n > 0) ? h[n - 1] : 0;

        // Probamos k = 1..n disparos verticales (eliminando los k elementos finales de h)
        for (int k = 1; k <= n; k++) {
            // Los edificios eliminados verticalmente son h[n - k ... n - 1] (k edificios).
            // Quedan (n - k) edificios en h[0 ... n - k - 1].
            // Si quedan edificios (n - k > 0), su mayor altura está en h[n - k - 1];
            // si k == n, ya no quedan edificios y el coste horizontal restante es 0.
            int maxRestante = (n - k > 0) ? h[n - k - 1] : 0;

            int costeActual = k + maxRestante;
            if (costeActual < ans) {
                ans = costeActual;
            }
        }

        System.out.println(ans);
    }
}