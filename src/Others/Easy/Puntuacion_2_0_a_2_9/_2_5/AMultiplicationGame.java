package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class AMultiplicationGame {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        while (true) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            long n = Long.parseLong(st.nextToken());
            out.append(winnerFor(n)).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Determina el ganador asumiendo juego óptimo por ambos jugadores.
     *
     * Partimos de p = 1 y alternamos la cota máxima alcanzable:
     * - Turno de Stan: multiplica por 9 (mayor avance posible).
     * - Turno de Ollie: multiplica por 2 (mínimo multiplicador válido del juego).
     *
     * El primer jugador que consigue p >= n gana la partida.
     */
    private static String winnerFor(long n) {
        if (n <= 1L) {
            return "Stan wins.";
        }

        long p = 1L;
        boolean stanTurn = true;

        while (p < n) {
            if (stanTurn) {
                p *= 9L;
            } else {
                p *= 2L;
            }
            stanTurn = !stanTurn;
        }

        // Tras salir del bucle, stanTurn indica a quién le TOCARÍA jugar ahora;
        // por tanto, el ganador es quien ejecutó el movimiento anterior.
        return stanTurn ? "Ollie wins." : "Stan wins.";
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