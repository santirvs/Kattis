package Others.Easy.Puntuacion_2_0_a_2_9._2_4;


/**
 * Leer las cartas y escribirlas en orden inverso
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MaximallyShuffled {

    public static void main(String[] args) throws IOException {
        // Usamos BufferedReader para una lectura rápida de la entrada estándar
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int numCartas = Integer.parseInt(br.readLine());
        String[] lista = new String[numCartas];

        //Leer las cartas y almacenarlas en la lista al revés
        String[] linea = br.readLine().split(" ");
        while (numCartas-- > 0) {
            lista[numCartas] = linea[linea.length-numCartas-1];
        }

        //Recorrer las cartas e ir imprimiendo
        boolean primero = true;
        for (int i=0; i<lista.length; i++) {
            if (primero) primero=false;
            else System.out.print(" ");

            System.out.print(lista[i]);
        }
        System.out.println();
    }
}