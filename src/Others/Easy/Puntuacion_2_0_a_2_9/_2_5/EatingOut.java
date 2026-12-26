package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class EatingOut {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int numPlatos = Integer.parseInt(st.nextToken());
        int[] nums = new int[3];
        nums[0] = Integer.parseInt(st.nextToken());
        nums[1]  = Integer.parseInt(st.nextToken());
        nums[2]  = Integer.parseInt(st.nextToken());

        if (nums[0] + nums[1] + nums[2] <= 2 * numPlatos) {
            System.out.println("possible");
        } else {
            System.out.println("impossible");
        }




    }
}