package Others.Easy.Puntuacion_1_1_a_1_9._1_5;


import java.util.HashMap;
import java.util.Scanner;

public class DuLL {

    static class Programa {
        int tamanyo;
        String librerias;

        Programa(int tamanyo, String librerias) {
            this.tamanyo = tamanyo;
            this.librerias = librerias;
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numDLLs = sc.nextInt();

        while (numDLLs > 0) {
            int numProgramas = sc.nextInt();
            int numTransiciones = sc.nextInt();

            int[] tamanyoDLLs = new int[numDLLs];
            for (int i = 0; i < numDLLs; i++) {
                tamanyoDLLs[i] = sc.nextInt();
            }

            Programa[] programas = new Programa[numProgramas];
            for (int i = 0; i < numProgramas; i++) {
                int tamanyo = sc.nextInt();
                String librerias = sc.next();
                programas[i] = new Programa(tamanyo, librerias);
            }

            int memoria = 0;
            int maxMemoria = 0;
            HashMap<String, Integer> dllsEnMemoria = new HashMap<>();

            for (int i = 0; i < numTransiciones; i++) {
                int transicion = sc.nextInt();
                if (transicion > 0) {
                    Programa p = programas[transicion - 1];
                    memoria += p.tamanyo;
                    for (int c = 0; c < p.librerias.length(); c++) {
                        String key = "" + p.librerias.charAt(c);

                        if (dllsEnMemoria.containsKey(key)) {
                            dllsEnMemoria.put(key, dllsEnMemoria.get(key) + 1);
                        } else {
                            dllsEnMemoria.put(key, 1);
                            memoria += tamanyoDLLs[key.charAt(0) - 'A'];
                        }
                    }
                } else {
                    //Descargar el programa de la memoria
                    Programa p = programas[-transicion - 1];
                    memoria -= p.tamanyo;
                    for (int c = 0; c < p.librerias.length(); c++) {
                        String key = "" + p.librerias.charAt(c);
                        int numCompartidos = dllsEnMemoria.get(key);

                        if (numCompartidos > 1) {
                            dllsEnMemoria.put(key, numCompartidos - 1);
                        } else {
                            dllsEnMemoria.remove(key);
                            memoria -= tamanyoDLLs[key.charAt(0) - 'A'];
                        }
                    }
                }

                maxMemoria = Math.max(maxMemoria, memoria);
            }

            System.out.println(maxMemoria);

            //Siguiente caso
            numDLLs = sc.nextInt();
        }
    }
}
