package Others.Easy.Puntuacion_1_1_a_1_9._1_6;

/**
 * Usar una pila para implementar la mochila
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;


public class Leidangur {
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

        String camino = sc.next();
        Stack<Character> mochila = new Stack<Character>();
        boolean muerto = false;

        for (int i=0; i<camino.length() && !muerto; i++) {
            char c = camino.charAt(i);

            if (c != '.') {
                switch(c) {
                    case 'p','g','o' : mochila.push(c);
                                        break;
                    case 'P','G','O': muerto = vaciarMochila(mochila, Character.toLowerCase(c));
                    break;

                }
            }

        }

        if (muerto) {
            System.out.println("Neibb");
        } else
        {
            int oro = 0;
            int dinero = 0;
            int joyas = 0;

            while (!mochila.isEmpty()) {
                char c = mochila.pop();
                if (c == 'g') oro++;
                else if (c == 'p') dinero++;
                else if (c == 'o') joyas++;
            }

            System.out.println(dinero);
            System.out.println(oro);
            System.out.println(joyas);
        }
    }

    private static boolean vaciarMochila(Stack<Character> mochila, char objeto) {
        boolean muerto = true;

        while (!mochila.isEmpty() && muerto) {
            char item = mochila.pop();
            if (objeto==item) muerto = false;
        }

        return muerto;
    }
}

