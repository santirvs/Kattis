package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Bitmask {

    private static int n;
    private static String data;
    // cost[L] almacena el coste de producir una máscara de longitud L (1 <= L <= n).
    private static int[] cost;
    // Mejor coste global encontrado hasta el momento para aplicar poda (branch and bound).
    private static int bestCost;
    // Memoización: asocia un estado (pos + conjunto de máscaras fabricadas)
    // con el mínimo coste adicional necesario para cubrir desde pos hasta n.
    private static Map<String, Integer> memo;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();
        while (line != null && line.trim().length() == 0) {
            line = br.readLine();
        }
        if (line == null) {
            return;
        }
        data = line.trim();
        n = data.length();

        cost = new int[n + 1];
        StringTokenizer st = null;
        int readCount = 0;
        while (readCount < n) {
            if (st == null || !st.hasMoreTokens()) {
                String costLine = br.readLine();
                if (costLine == null) {
                    break;
                }
                st = new StringTokenizer(costLine);
            } else {
                readCount++;
                cost[readCount] = Integer.parseInt(st.nextToken());
            }
        }

        bestCost = Integer.MAX_VALUE;
        memo = new HashMap<String, Integer>();
        Set<String> usedMasks = new HashSet<String>();

        int answer = solve(0, 0, usedMasks);
        System.out.println(answer);
    }

    /**
     * Calcula el coste mínimo para cubrir data[pos..n-1].
     *
     * @param pos         Índice actual a partir del cual debemos cubrir la cadena.
     * @param currentCost Coste acumulado desde el inicio (pos = 0) hasta pos.
     * @param usedMasks   Conjunto de máscaras complementarias ya fabricadas en esta ruta.
     * @return Coste mínimo para completar la cobertura desde pos hasta n,
     *         o un valor grande (INF) si la rama queda podada.
     */
    private static int solve(int pos, int currentCost, Set<String> usedMasks) {
        // Poda: si ya llevamos más coste que la mejor solución completa hallada, no seguimos.
        if (currentCost >= bestCost) {
            return 1000000000;
        }

        // Caso base: hemos cubierto exactamente los n bits de la cadena.
        if (pos == n) {
            if (currentCost < bestCost) {
                bestCost = currentCost;
            }
            return 0;
        }

        // Construimos una clave canónica del estado para memoizar:
        // posición actual + lista ordenada de máscaras ya producidas.
        String stateKey = buildStateKey(pos, usedMasks);
        Integer cached = memo.get(stateKey);
        if (cached != null) {
            int totalWithCached = currentCost + cached.intValue();
            if (totalWithCached < bestCost) {
                bestCost = totalWithCached;
            }
            return cached.intValue();
        }

        int minRemainingCost = 1000000000;

        // Probamos todas las posibles longitudes de segmento:
        // el tramo actual cubre data[pos .. nextPos - 1], de longitud len = nextPos - pos.
        for (int nextPos = pos + 1; nextPos <= n; nextPos++) {
            int len = nextPos - pos;
            String segment = data.substring(pos, nextPos);
            String requiredMask = complement(segment);

            boolean alreadyCreated = usedMasks.contains(requiredMask);
            int stepCost = alreadyCreated ? 0 : cost[len];

            // Evitamos desbordamientos al sumar costes.
            if (currentCost + stepCost >= bestCost) {
                continue;
            }

            // Si la máscara no existía aún, la añadimos temporalmente al conjunto.
            if (!alreadyCreated) {
                usedMasks.add(requiredMask);
            }

            int subResult = solve(nextPos, currentCost + stepCost, usedMasks);

            // Retroceso (backtracking): restauramos el conjunto como estaba antes de la llamada.
            if (!alreadyCreated) {
                usedMasks.remove(requiredMask);
            }

            if (subResult < 1000000000) {
                int candidateRemaining = stepCost + subResult;
                if (candidateRemaining < minRemainingCost) {
                    minRemainingCost = candidateRemaining;
                }
            }
        }

        memo.put(stateKey, Integer.valueOf(minRemainingCost));
        return minRemainingCost;
    }

    /**
     * Genera la máscara complementaria (bit a bit opuesta) para un segmento binario.
     * Por ejemplo, para "1010" devuelve "0101".
     */
    private static String complement(String segment) {
        StringBuilder sb = new StringBuilder(segment.length());
        for (int i = 0; i < segment.length(); i++) {
            char ch = segment.charAt(i);
            if (ch == '0') {
                sb.append('1');
            } else {
                sb.append('0');
            }
        }
        return sb.toString();
    }

    /**
     * Serializa el estado (pos + máscaras activas) en una clave determinista
     * compatible con Java 1.7.
     */
    private static String buildStateKey(int pos, Set<String> usedMasks) {
        List<String> sorted = new ArrayList<String>(usedMasks);
        Collections.sort(sorted);

        StringBuilder sb = new StringBuilder();
        sb.append(pos).append('|');
        for (int i = 0; i < sorted.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(sorted.get(i));
        }
        return sb.toString();
    }
}