package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problema: Boiling Vegetables
 * Enfoque: Codicioso (greedy) con cola de prioridad dividiendo siempre la pieza maxima actual.
 *
 * Planteamiento general:
 * - Tenemos N verduras con pesos iniciales w[i] y un umbral T (con 2 decimales).
 * - Buscamos el minimo numero de cortes tal que, tras dividir las verduras en piezas,
 *   la razon entre la pieza mas pequena (minPiece) y la mas grande (maxPiece) cumpla:
 *       minPiece / maxPiece > T
 *   Para evitar errores de punto flotante, sea T100 = Math.round(T * 100).
 *   La condicion estricta equivale a:
 *       100L * minPiece > (long) T100 * maxPiece
 *
 * - Si dividimos una verdura de peso w en k piezas (haciendo k - 1 cortes), repartir el peso
 *   de forma lo mas equilibrada posible produce piezas de tamano ceil(w / k) y floor(w / k):
 *       maxPieceOf(w, k) = (w + k - 1) / k
 *       minPieceOf(w, k) = w / k
 *
 * - Para reducir maxPiece lo antes posible con el menor numero de cortes, en cada paso
 *   tomamos la verdura que actualmente aporta el trozo mas grande del conjunto y aumentamos
 *   su numero de piezas de k a k + 1 (lo que equivale a realizar 1 corte adicional).
 * - Actualizamos el trozo maximo de esa verdura y el minimo global entre todas las verduras,
 *   deteniendonos en cuanto 100L * globalMin > (long) T100 * currentMax.
 *
 * Complejidad:
 * - Tiempo: O(C * (log N + N)) en el peor caso, donde C es el numero de cortes realizados
 *   (al calcular globalMin recorriendo las N verduras en cada corte).
 * - Espacio: O(N) para almacenar los pesos, numero de piezas y la cola de prioridad.
 *
 * Compatibilidad: Java 1.7 (sin lambdas, streams ni operadores de versiones superiores).
 */
public class BoilingVegetables {

    /**
     * Representa el estado actual de una verdura en la cola de prioridad
     * ordenada por su pieza maxima actual (de mayor a menor).
     */
    private static class PieceGroup {
        final int index;
        final long weight;
        final int pieces;
        final long maxPiece;

        PieceGroup(int index, long weight, int pieces, long maxPiece) {
            this.index = index;
            this.weight = weight;
            this.pieces = pieces;
            this.maxPiece = maxPiece;
        }
    }

    /**
     * Lector rapido a nivel de bytes sobre System.in, compatible con Java 1.7.
     */
    private static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) {
                    return -1;
                }
            }
            return buffer[head++];
        }

        String next() throws IOException {
            int c = read();
            while (c <= 32) {
                if (c == -1) {
                    return null;
                }
                c = read();
            }

            StringBuilder sb = new StringBuilder();
            while (c > 32) {
                sb.append((char) c);
                c = read();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            String token = next();
            if (token == null) {
                return -1;
            }
            return Integer.parseInt(token);
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner(System.in);
        String thresholdToken = scanner.next();
        if (thresholdToken == null) {
            return;
        }

        int n = scanner.nextInt();
        long[] weights = new long[n];
        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
        }

        // Convertimos el umbral decimal (con 2 decimales) a centesimas enteras
        // para comparar con aritmetica exacta de 64 bits sin imprecisiones flotantes.
        long thresholdHundredths = Math.round(Double.parseDouble(thresholdToken) * 100.0);

        int cuts = solveMinCuts(weights, thresholdHundredths);
        System.out.println(cuts);
    }

    /**
     * Calcula el numero minimo de cortes necesarios para que:
     * (100 * minPieza) > (thresholdHundredths * maxPieza).
     */
    private static int solveMinCuts(long[] weights, long thresholdHundredths) {
        int n = weights.length;
        int[] piecesCount = new int[n];

        // Cola de prioridad de maximos: prioriza el grupo con mayor pieza maxima actual.
        PriorityQueue<PieceGroup> pq = new PriorityQueue<PieceGroup>(
                Math.max(1, n),
                new Comparator<PieceGroup>() {
                    @Override
                    public int compare(PieceGroup a, PieceGroup b) {
                        if (a.maxPiece != b.maxPiece) {
                            return (a.maxPiece > b.maxPiece) ? -1 : 1;
                        }
                        if (a.index != b.index) {
                            return (a.index < b.index) ? -1 : 1;
                        }
                        return 0;
                    }
                }
        );

        // Estado inicial: cada verdura empieza en 1 pieza (0 cortes).
        for (int i = 0; i < n; i++) {
            piecesCount[i] = 1;
            pq.offer(new PieceGroup(i, weights[i], 1, weights[i]));
        }

        int totalCuts = 0;

        while (!pq.isEmpty()) {
            // El tamano minimo de cada verdura al partirla en k trozos iguales/equilibrados es w / k.
            long globalMin = computeGlobalMin(weights, piecesCount);
            PieceGroup topGroup = pq.peek();
            long currentMax = topGroup.maxPiece;

            // Condicion estricta: minPiece / maxPiece > T  <=>  100 * minPiece > T100 * maxPiece.
            if (100L * globalMin > thresholdHundredths * currentMax) {
                break;
            }

            // Cortamos una vez la verdura que tiene la pieza maxima actual: k -> k + 1.
            pq.poll();
            int idx = topGroup.index;
            int nextPieces = topGroup.pieces + 1;
            piecesCount[idx] = nextPieces;

            // Nuevo tamano maximo de esta verdura: ceil(weight / nextPieces).
            long nextMaxPiece = (weights[idx] + nextPieces - 1L) / nextPieces;
            pq.offer(new PieceGroup(idx, weights[idx], nextPieces, nextMaxPiece));

            totalCuts++;
        }

        return totalCuts;
    }

    /**
     * Calcula el peso de la pieza mas pequena en todo el conjunto tras los cortes actuales.
     * Para una verdura de peso w dividida en k trozos equitativos, su pieza minima es w / k.
     */
    private static long computeGlobalMin(long[] weights, int[] piecesCount) {
        long minPiece = Long.MAX_VALUE;
        for (int i = 0; i < weights.length; i++) {
            long pieceMin = weights[i] / piecesCount[i];
            if (pieceMin < minPiece) {
                minPiece = pieceMin;
            }
        }
        return minPiece;
    }
}