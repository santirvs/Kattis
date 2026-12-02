package Others.Easy.Puntuacion_1_1_a_1_9._1_8;

import java.util.Scanner;

public class HiddenPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String pwd = sc.next();
        String texto = sc.nextLine().trim();
        int posTexto = 0;
        boolean correcto = true;

        while (!pwd.isEmpty() && posTexto < texto.length() && correcto) {

            char c1 = pwd.charAt(0);
            char c2 = texto.charAt(posTexto);

            if (c1 == c2) {
                pwd = pwd.substring(1);
            } else if (pwd.contains(""+c2)) {
                //Ha llegado un caracter cuando aún no se le esperaba
                correcto = false;
            }
            posTexto++;
        }

        if (correcto && pwd.isEmpty()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }

    }
}