package Others.Medium.Puntuacion_2_0_a_2_9._2_8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;
import java.util.StringTokenizer;

public class ArcticNetwork {

    /**
     * Representa una posible conexión por radio entre dos puestos 'u' y 'v'.
     * El 'peso' es la distancia euclidiana entre ambos: si el alcance D de los
     * transceptores es al menos 'peso', pueden comunicarse directamente por radio.
     */
    static class Arista implements Comparable<Arista> {
        int u, v;
        double peso;

        Arista(int u, int v, double peso) {
            this.u = u;
            this.v = v;
            this.peso = peso;
        }

        @Override
        public int compareTo(Arista otra) {
            // Ordenamos de menor a mayor distancia para aplicar Kruskal:
            // queremos encontrar el menor alcance D posible.
            return Double.compare(this.peso, otra.peso);
        }
    }

    /**
     * Estructura Union-Find (Disjoint Set Union) con compresión de caminos.
     * Permite saber rápidamente si dos puestos ya están conectados y unir
     * componentes sin formar ciclos.
     */
    static class UnionFind {
        int[] padre;

        UnionFind(int n) {
            padre = new int[n];
            // Al inicio, cada puesto es su propio componente conexo
            for (int i = 0; i < n; i++) {
                padre[i] = i;
            }
        }

        int find(int x) {
            // Compresión de caminos: conectamos directamente el nodo a su raíz
            // para que futuras consultas sean casi O(1)
            if (padre[x] != x) {
                padre[x] = find(padre[x]);
            }
            return padre[x];
        }

        boolean union(int a, int b) {
            int raizA = find(a);
            int raizB = find(b);
            // Si comparten raíz, ya pertenecen al mismo componente: añadir esta
            // arista crearía un ciclo redundante y no ayuda a conectar nada nuevo.
            if (raizA == raizB) {
                return false;
            }
            padre[raizA] = raizB;
            return true;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int casos = Integer.parseInt(nextToken(br));

        StringBuilder salida = new StringBuilder();

        for (int t = 0; t < casos; t++) {
            // s = número de canales satelitales disponibles
            // p = número total de puestos (outposts)
            int s = Integer.parseInt(nextToken(br));
            int p = Integer.parseInt(nextToken(br));

            int[] x = new int[p];
            int[] y = new int[p];

            for (int i = 0; i < p; i++) {
                x[i] = Integer.parseInt(nextToken(br));
                y[i] = Integer.parseInt(nextToken(br));
            }

            /*
             * PLANTEAMIENTO DEL PROBLEMA:
             * 1. Sin satélites (S = 0): conectar P nodos con el menor alcance máximo D
             *    equivale a construir un Árbol de Expansión Mínima (MST), que tiene P - 1
             *    aristas. La arista más larga de ese MST (la número P - 1 ordenada) es D.
             * 2. Con S satélites (S >= 1): cualquier par de nodos con canal satelital
             *    se comunica sin importar la distancia (equivale a distancia 0).
             *    Con S satélites podemos "puentear" entre sí hasta S componentes conexas
             *    (o de forma equivalente, ahorrar las S - 1 aristas más costosas del MST).
             * 3. Por tanto, en un MST de P nodos (P - 1 aristas):
             *    - Si S >= P: todos los nodos pueden tener satélite -> D = 0.00.
             *    - Si S == 0: necesitamos P - 1 aristas de radio -> tomamos la (P - 1)-ésima.
             *    - Si 1 <= S < P: ahorramos S - 1 aristas largas del MST, así que nos
             *      quedamos con las primeras (P - 1) - (S - 1) = P - S aristas más cortas.
             *      El alcance mínimo D es el peso de la arista número (P - S) al ir
             *      añadiendo aristas en orden creciente con Kruskal.
             */
            if (s >= p) {
                salida.append("0.00\n");
                continue;
            }

            // El grafo completo tiene P * (P - 1) / 2 pares de puestos distintos
            int totalAristas = p * (p - 1) / 2;
            Arista[] aristas = new Arista[totalAristas];
            int idx = 0;

            // Calculamos la distancia euclidiana entre cada par (i, j) con i < j
            for (int i = 0; i < p; i++) {
                for (int j = i + 1; j < p; j++) {
                    double dx = x[i] - x[j];
                    double dy = y[i] - y[j];
                    double dist = Math.hypot(dx, dy);
                    aristas[idx++] = new Arista(i, j, dist);
                }
            }

            // Ordenamos todas las aristas de menor a mayor distancia
            Arrays.sort(aristas);

            UnionFind uf = new UnionFind(p);

            // Cantidad de aristas del MST que realmente necesitamos activar por radio
            int aristasNecesarias = (s == 0) ? (p - 1) : (p - s);
            int aristasUsadas = 0;
            double respuesta = 0.0;

            // Recorremos las aristas de menor a mayor peso (algoritmo de Kruskal)
            for (int i = 0; i < totalAristas; i++) {
                Arista actual = aristas[i];

                // Solo contamos aristas que unen dos componentes distintas
                if (uf.union(actual.u, actual.v)) {
                    aristasUsadas++;

                    // Al incorporar la arista número 'aristasNecesarias', todas las
                    // componentes restantes podrán unirse usando los satélites.
                    // Su peso es el menor D suficiente para todo el sistema.
                    if (aristasUsadas == aristasNecesarias) {
                        respuesta = actual.peso;
                        break;
                    }
                }
            }

            // Locale.US garantiza el separador decimal '.' en todos los entornos
            salida.append(String.format(Locale.US, "%.2f\n", respuesta));
        }

        System.out.print(salida.toString());
    }

    // Lector de tokens independiente de saltos de línea o espacios múltiples
    static StringTokenizer bufferTokens = null;

    static String nextToken(BufferedReader br) throws IOException {
        while (bufferTokens == null || !bufferTokens.hasMoreTokens()) {
            String linea = br.readLine();
            if (linea == null) {
                return null;
            }
            bufferTokens = new StringTokenizer(linea);
        }
        return bufferTokens.nextToken();
    }
}