package Others.Easy.Puntuacion_2_0_a_2_9._2_0;


import java.util.Scanner;

public class WelcomeSign {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numFilas = sc.nextInt();
        int numColumnas = sc.nextInt();
        int noBalanceada = 0;

        for (int i=0; i<numFilas; i++) {
            String palabra = sc.next();

            int numEspacios = numColumnas - palabra.length();
            int espaciosL = numEspacios / 2;
            int espaciosR = numEspacios / 2;
            if (numEspacios > 0 && numEspacios % 2 == 1) {
                noBalanceada++;
                if (noBalanceada % 2 == 0) {
                    espaciosL++;
                } else {
                    espaciosR++;
                }
            }
            System.out.println(".".repeat(espaciosL) + palabra + ".".repeat(espaciosR));

        }

    }
}