package Others.Easy.Puntuacion_1_1_a_1_9._1_8;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class KnightsMove {

    public static class Casilla {
        int fila;
        int columna;

        Casilla(int fila, int columna) {
            this.fila=fila;
            this.columna = columna;
        }
    }

    public static void main(String[] args) {
        // Inicializamos Scanner para leer la entrada estándar
        Scanner sc = new Scanner(System.in);

        int[][] saltos = { {2,1},{1,2}, {2,-1},{-1,2}, {-2,1},{1,-2}, {-2,-1},{-1,-2} };

        // Leer los datos
        String casillaInicial = sc.next();
        int[][] tablero = new int[8][8];

        int fila = filaCasilla(casillaInicial);
        int columna = columnaCasilla(casillaInicial);


            pq.add(nc);
            tablero[nc.fila][nc.columna] = nc.numSaltos;

            while (!pq.isEmpty()) {

                Casilla c = pq.poll();

                for (int[] d : saltos) {
                    int nuevaFila = c.fila + d[0];
                    int nuevaCol = c.columna + d[1];

                    if (nuevaFila >= 0 && nuevaFila <8 && nuevaCol >=0 && nuevaCol < 8) {
                        if (tablero[nuevaFila][nuevaCol] > c.numSaltos+1 || tablero[nuevaFila][nuevaCol] == -1) {
                            tablero[nuevaFila][nuevaCol] = c.numSaltos+1;
                            pq.add( new Casilla(nuevaFila, nuevaCol, c.numSaltos+1));
                        }
                    }

                }

            }

            // Buscar las casillas más alejadas
            int masAlejada = -1;
            ArrayList<Casilla> lista = new ArrayList<>();
            for (int i=0; i<8; i++) {
                for (int j=0; j<8; j++) {
                    if (tablero[i][j] > masAlejada) {
                        lista.clear();
                        masAlejada = tablero[i][j];
                        lista.add( new Casilla(i,j,tablero[i][j]));
                    } else if (tablero[i][j] == masAlejada) {
                        lista.add( new Casilla(i,j,tablero[i][j]));
                    }
                }
            }

            // Mostrar el resultado
            System.out.print(lista.get(0).numSaltos);
            for (Casilla c : lista) {
                System.out.print(" " + casillaColumna(c.columna) + casillaFila(c.fila));
            }
            System.out.println();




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
