package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Problema: A Feast For Cats
 *
 * PLANTEAMIENTO GENERAL:
 * 1. Modelado como grafo completo no dirigido:
 *    - Cada gato es un nodo (de 0 a C - 1).
 *    - El gato 0 comparte ubicación con la nevera, por lo que empezamos ahí.
 *    - La distancia d entre dos gatos i y j es el peso de la arista (i, j).
 *
 * 2. ¿Por qué el derrame mínimo es el peso del Árbol Recubridor Mínimo (MST)?
 *    - Necesitamos visitar todos los C gatos partiendo desde el gato 0.
 *    - Cualquier subgrafo que conecte todos los nodos sin ciclos es un árbol
 *      recubridor de C - 1 aristas.
 *    - Al caminar por una arista de longitud d metros derramamos d mililitros.
 *    - ¿Qué pasa al regresar (backtracking) por una rama ya visitada?
 *      El enunciado permite dejar leche de sobra en el plato de un gato y
 *      recogerla al volver, ya que los gatos no beben hasta que terminamos.
 *      Por tanto, si volvemos hacia atrás con las manos vacías, NO derramamos
 *      nada en el viaje de vuelta: cada arista del árbol se paga UNA sola vez.
 *    - Minimizar el derrame total equivale entonces a encontrar el árbol que
 *      conecta todos los gatos con suma mínima de aristas (el MST).
 *
 * 3. Consumo total de leche:
 *    - Leche bebida: cada uno de los C gatos necesita al menos 1 ml -> C ml.
 *    - Leche derramada: 1 ml por cada metro de las aristas del MST -> pesoMST ml.
 *    - Total necesario = C + pesoMST.
 *    - Si milkAvailable >= C + pesoMST -> "yes", en caso contrario -> "no".
 */
public class AFeastForCats {

    public static void main(String[] args) throws IOException {
        // Lectura rápida: el número de aristas por caso es C*(C-1)/2,
        // lo que puede ser grande si C llega a ~2000 (casi 2 millones de líneas).
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String firstLine = nextNonEmptyLine(br);
        if (firstLine == null) {
            return;
        }
        int testCases = Integer.parseInt(firstLine.trim());

        // Acumulamos todas las respuestas para imprimir una sola vez al final.
        StringBuilder out = new StringBuilder();

        for (int t = 0; t < testCases; t++) {
            st = nextTokenLine(br, st);
            long milkAvailable = Long.parseLong(st.nextToken()); // M: leche en la nevera
            int numCats = Integer.parseInt(st.nextToken());      // C: cantidad de gatos

            // Matriz de adyacencia: al ser un grafo denso (se dan todos los pares
            // de gatos), una matriz O(C^2) es más rápida y compacta que listas.
            int[][] dist = new int[numCats][numCats];
            for (int i = 0; i < numCats; i++) {
                Arrays.fill(dist[i], Integer.MAX_VALUE);
                dist[i][i] = 0;
            }

            // Leemos las C * (C - 1) / 2 combinaciones únicas de pares de gatos.
            long totalPairs = (long) numCats * (numCats - 1) / 2;
            for (long e = 0; e < totalPairs; e++) {
                st = nextTokenLine(br, st);
                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                int d = Integer.parseInt(st.nextToken());

                // El grafo es no dirigido: la distancia de u a v es igual de v a u.
                if (d < dist[u][v]) {
                    dist[u][v] = d;
                    dist[v][u] = d;
                }
            }

            // Calculamos la suma de distancias del Árbol Recubridor Mínimo (MST).
            long mstWeight = primMstWeight(dist, numCats);

            // Leche mínima total = 1 ml por cada gato + 1 ml por cada metro del MST.
            long milkNeeded = (long) numCats + mstWeight;

            // Comprobamos si la leche de la nevera cubre el consumo y el derrame.
            out.append(milkAvailable >= milkNeeded ? "yes\n" : "no\n");
        }

        System.out.print(out.toString());
    }

    /**
     * Algoritmo de Prim en versión O(C^2) (sin PriorityQueue).
     *
     * Por qué Prim O(C^2) es ideal aquí:
     * - El grafo es completo (tiene ~C^2 / 2 aristas).
     * - Prim con cola de prioridad tardaría O(C^2 log C) y crearía millones de
     *   objetos en memoria; la versión con arreglos lineales tarda O(C^2) puro
     *   y consume memoria mínima.
     *
     * @param dist Matriz de distancias entre gatos.
     * @param n    Número total de gatos (C).
     * @return     Peso total del Árbol Recubridor Mínimo.
     */
    private static long primMstWeight(int[][] dist, int n) {
        // minEdge[i] guarda la distancia mínima conocida para conectar el gato i
        // con cualquier gato que ya forme parte del árbol construido hasta ahora.
        int[] minEdge = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(minEdge, Integer.MAX_VALUE);

        // Empezamos desde el gato 0 (ubicación de la nevera) con costo de conexión 0.
        minEdge[0] = 0;

        long mstWeight = 0;

        // En cada una de las n iteraciones añadimos exactamente un gato al árbol.
        for (int iter = 0; iter < n; iter++) {
            int u = -1;
            int bestWeight = Integer.MAX_VALUE;

            // Paso 1: Elegir el gato no visitado más cercano al árbol actual.
            for (int i = 0; i < n; i++) {
                if (!visited[i] && minEdge[i] < bestWeight) {
                    bestWeight = minEdge[i];
                    u = i;
                }
            }

            // Seguridad por si el grafo no fuera conexo (aunque aquí siempre lo es).
            if (u == -1) {
                break;
            }

            // Paso 2: Incorporar el gato 'u' al MST y sumar su arista de conexión.
            visited[u] = true;
            mstWeight += bestWeight;

            // Paso 3: Relajar/actualizar distancias hacia los gatos aún no visitados
            // usando el recién añadido gato 'u' como posible nuevo puente más corto.
            for (int v = 0; v < n; v++) {
                if (!visited[v] && dist[u][v] < minEdge[v]) {
                    minEdge[v] = dist[u][v];
                }
            }
        }

        return mstWeight;
    }

    /**
     * Avanza hasta encontrar la primera línea no vacía de la entrada.
     */
    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                return line;
            }
        }
        return null;
    }

    /**
     * Devuelve un StringTokenizer con tokens disponibles, leyendo nuevas líneas
     * si es necesario (soporta entradas con saltos de línea irregulares).
     */
    private static StringTokenizer nextTokenLine(BufferedReader br, StringTokenizer current) throws IOException {
        while (current == null || !current.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return new StringTokenizer("");
            }
            current = new StringTokenizer(line);
        }
        return current;
    }
}