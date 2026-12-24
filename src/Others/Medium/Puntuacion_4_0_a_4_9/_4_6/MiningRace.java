package Others.Medium.Puntuacion_4_0_a_4_9._4_6;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.StringTokenizer;

public class MiningRace {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        /*
         * PLANTEAMIENTO MATEMÁTICO
         *
         * Cada minero realiza:
         *   - n movimientos hacia delante.
         *   - n movimientos hacia abajo.
         *
         * El número total de caminos posibles para cada minero es:
         *
         *              C(2n, n)
         *
         * Como ambos eligen sus caminos independientemente,
         * existen C(2n,n)^2 parejas de caminos.
         *
         * Mediante el principio de reflexión podemos demostrar
         * que la probabilidad de colisión es:
         *
         *          P = ( C(2n,n-b) / C(2n,n) )^2
         *
         * Desarrollando los coeficientes binomiales:
         *
         *          P = ( n! * n! / ((n-b)! * (n+b)!) )^2
         *
         * Simplificando los factoriales:
         *
         *          P = ( PRODUCTO(i=0 hasta b-1)
         *                (n-i)/(n+i+1) )^2
         *
         * De esta forma evitamos calcular factoriales,
         * que producirían desbordamientos numéricos.
         */

        /*
         * Inicializamos el producto a 1.
         *
         * Cada iteración incorpora un factor de la expresión:
         *
         *              (n-i)/(n+i+1)
         *
         * Utilizamos double para mantener la precisión
         * de las operaciones y evitar divisiones enteras.
         */
        double probability = 1.0;

        for (int i = 0; i < b; i++) {

            double numerator = n - i;
            double denominator = n + i + 1;

            probability *= numerator / denominator;
        }

        /*
         * El producto calculado representa:
         *
         *          C(2n,n-b) / C(2n,n)
         *
         * La probabilidad final es el cuadrado de este cociente.
         */
        probability *= probability;

        /*
         * Imprimimos con 10 decimales.
         * Locale.US garantiza que el separador decimal sea un punto.
         */
        System.out.printf(Locale.US, "%.10f%n", probability);
    }
}