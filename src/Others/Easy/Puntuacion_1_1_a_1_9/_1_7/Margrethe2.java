package Others.Easy.Puntuacion_1_1_a_1_9._1_7;

/**
 * Tenemos un máximo de 100 reyes --> List <String>
 * Usar un diccionario para contar las frecuencias de aparicion
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Margrethe2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> reyes = new ArrayList<>();
        HashMap<String, Integer> freq = new HashMap<>();

        int numReyes = sc.nextInt();
        sc.nextLine();
        while (numReyes-- >0) {
            String rey = sc.nextLine();
            reyes.add(rey);
            String nombre = rey.split(" ")[0];
            if (freq.containsKey(nombre)) {
                freq.put(nombre, freq.get(nombre) +1) ;
            } else {
                freq.put(nombre, 1);
            }
        }

        HashMap<String, Integer> numeracion = new HashMap<>();
        //Recorrer la lista para asignar el ordinal
        for (int i=0; i<reyes.size(); i++) {
            String rey = reyes.get(i);
            String nombre = rey.split(" ")[0];
            if (freq.get(nombre) == 1) {
                //Nombre único
                System.out.println(rey);
            } else {
                //Imprimir el nombre
                System.out.print(nombre + " ");
                //Recuperar el ordinal
                if (numeracion.containsKey(nombre)) {
                    numeracion.put(nombre, numeracion.get(nombre)+1);
                } else {
                    numeracion.put(nombre, 1);
                }
                System.out.print(numeracion.get(nombre)+".");
                //Imprimir el sobrenombre
                String[] partesNombre = rey.split(" ");
                for (int p=1; p<partesNombre.length;p++) {
                    System.out.print(" " + partesNombre[p]);
                }
                System.out.println();
            }
        }
    }
}