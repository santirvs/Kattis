package Others.Easy.Puntuacion_2_0_a_2_9._2_4;

import java.util.Arrays;
import java.util.Scanner;

public class LightUp {

    public static char BOMBILLA = '?';
    public static char ERROR = 'E';
    public static char VACIA = '.';
    public static char ILUMINADA = '*';
    public static char PARED = 'X';

    public static int[][] direcciones = { {-1,0}, {1,0}, {0,-1}, {0,1}};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mida = sc.nextInt();
        sc.nextLine();

        char[][] matriz = new char[mida][mida];

        for (int i=0; i<mida; i++) {
            matriz[i] = sc.nextLine().toCharArray();
        }

        for (int fila=0; fila < mida; fila++) {
            for (int columna=0; columna < mida; columna++) {
                if (matriz[fila][columna] == BOMBILLA) {
                    //Marcar las casillas adyacentes
                    for (int dir=0; dir < direcciones.length; dir++) {
                        int nFila = fila + direcciones[dir][0];
                        int nColumna = columna + direcciones[dir][1];

                        if (nFila >= 0 && nFila < mida && nColumna >= 0 && nColumna < mida) {
                            int c = matriz[nFila][nColumna];
                            if (c >= '1' && c <= '4') {
                                matriz[nFila][nColumna]--;
                            } else if (c == '0') {
                                matriz[nFila][nColumna] = ERROR;
                            }
                        }
                    }
                    //Iluminar las celdas en las 4 direcciones
                    for (int dir=0; dir < direcciones.length; dir++) {
                        int nFila = fila + direcciones[dir][0];
                        int nColumna = columna + direcciones[dir][1];
                        while (nFila >= 0 && nFila < mida && nColumna >= 0 && nColumna < mida) {
                            char c = matriz[nFila][nColumna];
                            if (c == VACIA) {
                                matriz[nFila][nColumna] = ILUMINADA;
                            } else if (c == PARED ) {
                                //No continuar en esta dirección
                                break;
                            } else if (c == BOMBILLA) {
                                //Si llega a una bombilla, no continuar
                                matriz[nFila][nColumna] = ERROR;
                                break;
                            } else if (c == ERROR) {
                                //Si llega a una casilla de ERROR (un muro o una bombilla), no continuar
                                break;
                            } else if (c >= '0' && c <='4') {
                                //Si llega a una casilla de muro con restricción, no continuar
                                break;
                            }
                            //Siguiente casilla
                            nFila = nFila + direcciones[dir][0];
                            nColumna = nColumna + direcciones[dir][1];
                        }
                    }
                }
            }
        }

        //Revisar mapa.
        //No pueden haber casillas con ERROR ni vacías ni con un número que no sea 0
        boolean error = false;
        for (int fila=0; fila < mida && !error; fila++) {
            for (int columna = 0; columna < mida && !error; columna++) {
                char c = matriz[fila][columna];
                if (c == ERROR || c==VACIA || (c>='1' && c<='4') ) {
                    error = true;
                }
            }
        }

        //Mostrar el resultado
        if (error) System.out.println(0);
        else System.out.println(1);

        sc.close();
    }
}