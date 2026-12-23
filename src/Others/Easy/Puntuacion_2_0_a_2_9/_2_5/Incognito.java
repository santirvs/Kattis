package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Incognito {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int testCases = Integer.parseInt(st.nextToken());

        for (int tc = 0; tc < testCases; tc++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            int n = Integer.parseInt(st.nextToken());

            // Mapa: categoría -> cantidad de atributos disponibles en esa categoría.
            Map<String, Integer> categoryCount = new HashMap<String, Integer>();

            for (int i = 0; i < n; i++) {
                // El nombre del atributo es único en cada caso; no necesitamos guardarlo.
                st = nextTokenSource(br, st);
                if (st == null) {
                    return;
                }
                st.nextToken(); // name (ignorado)

                st = nextTokenSource(br, st);
                if (st == null) {
                    return;
                }
                String category = st.nextToken();

                Integer prev = categoryCount.get(category);
                if (prev == null) {
                    categoryCount.put(category, Integer.valueOf(1));
                } else {
                    categoryCount.put(category, Integer.valueOf(prev.intValue() + 1));
                }
            }

            long disguises = countDistinctDisguises(categoryCount);
            out.append(disguises).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Calcula el número de disfraces distintos con al menos un atributo,
     * eligiendo como máximo uno por cada categoría.
     *
     * Si la categoría i tiene m_i atributos, aporta (m_i + 1) opciones
     * (los m_i atributos o ninguno). Al multiplicar todas las categorías
     * obtenemos también el caso vacío, así que restamos 1 al final.
     */
    private static long countDistinctDisguises(Map<String, Integer> categoryCount) {
        long total = 1L;
        for (Integer count : categoryCount.values()) {
            total *= (count.longValue() + 1L);
        }
        return total - 1L;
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