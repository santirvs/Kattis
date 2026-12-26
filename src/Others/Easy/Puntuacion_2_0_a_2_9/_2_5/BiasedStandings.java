package Others.Easy.Puntuacion_2_0_a_2_9._2_5;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BiasedStandings {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int numCasos = Integer.parseInt(st.nextToken());


        while (numCasos-- > 0) {
            br.readLine();  // Se ignora la linea anterior al caso

            st = new StringTokenizer(br.readLine());
            int numParticipantes = Integer.parseInt(st.nextToken());

            int[] lista = new int[numParticipantes];
            int index = 0;

            while (index < numParticipantes) {

                st = new StringTokenizer(br.readLine());
                st.nextToken();  // Ignorar el nombre

                int posicion = Integer.parseInt(st.nextToken());
                lista[index] = posicion;

                index++;
            }

            Arrays.sort(lista);

            long badness = 0;
            for (int i=0; i<numParticipantes; i++) {
                badness += Math.abs((i+1)-lista[i]);
            }

            System.out.println(badness);
        }
    }
}