package Others.Easy.Puntuacion_1_1_a_1_9._1_8;

import java.util.HashSet;
import java.util.Scanner;

public class Heimilisverk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numTareas = sc.nextInt();
        sc.nextLine();

        HashSet<String> tareas = new HashSet<>();

        while (numTareas-- >0) {
            String tarea = sc.nextLine();
            if (!tareas.contains(tarea)) {
                System.out.println(tarea);
                tareas.add(tarea);
            }

        }

    }
}
