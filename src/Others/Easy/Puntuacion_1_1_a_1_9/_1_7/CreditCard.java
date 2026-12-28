package Others.Easy.Puntuacion_1_1_a_1_9._1_7;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;


public class CreditCard {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in).useLocale(Locale.UK);

        //Leer los datos
        int coste = sc.nextInt();
        int importe = 0;

        if (coste > 11000) {
            importe = 20000;
        } else if (coste > 5250) {
            importe = 10000;
        } else if (coste > 2000) {
            importe = 5000;
        } else if (coste > 1000) {
            importe = 2000;
        } else if (coste > 500) {
            importe = 1000;
        } else importe = 500;

        System.out.println(importe);

    }
}

