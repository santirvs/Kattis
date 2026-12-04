package Others.Trivial.Puntuacion_1_1_a_1_5._1_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Problema: Mountainpeeker (Open Kattis)
 * Lenguaje: Java 1.7
 *
 * PLANTEAMIENTO Y ESTRATEGIA:
 * 1. Joel se encuentra en el punto (0, h). Cualquier pico (x, y) tiene x != 0, por lo que
 *    las montañas se dividen en dos mitades totalmente independientes:
 *    - Lado derecho (x > 0)
 *    - Lado izquierdo (x < 0)
 *
 * 2. Si reflejamos el lado izquierdo respecto al eje vertical (tomando |x|), ambos lados
 *    se resuelven exactamente con la misma lógica: barrer los picos desde el más cercano
 *    al más lejano (ordenando por distancia horizontal |x| ascendente).
 *
 * 3. Un pico es visible si y solo si la pendiente de la recta que va desde Joel (0, h)
 *    hasta dicho pico es ESTRICTAMENTE MAYOR que la pendiente máxima de todos los picos
 *    anteriores en ese mismo lado.
 *    Nota: Los enunciados aclaran que si un pico está exactamente sobre la línea de visión
 *    de otro (pendientes iguales), el más lejano NO es visible.
 *
 * 4. ARITMÉTICA ENTERA (EVITAR PRECISION FLOATING-POINT):
 *    La pendiente de un pico con distancia dx = |x| y diferencia de altura dy = y - h es:
 *        m = dy / dx
 *    Para comparar si m_actual > m_maxima sin usar números decimales (double):
 *        (dy_actual / dx_actual) > (dy_max / dx_max)
 *    Como dx_actual > 0 y dx_max > 0, multiplicamos en cruz sin alterar la desigualdad:
 *        dy_actual * dx_max > dy_max * dx_actual
 *    Usamos 'long' (64 bits) porque los productos pueden superar el límite de 'int' (2^31 - 1).
 *
 * COMPLEJIDAD:
 * - Tiempo: O(N log N) debido al ordenamiento de los picos de cada lado.
 * - Espacio: O(N) para almacenar las coordenadas en arreglos primitivos.
 */
public class MountainPeeker {

    /**
     * Clase auxiliar para representar una montaña en un lado específico (izquierdo o derecho).
     * Implementa Comparable para ordenar de menor a mayor distancia horizontal respecto a Joel.
     */
    static class Peak implements Comparable<Peak> {
        long dx; // Distancia horizontal absoluta a Joel: |x| (siempre > 0)
        long dy; // Altura relativa respecto a Joel: y - h (puede ser negativa, cero o positiva)

        public Peak(long dx, long dy) {
            this.dx = dx;
            this.dy = dy;
        }

        @Override
        public int compareTo(Peak other) {
            // Orden ascendente por distancia horizontal |x|
            // Garantizado por el enunciado que no hay dos picos con el mismo x
            if (this.dx < other.dx) return -1;
            if (this.dx > other.dx) return 1;
            return 0;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner sc = new FastScanner(System.in);

        // Lectura del número de montañas
        String firstToken = sc.next();
        if (firstToken == null) return;
        int n = Integer.parseInt(firstToken);

        // Altura de la montaña donde está Joel
        long h = sc.nextLong();

        // Arreglos temporales para almacenar todas las montañas antes de separarlas
        Peak[] tempLeft = new Peak[n];
        Peak[] tempRight = new Peak[n];
        int leftCount = 0;
        int rightCount = 0;

        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();
            long y = sc.nextLong();

            if (x < 0) {
                // Lado izquierdo: guardamos la distancia positiva (-x) y altura relativa (y - h)
                tempLeft[leftCount++] = new Peak(-x, y - h);
            } else {
                // Lado derecho: distancia (x) y altura relativa (y - h)
                tempRight[rightCount++] = new Peak(x, y - h);
            }
        }

        // Creamos arreglos ajustados al tamaño exacto de cada lado para usar Arrays.sort
        Peak[] leftPeaks = Arrays.copyOf(tempLeft, leftCount);
        Peak[] rightPeaks = Arrays.copyOf(tempRight, rightCount);

        // Sumamos las montañas visibles de cada lado de manera independiente
        int totalVisible = countVisible(leftPeaks) + countVisible(rightPeaks);

        System.out.println(totalVisible);
    }

    /**
     * Cuenta cuántos picos son visibles en un único lado (izquierdo o derecho).
     */
    private static int countVisible(Peak[] peaks) {
        if (peaks.length == 0) {
            return 0;
        }

        // 1. Ordenamos los picos del más cercano al más lejano a Joel
        Arrays.sort(peaks);

        // 2. El pico más cercano siempre es visible porque no tiene ninguno delante
        int visible = 1;
        long maxDy = peaks[0].dy;
        long maxDx = peaks[0].dx;

        // 3. Evaluamos el resto de picos en orden de distancia creciente
        for (int i = 1; i < peaks.length; i++) {
            long currDy = peaks[i].dy;
            long currDx = peaks[i].dx;

            // Comprobamos si la pendiente actual es estrictamente mayor que la máxima vista:
            // currDy / currDx > maxDy / maxDx  <==>  currDy * maxDx > maxDy * currDx
            if (currDy * maxDx > maxDy * currDx) {
                visible++;
                maxDy = currDy;
                maxDx = currDx;
            }
        }

        return visible;
    }

    /**
     * Lector rápido de entrada estándar optimizado para programación competitiva.
     */
    static class FastScanner {
        private final BufferedReader br;
        private StringTokenizer st;

        public FastScanner(InputStream is) {
            br = new BufferedReader(new InputStreamReader(is));
        }

        public String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        public long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }
}