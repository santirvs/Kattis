package Others.Easy.Puntuacion_1_1_a_1_9._1_9;

import java.io.IOException;
import java.util.Scanner;

public class BabyShark {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }
        String lineaOriginal = sc.nextLine();
        sc.close();

        String[] palabras = lineaOriginal.split(" ");

        String mejorPalabra = palabras[0];
        int maxRacha = 1;

        String palabraActual = palabras[0];
        int rachaActual = 1;

        for (int i = 1; i < palabras.length; i++) {
            if (palabras[i].equals(palabraActual)) {
                rachaActual++;
            } else {
                palabraActual = palabras[i];
                rachaActual = 1;
            }

            if (rachaActual > maxRacha) {
                maxRacha = rachaActual;
                mejorPalabra = palabraActual;
            }
        }

        System.out.println(mejorPalabra);
    }
}