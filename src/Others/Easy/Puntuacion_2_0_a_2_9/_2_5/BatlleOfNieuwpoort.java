package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class BatlleOfNieuwpoort {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int anyo = sc.nextInt();
        //Ignorar el resto de la entrada
        boolean encontrado = false;

        for (int base=2; base<=16 && !encontrado; base++) {

            String transformado = Integer.toString(anyo, base);

            if (transformado.endsWith("00")) {
                System.out.println("" + base + " " + transformado.toLowerCase());
                encontrado = true;
            }

        }

        if (!encontrado) {
            System.out.println("impossible");
        }

    }
}