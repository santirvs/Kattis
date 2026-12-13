package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;
import java.util.StringTokenizer;

/**
 * PROBLEMA: Board Wrapping
 * Límite: 1 s | 1024 MB | Compatible con Java 1.7
 *
 * PLANTEAMIENTO GENERAL:
 * ----------------------
 * Dado un conjunto de 'n' tablas rectangulares disjuntas en el plano 2D, cada
 * una definida por su centro (xc, yc), ancho 'w', alto 'h' y ángulo de rotación
 * 'phi' en grados (positivo en sentido horario respecto al eje y), debemos
 * calcular el porcentaje del área del molde ocupada por las tablas:
 *
 *   Porcentaje = (Área_total_tablas / Área_envolvente_convexa_esquinas) * 100
 *
 * 1) ROTACIÓN EN SENTIDO HORARIO Y 4 ESQUINAS DE CADA TABLA:
 *    - Convertimos phi a radianes: theta = phi * (PI / 180).
 *    - Con theta = 0, el semieje de altura apunta en (0, h/2) y el de ancho
 *      en (w/2, 0).
 *    - Rotar un vector (ux, uy) un ángulo theta en SENTIDO HORARIO aplica:
 *        ux' =  ux * cos(theta) + uy * sin(theta)
 *        uy' = -ux * sin(theta) + uy * cos(theta)
 *    - Así obtenemos:
 *        * Vector de semi-altura: hx = (h / 2) * sin(theta), hy = (h / 2) * cos(theta)
 *        * Vector de semi-ancho:  wx = (w / 2) * cos(theta), wy = -(w / 2) * sin(theta)
 *    - Las 4 esquinas son (xc, yc) +- v_h +- v_w (4 * n puntos en total).
 *
 * 2) ÁREA DE LAS TABLAS:
 *    - Como las tablas no se intersecan, su área combinada es la suma de w * h.
 *
 * 3) ÁREA DEL MOLDE (ENVOLVENTE CONVEXA + SHOELACE):
 *    - El marco rodea ajustadamente las esquinas de las tablas, por lo que su
 *      área es el área del polígono convexo mínimo que encierra los 4 * n puntos.
 *    - Construimos la envolvente convexa con el algoritmo de Andrew (Monotone
 *      Chain) en O(m log m) con m = 4 * n.
 *    - Calculamos el área del polígono con la fórmula del cordón (shoelace):
 *        Area = 0.5 * | sum_{i=0}^{k-1} (x_i * y_{i+1} - x_{i+1} * y_i) |
 *
 * COMPLEJIDAD:
 * ------------
 * - Tiempo: O(n log n) por caso de prueba al ordenar los 4 * n vértices.
 * - Memoria: O(n) en arreglos de puntos y coordenadas (pocos megabytes).
 */
public class BoardWrapping {

    private static final double EPS = 1e-12;

    private static class Point implements Comparable<Point> {
        final double x;
        final double y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int compareTo(Point other) {
            if (Math.abs(this.x - other.x) > EPS) {
                return Double.compare(this.x, other.x);
            }
            if (Math.abs(this.y - other.y) > EPS) {
                return Double.compare(this.y, other.y);
            }
            return 0;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner(System.in);
        String tcToken = scanner.next();
        if (tcToken == null) {
            return;
        }

        int testCases = Integer.parseInt(tcToken);
        StringBuilder output = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            String nToken = scanner.next();
            if (nToken == null) {
                break;
            }
            int n = Integer.parseInt(nToken);

            double boardsArea = 0.0;
            Point[] points = new Point[4 * n];
            int pIdx = 0;

            for (int i = 0; i < n; i++) {
                double xc = Double.parseDouble(scanner.next());
                double yc = Double.parseDouble(scanner.next());
                double w = Double.parseDouble(scanner.next());
                double h = Double.parseDouble(scanner.next());
                double phiDeg = Double.parseDouble(scanner.next());

                // Área individual de la tabla (las tablas no se solapan).
                boardsArea += w * h;

                // Rotación positiva en sentido horario en radianes.
                double theta = Math.toRadians(phiDeg);
                double sinT = Math.sin(theta);
                double cosT = Math.cos(theta);

                // Vector de semi-altura rotado en sentido horario desde (0, h/2).
                double hx = 0.5 * h * sinT;
                double hy = 0.5 * h * cosT;

                // Vector de semi-ancho rotado en sentido horario desde (w/2, 0).
                double wx = 0.5 * w * cosT;
                double wy = -0.5 * w * sinT;

                // Generar las 4 esquinas: centro +- v_h +- v_w.
                points[pIdx++] = new Point(xc + hx + wx, yc + hy + wy);
                points[pIdx++] = new Point(xc + hx - wx, yc + hy - wy);
                points[pIdx++] = new Point(xc - hx + wx, yc - hy + wy);
                points[pIdx++] = new Point(xc - hx - wx, yc - hy - wy);
            }

            Point[] hull = convexHull(points, pIdx);
            double mouldArea = polygonArea(hull);

            double percentage = (mouldArea > EPS) ? (boardsArea / mouldArea) * 100.0 : 0.0;
            output.append(String.format(Locale.US, "%.1f %%%n", percentage));
        }

        System.out.print(output.toString());
    }

    /**
     * Producto cruzado (OA x OB) para tres puntos O, A y B.
     * > 0: giro antihorario (izquierda)
     * < 0: giro horario (derecha)
     * = 0: colineales
     */
    private static double cross(Point o, Point a, Point b) {
        return (a.x - o.x) * (b.y - o.y) - (a.y - o.y) * (b.x - o.x);
    }

    /**
     * Algoritmo de Andrew (Monotone Chain) para construir la envolvente convexa
     * en orden antihorario sin vértices redundantes en los bordes rectos.
     */
    private static Point[] convexHull(Point[] pts, int count) {
        if (count == 0) {
            return new Point[0];
        }
        Arrays.sort(pts, 0, count);

        Point[] hull = new Point[2 * count];
        int k = 0;

        // Parte inferior de la envolvente (de izquierda a derecha).
        for (int i = 0; i < count; i++) {
            while (k >= 2 && cross(hull[k - 2], hull[k - 1], pts[i]) <= EPS) {
                k--;
            }
            hull[k++] = pts[i];
        }

        // Parte superior de la envolvente (de derecha a izquierda).
        int lowerSize = k;
        for (int i = count - 2; i >= 0; i--) {
            while (k > lowerSize && cross(hull[k - 2], hull[k - 1], pts[i]) <= EPS) {
                k--;
            }
            hull[k++] = pts[i];
        }

        // El último punto repite el primero; si k > 1 lo omitimos.
        int hullSize = (k > 1) ? k - 1 : k;
        return Arrays.copyOf(hull, hullSize);
    }

    /**
     * Calcula el área de un polígono simple (en particular, convexo) mediante
     * la fórmula del cordón (Shoelace formula).
     */
    private static double polygonArea(Point[] poly) {
        int m = poly.length;
        if (m < 3) {
            return 0.0;
        }
        double twiceArea = 0.0;
        for (int i = 0; i < m; i++) {
            Point curr = poly[i];
            Point next = poly[(i + 1) % m];
            twiceArea += (curr.x * next.y) - (next.x * curr.y);
        }
        return 0.5 * Math.abs(twiceArea);
    }

    /**
     * Lectura rápida de tokens mediante BufferedReader y StringTokenizer.
     */
    private static class FastScanner {
        private final BufferedReader br;
        private StringTokenizer st;

        FastScanner(java.io.InputStream in) {
            this.br = new BufferedReader(new InputStreamReader(in));
        }

        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return null;
                }
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
    }
}