package Others.Medium.Puntuacion_3_0_a_3_9._3_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TrainSorting {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();

        // Caso borde: entrada vacía
        if (line == null || line.trim().isEmpty()) {
            System.out.println(0);
            return;
        }

        int n = Integer.parseInt(line.trim());

        // Si no hay vagones, el tren más largo tiene longitud 0
        if (n == 0) {
            System.out.println(0);
            return;
        }

        int[] weights = new int[n];
        int idx = 0;

        // Lectura robusta de los N pesos (admite uno o varios números por línea)
        while (idx < n && (line = br.readLine()) != null) {
            StringTokenizer st = new StringTokenizer(line);
            while (st.hasMoreTokens() && idx < n) {
                weights[idx++] = Integer.parseInt(st.nextToken());
            }
        }

        // lis[i]: longitud de la subsecuencia estrictamente creciente más larga
        //         que EMPIEZA en la posición i (vagones añadidos al frente).
        int[] lis = new int[n];

        // lds[i]: longitud de la subsecuencia estrictamente decreciente más larga
        //         que EMPIEZA en la posición i (vagones añadidos al final).
        int[] lds = new int[n];

        int maxTrainLength = 0;

        // Recorremos de derecha a izquierda para conocer primero las mejores
        // subsecuencias que inician en posiciones j > i.
        for (int i = n - 1; i >= 0; i--) {
            lis[i] = 1; // Como mínimo el propio vagón i
            lds[i] = 1; // Como mínimo el propio vagón i

            for (int j = i + 1; j < n; j++) {
                // Si el vagón j es más pesado que el i, puede colocarse
                // por delante de la cadena creciente que inicia en i.
                if (weights[j] > weights[i]) {
                    if (lis[j] + 1 > lis[i]) {
                        lis[i] = lis[j] + 1;
                    }
                }
                // Si el vagón j es más ligero que el i, puede colocarse
                // por detrás de la cadena decreciente que inicia en i.
                else if (weights[j] < weights[i]) {
                    if (lds[j] + 1 > lds[i]) {
                        lds[i] = lds[j] + 1;
                    }
                }
            }

            // El mejor tren tomando el vagón i como primer vagón aceptado
            // une la parte creciente (frente) y la decreciente (cola),
            // restando 1 para no contar dos veces el vagón i.
            int currentLength = lis[i] + lds[i] - 1;
            if (currentLength > maxTrainLength) {
                maxTrainLength = currentLength;
            }
        }

        System.out.println(maxTrainLength);
    }
}