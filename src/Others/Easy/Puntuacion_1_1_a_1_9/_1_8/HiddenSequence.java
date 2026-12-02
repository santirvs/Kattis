package Others.Easy.Puntuacion_1_1_a_1_9._1_8;

import java.util.Scanner;

public class HiddenSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String player1 = sc.nextLine();
        String player2 = sc.nextLine();
        String player3 = sc.nextLine();

        int i1 = 0;
        int i2 = 0;
        int i3 = 0;

        while (i1 < player1.length() || i2 < player2.length() || i3 < player3.length() ) {

            char c1 = i1 < player1.length() ? player1.charAt(i1) : 'X';
            char c2 = i2 < player2.length() ? player2.charAt(i2) : 'Y';
            char c3 = i3 < player3.length() ? player3.charAt(i3) : 'Z';

            if (c1 == c2) {
                System.out.print(3);
                i1++;
                i2++;
            } else if (c1 == c3) {
                System.out.print(2);
                i1++;
                i3++;
            } else if (c2 == c3) {
                System.out.print(1);
                i2++;
                i3++;
            }

        }
        System.out.println();
    }
}
