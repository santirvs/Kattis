package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class AliceInTheDigitalWorld {

    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            String tok = next();
            return (tok == null) ? 0 : Integer.parseInt(tok);
        }

        long nextLong() throws IOException {
            String tok = next();
            return (tok == null) ? 0L : Long.parseLong(tok);
        }
    }

    public static void main(String[] args) throws IOException {
        /*
         * PLANTEAMIENTO DEL PROBLEMA:
         * Buscamos un subarreglo contiguo A[l..r] de suma máxima tal que:
         *   1) Contenga exactamente una aparición del valor m.
         *   2) m sea el mínimo estricto del subarreglo (el resto cumple A[k] > m).
         *
         * Como todos los elementos son positivos, para cada posición i donde A[i] == m
         * la mejor opción asociada a esa aparición se forma extendiendo hacia la
         * izquierda y hacia la derecha mientras el valor sea estrictamente mayor que m:
         *   - Un valor < m invalidaría que m sea el mínimo.
         *   - Otro valor == m haría que hubiera más de una aparición de m.
         *
         * El peso para la aparición en el índice i es:
         *   peso(i) = sumaIzquierda(i) + a[i] + sumaDerecha(i)
         *
         * Tomamos el máximo de peso(i) sobre todas las posiciones i donde A[i] == m.
         */

        FastScanner fs = new FastScanner();
        String first = fs.next();
        if (first == null) return;

        int datasets = Integer.parseInt(first);
        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < datasets; tc++) {
            int n = fs.nextInt();
            long m = fs.nextLong();

            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = fs.nextLong();
            }

            long mejorPeso = 0L;

            for (int i = 0; i < n; i++) {
                if (a[i] == m) {
                    // Sumar elementos estrictamente mayores que m hacia la izquierda
                    long sumaIzq = 0L;
                    int l = i - 1;
                    while (l >= 0 && a[l] > m) {
                        sumaIzq += a[l];
                        l--;
                    }

                    // Sumar elementos estrictamente mayores que m hacia la derecha
                    long sumaDer = 0L;
                    int r = i + 1;
                    while (r < n && a[r] > m) {
                        sumaDer += a[r];
                        r++;
                    }

                    long pesoActual = sumaIzq + a[i] + sumaDer;
                    if (pesoActual > mejorPeso) {
                        mejorPeso = pesoActual;
                    }
                }
            }

            out.append(mejorPeso).append('\n');
        }

        System.out.print(out.toString());
    }
}