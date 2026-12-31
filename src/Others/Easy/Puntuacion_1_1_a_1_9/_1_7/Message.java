package Others.Easy.Puntuacion_1_1_a_1_9._1_7;


import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;


public class Message {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in).useLocale(Locale.UK);

        int filas = sc.nextInt();
        sc.nextInt();   // Ignorar el número de columnas

        while (filas-- > 0) {
            System.out.print( sc.next().replace(".",""));
        }
        System.out.println();

    }
}

