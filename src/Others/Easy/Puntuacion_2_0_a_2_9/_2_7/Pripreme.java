package Others.Easy.Puntuacion_2_0_a_2_9._2_7;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Pripreme {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        if (n <= 0) {
            System.out.println(0);
            return;
        }

        long sum = 0L;
        long maxTime = 0L;

        // Recorremos las duraciones de los N equipos en una sola pasada:
        // - sum: carga total que debe cubrir cada instructor (cota inferior).
        // - 2L * maxTime: el equipo más largo necesita dos sesiones disjuntas
        //   de longitud maxTime sin solaparse consigo mismo.
        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            long t = Long.parseLong(st.nextToken());
            sum += t;
            if (t > maxTime) {
                maxTime = t;
            }
        }

        long answer = Math.max(sum, 2L * maxTime);
        System.out.println(answer);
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