package Others.Easy.Puntuacion_1_1_a_1_9._1_9;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Problema: Building Highways.
 *
 * Planteamiento general:
 * - El grafo es completo de N nodos donde el peso de la arista (i, j) es a[i] + a[j].
 * - Para N <= 1 no se necesitan carreteras (coste 0).
 * - Para N >= 2, el arbol generador minimo (MST) conecta la ciudad con menor
 *   nivel a_min con todas las demas N - 1 ciudades.
 * - Coste total:
 *     sum_{i != minIdx} (a_min + a[i]) = (N - 2) * a_min + sum(a[i]).
 *
 * Riesgos y casos borde:
 * - Se usa long para evitar desbordamientos en la suma total y en (N - 2) * a_min.
 * - La solucion es O(N) en tiempo y O(1) en espacio auxiliar, evitando
 *   construir O(N^2) aristas para Kruskal o Prim denso.
 *
 * Complejidad:
 * - Tiempo: O(N).
 * - Espacio: O(1) adicional.
 */
public class BuildingHighways {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        // Fase 1: Lectura de N.
        int n = Integer.parseInt(st.nextToken());
        if (n <= 1) {
            System.out.println(0);
            return;
        }

        // Fase 2: Recorrido en una pasada para calcular suma y minimo.
        // Invariante: tras procesar i elementos, sum es la suma acumulada y
        // minVal es el menor nivel observado hasta el momento.
        long sum = 0L;
        long minVal = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            long val = Long.parseLong(st.nextToken());
            sum += val;
            if (val < minVal) {
                minVal = val;
            }
        }

        // Fase 3: Formula cerrada del MST para pesos aditivos a[i] + a[j].
        long answer = (n - 2L) * minVal + sum;

        // Fase 4: Salida.
        System.out.println(answer);
    }

    /**
     * Obtiene el siguiente token ignorando lineas vacias (compatible con Java 1.7).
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