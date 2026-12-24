package Others.Easy.Puntuacion_2_0_a_2_9._2_2;

/**
 * Guardar un TreeMap <Int, Int>  para mantener un mapa de frecuencias ordenado.
 * Llevar un contador de las personas y un acumulador para la suma de las edades.
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Tolfraedi {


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


    public static void main(String[] args) throws IOException {

        FR sc = new FR();

        int numCambios = sc.nextInt();
        TreeMap<Integer, Integer> mapa = new TreeMap<>();
        int numPersonas = 0;
        long sumaEdades = 0;


        while (numCambios-- > 0) {
            String movimiento = sc.next();
            int edad = sc.nextInt();

            if (movimiento.equals("A")) {
                //Añadir persona
                numPersonas++;
                sumaEdades += edad;
                if (mapa.containsKey(edad)) {
                    mapa.put(edad, mapa.get(edad)+1);
                } else {
                    mapa.put(edad,1);
                }
            } else {
                //Eliminar persona
                numPersonas--;
                sumaEdades -= edad;
                mapa.put(edad, mapa.get(edad)-1);
                if (mapa.get(edad) == 0) {
                    mapa.remove(edad);
                }
            }

            if (numPersonas == 0) {
                System.out.println("-1 -1 -1");
            } else {
                int masJoven = mapa.firstKey();
                int masViejo = mapa.lastKey();
                double mediaEdad = (double)sumaEdades/numPersonas;
                System.out.printf("%d %d %.6f\n",masJoven, masViejo, mediaEdad);
            }



        }

    }
}
