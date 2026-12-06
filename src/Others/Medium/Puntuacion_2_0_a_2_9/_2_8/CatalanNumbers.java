package Others.Medium.Puntuacion_2_0_a_2_9._2_8;

import java.math.BigInteger;
import java.util.Scanner;

public class CatalanNumbers {

    public static void main(String[] args) {
        int limite = 5000;
        BigInteger[] catalan = calcularCatalanHasta(limite);

        Scanner sc = new Scanner(System.in);
        int numCasos = sc.nextInt();

        while (numCasos-- > 0) {
            int num = sc.nextInt();
            System.out.println(catalan[num]);
        }

    }

    public static BigInteger[] calcularCatalanHasta(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El límite debe ser mayor o igual que 0.");
        }

        BigInteger[] c = new BigInteger[n + 1];
        c[0] = BigInteger.ONE;

        for (int i = 0; i < n; i++) {
            BigInteger numerador = BigInteger.valueOf(2L * (2L * i + 1L));
            BigInteger denominador = BigInteger.valueOf(i + 2L);

            // C(i+1) = C(i) * 2 * (2i + 1) / (i + 2)
            // La división siempre es exacta en los números de Catalan
            c[i + 1] = c[i].multiply(numerador).divide(denominador);
        }

        return c;
    }
}