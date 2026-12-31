package Others.Easy.Puntuacion_1_1_a_1_9._1_9;

import java.io.IOException;
import java.util.Scanner;

public class BidEndalausBid {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        String horaInicio = sc.nextLine();
        String horaFinal = sc.nextLine();

        int minutosInicio = minutosHora(horaInicio);
        int minutosFinal = minutosHora(horaFinal);

        if (minutosFinal < minutosInicio) minutosFinal += 60*24;

        System.out.println(minutosFinal-minutosInicio);
    }

    private static int minutosHora(String hora) {
        String[] partes = hora.split(":");

        int resultado = Integer.parseInt(partes[0])*60 + Integer.parseInt(partes[1]);

        return resultado;
    }
}