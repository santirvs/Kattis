package Others.Trivial.Puntuacion_1_1_a_1_5._1_4;

// Calcular el pH
// 7 --> neutral
// > 7 --> base
// < 7 --> acid

import java.util.Scanner;

public class pH {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Leer los datos
        int a = sc.nextInt();
        double b = sc.nextDouble();

        // Calcular [H+]
        double Hplus = a * Math.pow(10.0, b);

        //Calcular pH
        double pH = -1 * Math.log10(Hplus);

        //Clasificar pH
        if (pH == 7.0) System.out.println("neutral");
        else if (pH > 7.0) System.out.println("base");
        else System.out.println("acid");


        sc.close();
    }
}

