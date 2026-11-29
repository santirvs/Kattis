package Others.Easy.Puntuacion_1_1_a_1_9._1_9;

/**
 * Eficiencia = velocidad / rateFuel
 * RateFuel = fuel / tiempo
 *
 * Datos:
 * - distancia
 * - velocidad
 * - fuel
 *
 * Eficiencia = velocidad * tiempo / fuel
 * Eficiencia = (distancia / tiempo) * tiempo / fuel
 * Eficiencia = distancia / fuel
 */


import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;


public class SpaceRace {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in).useLocale(Locale.UK);

        //Leer los datos
        int numCoches = sc.nextInt();
        double distancia = sc.nextDouble();

        String mejorPiloto = "";
        double mejorEficiencia = 0.0;

        while (numCoches-- > 0) {
            String piloto = sc.next();
            sc.next();  // velocidad, ignorar
            double fuel = sc.nextDouble();
            double eficiencia = distancia / fuel;
            if (eficiencia > mejorEficiencia) {
                mejorPiloto = piloto;
                mejorEficiencia = eficiencia;
            }
        }

        System.out.println(mejorPiloto);

        sc.close();
    }
}

