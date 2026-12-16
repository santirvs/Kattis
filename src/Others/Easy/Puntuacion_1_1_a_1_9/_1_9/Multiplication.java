package Others.Easy.Puntuacion_1_1_a_1_9._1_9;

import java.io.IOException;
import java.util.Scanner;

public class Multiplication {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int nums = sc.nextInt();
        long result = 1;
        final int MODULO = 1_000_000_007;

        while(nums-- > 0) {
            long valor = sc.nextLong() % MODULO;
            result *= valor;
            result %= MODULO;
        }

        System.out.println(result);

        sc.close();
    }
}