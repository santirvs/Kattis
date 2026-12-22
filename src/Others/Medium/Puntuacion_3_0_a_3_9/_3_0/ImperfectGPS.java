package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class ImperfectGPS {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        int interval = Integer.parseInt(st.nextToken());

        double[] x = new double[n];
        double[] y = new double[n];
        double[] t = new double[n];

        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            x[i] = Double.parseDouble(st.nextToken());

            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            y[i] = Double.parseDouble(st.nextToken());

            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            t[i] = Double.parseDouble(st.nextToken());
        }

        // 1. Calcular distancia real total recorriendo cada tramo consecutivo.
        double actualDist = 0.0;
        for (int i = 0; i < n - 1; i++) {
            actualDist += distance(x[i], y[i], x[i + 1], y[i + 1]);
        }

        // 2. Calcular distancia medida por el GPS mediante interpolación lineal
        //    en los instantes 0, interval, 2 * interval, ..., y siempre en t[n - 1].
        double endTime = t[n - 1];
        double gpsDist = 0.0;

        int seg = 0; // Puntero al tramo [t[seg], t[seg + 1]] que contiene el tiempo actual.
        double prevX = x[0];
        double prevY = y[0];

        double sampleTime = interval;
        while (sampleTime < endTime) {
            double[] pos = interpolateAt(x, y, t, n, sampleTime, seg);
            double curX = pos[0];
            double curY = pos[1];
            seg = (int) pos[2];

            gpsDist += distance(prevX, prevY, curX, curY);
            prevX = curX;
            prevY = curY;
            sampleTime += interval;
        }

        // Asegurar la última lectura en el instante final exacto t[n - 1].
        double lastX = x[n - 1];
        double lastY = y[n - 1];
        gpsDist += distance(prevX, prevY, lastX, lastY);

        // 3. Porcentaje de distancia real perdida.
        double lostPercentage = 100.0 * (actualDist - gpsDist) / actualDist;
        System.out.printf(java.util.Locale.US, "%.12f%n", lostPercentage);
    }

    /**
     * Interpola linealmente la posición (x, y) en el instante targetTime,
     * avanzando el índice de tramo seg de forma amortizada.
     * Devuelve un arreglo {gx, gy, nuevoSeg}.
     */
    private static double[] interpolateAt(
            double[] x, double[] y, double[] t, int n, double targetTime, int seg) {
        while (seg < n - 2 && t[seg + 1] < targetTime) {
            seg++;
        }

        double t0 = t[seg];
        double t1 = t[seg + 1];
        double alpha = 0.0;
        if (t1 > t0) {
            alpha = (targetTime - t0) / (t1 - t0);
        }

        double gx = x[seg] + alpha * (x[seg + 1] - x[seg]);
        double gy = y[seg] + alpha * (y[seg + 1] - y[seg]);
        return new double[] {gx, gy, (double) seg};
    }

    private static double distance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.hypot(dx, dy);
    }

    /**
     * Obtiene el siguiente token de la entrada estándar ignorando líneas vacías,
     * compatible con Java 1.7.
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