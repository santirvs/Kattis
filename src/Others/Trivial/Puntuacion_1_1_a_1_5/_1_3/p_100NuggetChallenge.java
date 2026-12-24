package Others.Trivial.Puntuacion_1_1_a_1_5._1_3;

// Leer un valor dividir entre 20. redondear hacia arriba

import java.util.Scanner;

public class p_100NuggetChallenge {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        //Leer los datos
        int numNuggets = scan.nextInt();

        if (numNuggets % 20 == 0) System.out.println(numNuggets/20);
        else System.out.println(numNuggets/20 + 1);

    }
}