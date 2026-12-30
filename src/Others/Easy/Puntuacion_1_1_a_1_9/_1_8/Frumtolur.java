package Others.Easy.Puntuacion_1_1_a_1_9._1_8;

import java.util.Scanner;

public class Frumtolur {

    static final int maximo = 1000;
    static boolean[] esPrimo = new boolean[maximo+1];


    private static void calcularPrimos(int maximo) {
        for (int i = 2; i <= maximo; i++) {
            esPrimo[i] = true;
        }
        for (int i = 2; i * i <= maximo; i++) {
            if (esPrimo[i]) {
                for (int j = i * i; j <= maximo; j += i) {
                    esPrimo[j] = false;
                }
            }
        }
    }

    public static void main(String[] args) {
        calcularPrimos(maximo);

        //imprimir primos
        int contador = 0;
        for (int i=0; i<maximo && contador < 100 ; i++) {
            if (esPrimo[i]) {
                System.out.println(i);
                contador++;
            }
        }

        //System.out.println("Total primos: " + contador);
    }

}
