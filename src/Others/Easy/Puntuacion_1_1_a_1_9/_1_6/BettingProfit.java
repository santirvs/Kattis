package Others.Easy.Puntuacion_1_1_a_1_9._1_6;

/**
 * +  Cuanto se gana por cada 100$ apostados
 * -  Cuanto se debe apostar para ganar 100$
 */


import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;


public class BettingProfit {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in).useLocale(Locale.UK);

        int numApuestas = sc.nextInt();

        while (numApuestas-- > 0) {
            double apuesta = sc.nextInt();
            double ratio = sc.nextInt();
            String tipo = sc.next();
            double resultado = 0.0;

            if (tipo.equals("+")) {
                // +  Cuanto se gana por cada 100$ apostados
                resultado = ratio * apuesta / 100;
            } else {
                // -  Cuanto se debe apostar para ganar 100$
                resultado = apuesta / ratio * 100;
            }

            System.out.printf("%.5f\n",resultado);
        }
    }
}

