package Others.Trivial.Puntuacion_1_1_a_1_5._1_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;
import java.util.StringTokenizer;

/**
 * Leer la clase y guardarla en una matriz
 * Para cada fila de la matriz
 *  - Leer el primer elemento de la lista: si es el primero de la matriz -> left, sino -> right
 *  - Saltarse los n elementos restantes
 */
public class Maetingarlisti {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numElementos = sc.nextInt();
        int numFilas = sc.nextInt();
        int numColumnas = sc.nextInt();

        String[][] clase = new String[numFilas][numColumnas];

        for (int fila = 0; fila<numFilas; fila++) {
            for (int columna=0; columna < numColumnas; columna++) {
                clase[fila][columna] = sc.next();
            }
        }

        for (int fila=0;  fila<numFilas; fila++) {
            String nom = sc.next();
            if (nom.equals(clase[fila][0])) {
                System.out.println("left");
            } else  {
                System.out.println("right");
            }

            //Descartar el resto de nombres
            for (int col=1; col<numColumnas; col++) {
                sc.next();
            }
        }

    }
}