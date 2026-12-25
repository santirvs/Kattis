package Others.Easy.Puntuacion_2_0_a_2_9._2_4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class Eszett {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        String word = st.nextToken().trim().toLowerCase(Locale.US);
        Set<String> results = new TreeSet<String>();
        generate(word, 0, new StringBuilder(word.length()), results);

        StringBuilder out = new StringBuilder();
        for (String candidate : results) {
            out.append(candidate).append('\n');
        }
        System.out.print(out.toString());
    }

    /**
     * Explora todas las formas de reconstruir la palabra en minúsculas:
     * - En cualquier posición i, siempre se puede copiar word[i] tal cual.
     * - Si word[i] == 's' y word[i + 1] == 's', también se puede emitir 'B'
     *   y avanzar 2 posiciones (representando una Eszett mayúscula).
     */
    private static void generate(String word, int idx, StringBuilder current, Set<String> results) {
        if (idx == word.length()) {
            results.add(current.toString());
            return;
        }

        int lenBefore = current.length();

        // Opción 1: mantener el carácter actual
        current.append(word.charAt(idx));
        generate(word, idx + 1, current, results);
        current.setLength(lenBefore);

        // Opción 2: colapsar "ss" en 'B' (Eszett en ASCII según el enunciado)
        if (idx + 1 < word.length()
                && word.charAt(idx) == 's'
                && word.charAt(idx + 1) == 's') {
            current.append('B');
            generate(word, idx + 2, current, results);
            current.setLength(lenBefore);
        }
    }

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