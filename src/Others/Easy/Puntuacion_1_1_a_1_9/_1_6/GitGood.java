package Others.Easy.Puntuacion_1_1_a_1_9._1_6;

import java.io.IOException;
import java.util.*;

public class GitGood {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int numOrdenes = sc.nextInt();
        sc.nextLine();
        String pathActual = "";
        TreeSet<String> ficheros = new TreeSet<>();

        while (numOrdenes-- >0) {
            String[] comando = sc.nextLine().split(" ");

            if (comando[0].equals("cd")) {
                if (comando[1].equals("..")) {
                    int posUltimaBarra = pathActual.lastIndexOf("/");
                    int posPenultimaBarra = -1;
                    if (posUltimaBarra != -1)
                        posPenultimaBarra = pathActual.substring(0,posUltimaBarra-1).lastIndexOf("/");
                    if (posPenultimaBarra == -1) pathActual = "";
                    else pathActual = pathActual.substring(0,posPenultimaBarra+1);
                } else {
                    pathActual += comando[1] + "/";
                }

            } else if (comando[0].equals("nano")) {
                ficheros.add(pathActual + comando[1] );
            }

        }
        int numElementos = ficheros.size();
        for (int i=0; i < numElementos; i++) {
            System.out.println("git add " + ficheros.first());
            ficheros.remove(ficheros.first());
        }


        System.out.println("git commit");
        System.out.println("git push");

    }
}

