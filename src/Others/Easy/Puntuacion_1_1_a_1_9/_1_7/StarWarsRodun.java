package Others.Easy.Puntuacion_1_1_a_1_9._1_7;

import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;


public class StarWarsRodun {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in).useLocale(Locale.UK);

        //Leer los datos
        int cantidad=sc.nextInt();
        int[] numeros = new int[cantidad];

        for (int i=0; i<cantidad; i++) {
            numeros[i] = sc.nextInt();
        }

        //Ordenar la entrada
        Arrays.sort(numeros);

        //Recorrer los números en starwars order
        boolean primero = true;
        for (int i=cantidad/3; i<cantidad*2/3; i++ ) {
            if (primero) primero=false;
            else System.out.print(" ");
            System.out.print(numeros[i]);
        }
        for (int i=0; i<cantidad/3; i++ ) {
            System.out.print(" " + numeros[i]);
        }
        for (int i=cantidad*2/3; i<cantidad; i++ ) {
            System.out.print(" " + numeros[i]);
        }
        System.out.println();

    }
}

