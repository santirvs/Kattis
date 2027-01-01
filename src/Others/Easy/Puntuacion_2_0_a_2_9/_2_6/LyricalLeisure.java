package Others.Easy.Puntuacion_2_0_a_2_9._2_6;

import java.util.Scanner;

public class LyricalLeisure {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int longPalabra = sc.nextInt();
        int longPalindroma = sc.nextInt();

        int longNoPalindroma = longPalabra - longPalindroma;
        char[] noPalindroma = { 'x','y','z'};

        for (int i=0; i<longNoPalindroma; i++) {
            System.out.print(noPalindroma[i%3]);
        }
        for (int i=0; i<longPalindroma; i++) {
            System.out.print('a');
        }
        System.out.println();

        sc.close();
    }
}
