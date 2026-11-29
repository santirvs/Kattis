package Others.Easy.Puntuacion_2_0_a_2_9._2_3;

/*
    Entrada de 100.000 palabras --> Fast Reader
    Usar un TreeMap <String, Int> como contador de frecuencias
 */

import java.io.*;
import java.util.*;

public class WordFrequency {

    static class FR {
        BufferedReader br;
        StringTokenizer st;

        public FR() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null; // Manejo de EOF
                    st = new StringTokenizer(line);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        float nextFloat() {
            return Float.parseFloat(next());
        }

        String nextLine() {
            String str = "";
            try {
                if (st != null && st.hasMoreElements()) {
                    str = st.nextToken("\n");
                } else {
                    str = br.readLine();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return str;
        }
    }

    static class Palabra implements Comparable<Palabra> {
        int numApariciones;
        String palabra;

        Palabra(String palabra, int numApariciones) {
            this.palabra = palabra;
            this.numApariciones = numApariciones;

        }

        @Override
        public int compareTo(Palabra o) {
            if (this.numApariciones == o.numApariciones) return this.palabra.compareTo(o.palabra);
            else return Integer.compare(o.numApariciones, this.numApariciones);
        }
    }

    public static void main(String[] args) {
        FR sc = new FR();

        int numPalabras = sc.nextInt();
        int maxPalabrasSalida = sc.nextInt();
        int longitudMinima = sc.nextInt();

        HashMap<String, Integer> diccionario = new HashMap<>();

        while (numPalabras-- > 0) {
            String palabra = sc.next();

            if (palabra.length() >= longitudMinima) {

                if (diccionario.containsKey(palabra)) {
                    diccionario.put(palabra, diccionario.get(palabra)+1);
                } else {
                    diccionario.put(palabra, 1);
                }
            }
        }

        //Quedarnos con las maxPalabrasSalida más frecuentes
        ArrayList<Palabra> lista = new ArrayList<>();
        for (Map.Entry<String, Integer> e : diccionario.entrySet()) {
            Palabra p = new Palabra (e.getKey(), e.getValue());
            lista.add(p);
        }

        Collections.sort(lista);

        for(int i=0; i<maxPalabrasSalida; i++) {
            Palabra p = lista.get(i);
            System.out.println(p.palabra + " " + p.numApariciones);
        }



    }


}
