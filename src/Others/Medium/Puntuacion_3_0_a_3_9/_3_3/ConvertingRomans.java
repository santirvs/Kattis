package Others.Medium.Puntuacion_3_0_a_3_9._3_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * Problema: Converting Romans.
 *
 * Planteamiento general:
 * - Cada numero romano se evalua de derecha a izquierda con la regla generalizada
 *   del problema: un digito se resta si existe algun digito de mayor valor a su
 *   derecha (sin importar si es adyacente), y se suma en caso contrario.
 * - Mantenemos maxRight = max_{j > i} value(s[j]). Para cada posicion i de
 *   length - 1 hacia 0:
 *     * Si value(s[i]) < maxRight  => total -= value(s[i])
 *     * Si value(s[i]) >= maxRight => total += value(s[i]); maxRight = value(s[i])
 *
 * Riesgos y casos borde:
 * - El resultado puede ser negativo (p. ej., IIIIIIV -> -1), por lo que no se
 *   asume no negatividad.
 * - Se usa long para evitar desbordamientos en cadenas largas.
 *
 * Complejidad:
 * - Tiempo: O(S), donde S es la suma total de longitudes de las cadenas.
 * - Espacio: O(S) en el buffer de salida.
 */
public class ConvertingRomans {

    public static void main(String[] args) throws IOException {
        // Fase 1: Lectura del numero de casos con BufferedReader + StringTokenizer.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        // Fase 2: Conversion de cada cadena romana de derecha a izquierda.
        for (int tc = 0; tc < n; tc++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            String s = st.nextToken().trim();

            long total = 0L;
            int maxRight = 0;

            // Invariante: al procesar el indice i, maxRight es el valor maximo
            // observado en s[i+1 .. len-1], y total acumula la contribucion
            // de ese sufijo.
            for (int i = s.length() - 1; i >= 0; i--) {
                int val = romanValue(s.charAt(i));
                if (val < maxRight) {
                    total -= val;
                } else {
                    total += val;
                    maxRight = val;
                }
            }

            // Fase 3: Acumulacion de la salida.
            out.append(total).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Asigna el valor entero moderno a un digito romano valido.
     */
    private static int romanValue(char c) {
        switch (c) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return 0;
        }
    }

    /**
     * Obtiene el siguiente token ignorando lineas vacias (compatible con Java 1.7).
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