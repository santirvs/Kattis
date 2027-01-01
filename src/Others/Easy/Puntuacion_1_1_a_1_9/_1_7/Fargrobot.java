package Others.Easy.Puntuacion_1_1_a_1_9._1_7;

import java.util.Scanner;

public class Fargrobot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numComandos = sc.nextInt();
        String colores = sc.next();
        int pos = 0;

        while (numComandos-- > 0) {
            boolean red = false;
            boolean green = false;
            boolean blue = false;

            while (!red || !green || !blue) {
                char c = colores.charAt(pos);
                if (c == 'R') {
                    red = true;
                    if (red && green && blue) System.out.print("R");
                } else if (c == 'B') {
                    blue = true;
                    if (red && green && blue) System.out.print("B");
                } else if (c == 'G') {
                    green = true;
                    if (red && green && blue) System.out.print("G");
                }
                pos++;
            }


        }
        System.out.println();



        sc.close();
    }
}