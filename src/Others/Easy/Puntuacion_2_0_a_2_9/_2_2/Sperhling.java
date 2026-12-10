package Others.Easy.Puntuacion_2_0_a_2_9._2_2;

/**
 * Hacer backspace hasta la última coincidencia
 * Escribir la nueva palabra
 */

import java.io.IOException;
import java.io.InputStream;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Sperhling {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        int index = 0;

        while (index < s1.length() && index < s2.length() && s1.charAt(index) == s2.charAt(index)) {
            index++;
        }

        int numCambios = s1.length() - index + s2.length() - index;

        System.out.println(numCambios);

    }
}
