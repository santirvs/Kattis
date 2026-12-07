package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.util.Scanner;

public class Natrij {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String horaActual = sc.nextLine();
        String horaFinal = sc.nextLine();


        int segActual = aSegundos(horaActual);
        int segFinal = aSegundos(horaFinal);

        if (segFinal <= segActual) {
            segFinal += (24 * 60 * 60);
        }

        int segundos = segFinal - segActual;

        System.out.println(aFormatoHora(segundos));
    }

    private static String aFormatoHora(int segundos) {
        String resultado = "";

        int horas = segundos / (60*60);
        int minutos = (segundos % (60*60)) / 60;
        segundos = segundos % 60;


        resultado = String.format("%02d:%02d:%02d", horas, minutos, segundos);

        return resultado;
    }

    private static int aSegundos(String horaActual) {
        int segundos = 0;
        String[] partes = horaActual.split(":");

        segundos += Integer.parseInt(partes[0])*60*60 + Integer.parseInt(partes[1])*60+ Integer.parseInt(partes[2]);

        return segundos;
    }




}
