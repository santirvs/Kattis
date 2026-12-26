package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BikesAndBarricades {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int numBarricades = Integer.parseInt(st.nextToken());
        double closestY = Double.POSITIVE_INFINITY;

        for (int i = 0; i < numBarricades; i++) {
            st = nextTokenSource(br, st);
            long x1 = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            long y1 = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            long x2 = Long.parseLong(st.nextToken());
            st = nextTokenSource(br, st);
            long y2 = Long.parseLong(st.nextToken());

            // ¿El segmento cruza o toca el eje vertical x = 0?
            boolean crossesYAxis = (x1 <= 0L && x2 >= 0L) || (x1 >= 0L && x2 <= 0L);
            if (!crossesYAxis) {
                continue;
            }

            if (x1 == x2) {
                // Ambos extremos están en x = 0 (segmento vertical sobre el eje y).
                // Ninguna barricada pasa por el origen, así que si es positiva,
                // la distancia mínima es el extremo más cercano a 0.
                if (y1 > 0L && y2 > 0L) {
                    double yHit = (double) Math.min(y1, y2);
                    if (yHit < closestY) {
                        closestY = yHit;
                    }
                }
                continue;
            }

            // Intersección paramétrica con x = 0:
            // t = -x1 / (x2 - x1), con t en [0, 1].
            double t = (double) (-x1) / (double) (x2 - x1);
            double yHit = (double) y1 + t * (double) (y2 - y1);

            // Solo bloquea a Scott si el punto de corte está delante del origen (y > 0).
            if (yHit > 0.0 && yHit < closestY) {
                closestY = yHit;
            }
        }

        if (closestY == Double.POSITIVE_INFINITY) {
            System.out.println("-1.0");
        } else {
            System.out.println(closestY);
        }
    }

    /**
     * Obtiene el siguiente token ignorando líneas vacías, compatible con Java 1.7.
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