package Others.Trivial.Puntuacion_1_1_a_1_5._1_5;

// La probabilidad es el número del que queden más cartas (conteo de frecuencias inverso)
// dividido entre el total de cartas restantes.

import java.util.Locale;
import java.util.Scanner;


public class PassingTime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Leer los datos
        int numCartas = sc.nextInt();
        double numCartasRestantes = 52 - numCartas;

        //Conteo de frecuencia de las cartas
        int[] cartas = new int[13];
        while (numCartas-- > 0) {
            String carta = sc.next();
            String numero = carta.substring(0,carta.length()-1);  //Quitar el palo
            int index;
            switch (numero) {
                case "A":
                    index = 0;
                    break;
                case "J":
                    index = 10;
                    break;
                case "Q":
                    index = 11;
                    break;
                case "K":
                    index = 12;
                    break;
                default:
                    index = Integer.parseInt(numero) - 1;
            }
            cartas[index]++;
        }

        //Buscar la mínima
        int minFreq = 4;
        for (int i=0; i<13; i++) {
            minFreq = Math.min(minFreq, cartas[i]);
        }

        //Calcular la probabilidad
        double p = (4 - minFreq) / numCartasRestantes;

        System.out.println(p);


        sc.close();
    }
}

