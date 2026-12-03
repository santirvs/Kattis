package Others.Easy.Puntuacion_1_1_a_1_9._1_8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class KnightsMove {

    public static void main(String[] args) {
        // Inicializamos Scanner para leer la entrada estándar
        Scanner sc = new Scanner(System.in);

        int[][] saltos = { {2,1},{1,2}, {2,-1},{-1,2}, {-2,1},{1,-2}, {-2,-1},{-1,-2} };

        // Leer los datos
        String casillaInicial = sc.next();
        int[][] tablero = new int[8][8];

        int fila = filaCasilla(casillaInicial);
        int columna = columnaCasilla(casillaInicial);

        ArrayList<String> lista = new ArrayList<>();

        for (int i=0; i<saltos.length; i++) {
            int nFila = fila + saltos[i][0];
            int nColumna = columna + saltos[i][1];

            if (nFila >=0 && nFila <8 && nColumna >=0 && nColumna < 8) {
                lista.add ( casillaColumna(nColumna) + casillaFila(nFila));
            }
        }

        Collections.sort(lista);

        //Imprimir resultado
        for (String s : lista) {
            System.out.println(s);
        }


    }

    private static String casillaColumna(int columna) {
        return "" + (char)('a' + columna);
    }

    private static String casillaFila(int fila) {
        return "" + (8-fila);
    }

    private static int columnaCasilla(String casilla) {
        int columna = 7 - ('h' - casilla.charAt(0));
        return columna;
    }

    private static int filaCasilla(String casilla) {
        int fila = 8-Integer.parseInt(""+casilla.charAt(1));
        return fila;
    }
}
