package Others.Medium.Puntuacion_3_0_a_3_9._3_0;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Nizovi {

    // Escribe exactamente 'count' espacios en el StringBuilder indicado
    private static void appendSpaces(StringBuilder sb, int count) {
        for (int i = 0; i < count; i++) {
            sb.append(' ');
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();

        if (line == null || line.length() == 0) {
            return;
        }

        line = line.trim();

        StringBuilder out = new StringBuilder(line.length() * 2);
        int indent = 0;              // Sangría actual en espacios (pasos de 2)
        boolean atLineStart = true;    // Indica si la línea actual aún no tiene su sangría

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '{') {
                // Si estamos al inicio de línea, aplicamos la sangría del nivel actual
                if (atLineStart) {
                    appendSpaces(out, indent);
                }
                out.append('{').append('\n');

                // Aumentamos la sangría para el contenido interior
                indent += 2;
                atLineStart = true;

            } else if (c == '}') {
                // Si había contenido en la línea actual sin salto previo, lo cerramos
                if (!atLineStart) {
                    out.append('\n');
                }

                // Reducimos la sangría para el nivel de la llave de cierre
                indent -= 2;
                appendSpaces(out, indent);
                out.append('}').append('\n');
                atLineStart = true;

            } else if (c == ',') {
                // Si la línea anterior ya se cerró con '\n' (por ejemplo tras '}'),
                // retiramos ese último '\n' para pegar la coma al valor anterior
                if (atLineStart && out.length() > 0 && out.charAt(out.length() - 1) == '\n') {
                    out.setLength(out.length() - 1);
                }
                out.append(',').append('\n');
                atLineStart = true;

            } else {
                // Carácter de una palabra: sangramos si es el inicio de la línea
                if (atLineStart) {
                    appendSpaces(out, indent);
                    atLineStart = false;
                }
                out.append(c);
            }
        }

        System.out.print(out.toString());
    }
}