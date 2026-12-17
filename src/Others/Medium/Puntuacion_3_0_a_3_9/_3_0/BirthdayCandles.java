package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BirthdayCandles {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        // n: número de invitados
        // h: número de velas por invitado
        // c: capacidad máxima de esfuerzo que Minka puede gastar
        int n = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());
        long c = Long.parseLong(st.nextToken());

        // candles[i][j] representa el j-ésimo esfuerzo (sin ordenar aún) del invitado i.
        int[][] candles = new int[n][h];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < h; j++) {
                st = nextTokenSource(br, st);
                if (st == null) {
                    return;
                }
                candles[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int blownOut = solveMaxCandles(n, h, c, candles);
        System.out.println(blownOut);
    }

    /**
     * Calcula el máximo número de velas que se pueden apagar sin exceder la capacidad c,
     * manteniendo que la cantidad de velas restantes (y apagadas) entre cualquier par
     * de invitados difiera como máximo en 1.
     */
    private static int solveMaxCandles(int n, int h, long capacity, int[][] candles) {
        // Paso 1: Ordenar las velas de cada invitado de menor a mayor esfuerzo.
        // Así, para el invitado i, candles[i][0] es su vela más barata,
        // candles[i][1] es la segunda más barata, y así sucesivamente hasta h - 1.
        for (int i = 0; i < n; i++) {
            Arrays.sort(candles[i]);
        }

        long remainingCapacity = capacity;
        int totalBlownOut = 0;

        // Paso 2: Procesar ronda por ronda (r = 0 .. h - 1).
        // En la ronda r, consideramos la r-ésima vela más barata de cada invitado.
        // Si no completamos la ronda r, no podemos pasar a la ronda r + 1 sin que algún
        // invitado tenga al menos 2 velas más apagadas que otro.
        for (int round = 0; round < h; round++) {
            int[] roundEfforts = new int[n];
            for (int guest = 0; guest < n; guest++) {
                roundEfforts[guest] = candles[guest][round];
            }

            // Ordenamos los esfuerzos de la ronda actual de menor a mayor para
            // elegir primero los invitados más baratos de apagar en este nivel.
            Arrays.sort(roundEfforts);

            // Paso 3: Intentar apagar las velas de esta ronda en orden creciente de esfuerzo.
            for (int idx = 0; idx < n; idx++) {
                int effort = roundEfforts[idx];
                // Si no alcanza la capacidad restante, paramos inmediatamente:
                // cualquier vela posterior en esta ronda o en rondas futuras costará
                // al menos 'effort' y rompería la continuidad de rondas.
                if (effort > remainingCapacity) {
                    return totalBlownOut;
                }
                remainingCapacity -= effort;
                totalBlownOut++;
            }
        }

        return totalBlownOut;
    }

    /**
     * Obtiene un StringTokenizer con tokens disponibles, leyendo nuevas líneas
     * no vacías de la entrada estándar cuando haga falta.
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