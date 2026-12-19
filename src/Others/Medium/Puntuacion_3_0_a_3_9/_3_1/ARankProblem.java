package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class ARankProblem {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        // n: número de equipos (T1 .. Tn)
        // m: número de partidos en orden cronológico
        int n = Integer.parseInt(st.nextToken());
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        int m = Integer.parseInt(st.nextToken());

        // Inicializamos el ranking con T1 en la posición 0 (1er lugar) hasta Tn en n - 1.
        List<String> ranking = new ArrayList<String>(n);
        for (int i = 1; i <= n; i++) {
            ranking.add("T" + i);
        }

        // Procesamos cada partido en orden cronológico: winner vence a loser.
        for (int g = 0; g < m; g++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            String winner = st.nextToken();

            st = nextTokenSource(br, st);
            if (st == null) {
                return;
            }
            String loser = st.nextToken();

            applyMatchResult(ranking, winner, loser);
        }

        // Imprimimos el ranking final separado por espacios simples.
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < ranking.size(); i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(ranking.get(i));
        }
        System.out.println(out.toString());
    }

    /**
     * Aplica el resultado de un partido donde 'winner' vence a 'loser' sobre el ranking actual.
     *
     * Regla del enunciado:
     * - Si 'winner' ya está por delante de 'loser' (posWinner < posLoser), no hay cambios.
     * - Si 'winner' está por detrás de 'loser' (posWinner > posLoser), 'loser' se mueve
     *   justo debajo de 'winner' y los equipos intermedios suben una posición.
     */
    private static void applyMatchResult(List<String> ranking, String winner, String loser) {
        int posWinner = ranking.indexOf(winner);
        int posLoser = ranking.indexOf(loser);

        // Validación defensiva por si algún equipo no aparece o ambos coinciden.
        if (posWinner == -1 || posLoser == -1 || posWinner < posLoser) {
            return;
        }

        // Al retirar 'loser' de posLoser (que es menor que posWinner), todos los
        // elementos entre posLoser + 1 y posWinner se desplazan 1 índice a la izquierda.
        // Por tanto, 'winner' pasa a estar en (posWinner - 1), y el índice justo
        // debajo de 'winner' es exactamente posWinner - 1 + 1 = posWinner.
        String removedLoser = ranking.remove(posLoser);
        ranking.add(posWinner, removedLoser);
    }

    /**
     * Obtiene el siguiente StringTokenizer con tokens disponibles leyendo líneas no vacías
     * de la entrada estándar, compatible con Java 1.7.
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