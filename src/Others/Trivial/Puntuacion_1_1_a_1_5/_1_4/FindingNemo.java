package Others.Trivial.Puntuacion_1_1_a_1_5._1_4;

import java.util.Scanner;

public class FindingNemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numPeces = sc.nextInt();
        boolean encontrado = false;

        for (int i=1; i<=numPeces && !encontrado; i++) {
            String pez = sc.next();

            if (pez.equals("nemo")) {
                System.out.println(i);
                encontrado = true;
            }
        }

        if (!encontrado)
            System.out.println("hittade inte nemo :(");

        sc.close();
    }
}

