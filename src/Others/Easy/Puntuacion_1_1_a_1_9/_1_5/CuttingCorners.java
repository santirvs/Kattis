package Others.Easy.Puntuacion_1_1_a_1_9._1_5;

import java.util.Scanner;

public class CuttingCorners {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double ancho = sc.nextDouble();
        double largo = sc.nextDouble();

        double diagonal = Math.sqrt( ancho*ancho + largo*largo);

        System.out.println((ancho+largo)-diagonal);

    }
}
