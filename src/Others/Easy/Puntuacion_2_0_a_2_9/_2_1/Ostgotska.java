package Others.Easy.Puntuacion_2_0_a_2_9._2_1;

// Contar palabras y apariciones de "ae" en la palabra
// Mirar la proporción y ver si es inferior al 40%

import java.util.Scanner;

public class Ostgotska {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String entrada = sc.nextLine();

        String[] palabras = entrada.split(" ");

        int numPalabras = palabras.length;
        double numAEs = 0;

        for (int i=0; i<numPalabras; i++) {
            if (palabras[i].contains("ae")) numAEs++;
        }

        if (numAEs / numPalabras  >= 0.4) {
            System.out.println("dae ae ju traeligt va");
        } else {
            System.out.println("haer talar vi rikssvenska");
        }


    }
}
