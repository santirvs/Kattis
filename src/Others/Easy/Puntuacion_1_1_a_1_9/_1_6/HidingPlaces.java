package Others.Easy.Puntuacion_1_1_a_1_9._1_6;

import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class HidingPlaces {

    public static class Casilla implements Comparable<Casilla> {
        int fila;
        int columna;
        int numSaltos;

        Casilla(int fila, int columna, int numSaltos) {
            this.fila=fila;
            this.columna = columna;
            this.numSaltos = numSaltos;
        }


        @Override
        public int compareTo(@NotNull Casilla o) {
            return Integer.compare(this.numSaltos, o.numSaltos);
        }
    }

    public static void main(String[] args) {
        // Inicializamos Scanner para leer la entrada estándar
        Scanner sc = new Scanner(System.in);

        int[][] saltos = { {2,1},{1,2}, {2,-1},{-1,2}, {-2,1},{1,-2}, {-2,-1},{-1,2} };

        // Leer los datos
        int numCasos = sc.nextInt();
        while (numCasos-- > 0) {

            String casillaInicial = sc.next();
            int[][] tablero = new int[8][8];

            //Inicializar tablero a innaccesible
            for (int i=0; i<8; i++) {
                for (int j=0; j<8; j++) {
                    tablero[i][j] = -1;
                }
            }

            PriorityQueue<Casilla> pq = new PriorityQueue<>();
            pq.add(new Casilla(filaCasilla(casillaInicial), columnaCasilla(casillaInicial),0));

            while (!pq.isEmpty()) {

                Casilla c = pq.poll();

                for (po )

            }




        }

    }

    private static int columnaCasilla(String casilla) {
        int columna = casilla.charAt(0) - 'a';
        return columna;
    }

    private static int filaCasilla(String casilla) {
        int fila = Integer.parseInt(""+casilla.charAt(1))-1;
        return fila;
    }
}