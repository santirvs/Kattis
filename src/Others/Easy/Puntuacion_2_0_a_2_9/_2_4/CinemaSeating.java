package Others.Easy.Puntuacion_2_0_a_2_9._2_4;


import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class CinemaSeating {

    static class FR_Int {
        private InputStream in = System.in;
        private byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;   // Fin de archivo
            }
            return buffer[head++];
        }

        public int nextInt() throws IOException {
            int c = read();
            // Ignorar espacios en blanco o saltos de línea (ASCII <= 32)
            while (c != -1 && c <= 32) {
                c = read();
            }

            if (c == -1) return -1; // EOF
            boolean negativo = false;
            if (c == '-') {
                negativo = true;
                c = read();
            }
            int res = 0;
            // Construir el número mientras el carácter sea visible (> 32)
            while (c > 32) {
                res = res * 10 + (c - '0');
                c = read();
            }
            return negativo ? -res : res;
        }
    }



    public static void main(String[] args) throws IOException {
        FR_Int sc = new FR_Int();

        int[][]direcciones = {
                {-1,-1} , {-1,0}    , {-1,1},
                { 0,-1} ,             { 0,1},
                { 1,-1} , { 1,0}     ,{ 1,1}
        };

        //Leer el tamaño de la sala
        int filas = sc.nextInt();
        int columnas = sc.nextInt();

        boolean[][] sala = new boolean[filas][columnas];
        int[] resultado = new int[9];

        //Leer las reservas
        int numReservas = sc.nextInt();
        while (numReservas-- > 0) {
            int fila = sc.nextInt()-1;
            int columna = sc.nextInt()-1;
            sala[fila][columna] = true;
        }

        //Contabilizar las butacas ocupadas
        for (int fila = 0; fila < filas; fila++) {
            for (int columna =0; columna < columnas ; columna ++) {

                if (sala[fila][columna]) {
                    int numVecinos = 0;

                    for (int dir = 0; dir < direcciones.length; dir++) {
                        int nFila = fila + direcciones[dir][0];
                        int nColumna = columna + direcciones[dir][1];

                        if (nFila >= 0 && nFila < filas && nColumna >= 0 && nColumna < columnas) {
                            if (sala[nFila][nColumna]) numVecinos++;
                        }
                    }
                    resultado[numVecinos]++;
                }
            }
        }

        //Mostrar el resultado
        for (int i=0; i<9; i++) {
            if (i!=0) System.out.print(" ");
            System.out.print(resultado[i]);
        }
        System.out.println();


    }
}