package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class WarOnWeather {

    static class Vec3 {
        final double x;
        final double y;
        final double z;

        Vec3(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    private static double dot(Vec3 a, Vec3 b) {
        return a.x * b.x + a.y * b.y + a.z * b.z;
    }

    private static double normSq(Vec3 a) {
        return dot(a, a);
    }

    /**
     * Un objetivo t en la superficie es visible desde el satélite s si el ángulo
     * entre el vector normal hacia fuera (t) y el vector hacia el satélite (s - t)
     * es <= 90 grados, es decir: t · (s - t) >= 0.
     *
     * También verificamos que si la esfera tiene radio nominal R, el segmento no la
     * atraviese en puntos intermedios cuando ||t|| > R.
     */
    private static boolean hasLineOfSight(Vec3 sat, Vec3 target, double rSq) {
        // Vector desde el objetivo hacia el satélite: v = s - t
        double vx = sat.x - target.x;
        double vy = sat.y - target.y;
        double vz = sat.z - target.z;
        Vec3 v = new Vec3(vx, vy, vz);

        // 1. Si el satélite está por debajo del horizonte local del objetivo
        //    (t · (s - t) < 0), la Tierra bloquea la vista.
        //    Usamos una tolerancia pequeña (-1e-6) acorde al margen del enunciado.
        if (dot(target, v) < -1e-6) {
            return false;
        }

        // 2. Comprobación adicional respecto al radio nominal R por si ||target|| > R:
        //    el punto más cercano de la recta al origen no debe entrar en la esfera R
        //    antes de llegar al objetivo.
        double lenSq = normSq(v);
        if (lenSq == 0.0) {
            return true;
        }

        double u = -dot(target, v) / lenSq;
        if (u > 0.0 && u < 1.0) {
            double px = target.x + u * vx;
            double py = target.y + u * vy;
            double pz = target.z + u * vz;
            double distSq = px * px + py * py + pz * pz;
            if (distSq < rSq - 1e-6) {
                return false;
            }
        }

        return true;
    }

    private static String nextToken(BufferedReader br, StringTokenizer[] stHolder) throws IOException {
        while (stHolder[0] == null || !stHolder[0].hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            line = line.trim();
            if (!line.isEmpty()) {
                stHolder[0] = new StringTokenizer(line);
            }
        }
        return stHolder[0].nextToken();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer[] stHolder = new StringTokenizer[1];

        final double radius = 20000.0 / Math.PI;
        final double radiusSq = radius * radius;

        while (true) {
            String sTok = nextToken(br, stHolder);
            if (sTok == null) {
                break;
            }
            String tTok = nextToken(br, stHolder);
            if (tTok == null) {
                break;
            }

            int sCount = Integer.parseInt(sTok);
            int tCount = Integer.parseInt(tTok);

            if (sCount == 0 && tCount == 0) {
                break;
            }

            Vec3[] satellites = new Vec3[sCount];
            for (int i = 0; i < sCount; i++) {
                double x = Double.parseDouble(nextToken(br, stHolder));
                double y = Double.parseDouble(nextToken(br, stHolder));
                double z = Double.parseDouble(nextToken(br, stHolder));
                satellites[i] = new Vec3(x, y, z);
            }

            Vec3[] targets = new Vec3[tCount];
            for (int j = 0; j < tCount; j++) {
                double x = Double.parseDouble(nextToken(br, stHolder));
                double y = Double.parseDouble(nextToken(br, stHolder));
                double z = Double.parseDouble(nextToken(br, stHolder));
                targets[j] = new Vec3(x, y, z);
            }

            int reachableTargets = 0;
            for (int j = 0; j < tCount; j++) {
                for (int i = 0; i < sCount; i++) {
                    if (hasLineOfSight(satellites[i], targets[j], radiusSq)) {
                        reachableTargets++;
                        break;
                    }
                }
            }

            System.out.println(reachableTargets);
        }
    }
}