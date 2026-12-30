package Others.Easy.Puntuacion_1_1_a_1_9._1_5;

/**
 * Contar las paradas entre el inicio y el final  --> Multiplicar por 10
 * Restar final - inicio  --> Multiplicar por 4
 * Sumar ambos resultados
 */

import java.util.Scanner;

public class ElevatingThePrank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int salida = sc.nextInt();
        int llegada = sc.nextInt();

        int numBotones = sc.nextInt();
        int numParadas = 0;
        while (numBotones-- >0) {
            int boton = sc.nextInt();
            if ((boton > salida && boton < llegada)  || (boton > llegada && boton < salida)) {
                numParadas++;
            }
        }

        int numPisos = Math.abs(llegada-salida);
        System.out.println(numPisos*4 + numParadas*10);

        }
}
