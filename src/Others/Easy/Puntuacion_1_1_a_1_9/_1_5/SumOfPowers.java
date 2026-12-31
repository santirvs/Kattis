package Others.Easy.Puntuacion_1_1_a_1_9._1_5;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Scanner;

public class SumOfPowers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int base = sc.nextInt();
        int numExponentes = sc.nextInt();

        BigInteger suma = BigInteger.ZERO;

        for (int i=0; i<numExponentes; i++) {
            int exponente = sc.nextInt();

            suma = suma.add( new BigInteger(String.valueOf(base)).pow(exponente));
        }

        System.out.println(suma.toString());
    }
}
