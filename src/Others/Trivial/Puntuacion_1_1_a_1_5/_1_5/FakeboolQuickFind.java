package Others.Trivial.Puntuacion_1_1_a_1_5._1_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Problema: Fakebool Quick-Find
 * Lenguaje: Java 1.7
 *
 * PLANTEAMIENTO Y ESTRATEGIA:
 * 1. Cada cuenta tiene un ID entero de 0 a N - 1, donde un valor menor indica una
 *    cuenta más antigua. El grupo de cuentas de una misma persona queda representado
 *    por el ID más pequeño de ese componente conexo.
 *
 * 2. Estructura Quick-Find:
 *    - Se mantiene un arreglo `id` de longitud N donde `id[i]` guarda directamente el
 *      identificador del representante actual del componente al que pertenece `i`.
 *    - Inicialmente `id[i] = i` para todo 0 <= i < N.
 *
 * 3. Unión conservando el ID menor:
 *    - Dada una pareja (a, b), obtenemos sus representantes actuales:
 *        repA = id[a]
 *        repB = id[b]
 *    - Si repA != repB, definimos:
 *        smaller = Math.min(repA, repB)
 *        larger  = Math.max(repA, repB)
 *    - Recorremos `id` de 0 a N - 1 y cambiamos cualquier entrada igual a `larger`
 *      por `smaller`. Así garantizamos que todos los elementos unidos compartan el
 *      mismo ID y que ese ID sea siempre el menor del conjunto.
 *
 * 4. Salida:
 *    - Al terminar las M uniones, el arreglo `id` ya contiene para cada posición i
 *      el ID de la cuenta original correspondiente.
 *
 * COMPLEJIDAD:
 * - Tiempo: O(N * M) en el peor caso, ya que cada una de las M operaciones union
 *   recorre el arreglo de tamaño N.
 * - Espacio: O(N) para el arreglo `id`.
 */
public class FakeboolQuickFind {

    public static void main(String[] args) throws IOException {
        FastScanner sc = new FastScanner(System.in);

        String firstToken = sc.next();
        if (firstToken == null) {
            return;
        }

        int n = Integer.parseInt(firstToken);
        int m = sc.nextInt();

        // Inicialización de Quick-Find: cada cuenta es su propio representante inicial
        int[] id = new int[n];
        for (int i = 0; i < n; i++) {
            id[i] = i;
        }

        // Procesar cada par de cuentas pertenecientes a la misma persona
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            unionQuickFind(id, a, b);
        }

        // Construir la salida con StringBuilder para evitar múltiples llamadas a println
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(id[i]);
        }

        System.out.println(sb.toString());
    }

    /**
     * Une los componentes de `a` y `b` usando Quick-Find, conservando siempre
     * el identificador menor como representante del componente resultante.
     */
    private static void unionQuickFind(int[] id, int a, int b) {
        int repA = id[a];
        int repB = id[b];

        // Si ya comparten el mismo representante, no hay nada que actualizar
        if (repA == repB) {
            return;
        }

        int smaller = repA < repB ? repA : repB;
        int larger = repA > repB ? repA : repB;

        // En Quick-Find, actualizar todo el arreglo toma O(N) pero deja `id[x]`
        // listo en O(1) para cualquier consulta posterior
        for (int i = 0; i < id.length; i++) {
            if (id[i] == larger) {
                id[i] = smaller;
            }
        }
    }

    /**
     * Lector rápido de entrada estándar compatible con Java 1.7.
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
                if (line == null) {
                    return null;
                }
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        public int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}