package Others.Trivial.Puntuacion_1_1_a_1_5._1_5;

// Buscar "420" o "69" en el texto

import java.util.Scanner;


public class MergjadMal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Leer los datos
        String linea = sc.nextLine();

        if (linea.contains("420") || linea.contains("69")) System.out.println("Mergjad!");
        else System.out.println("Leim!");


        sc.close();
    }
}

