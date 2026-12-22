package Others.Easy.Puntuacion_2_0_a_2_9._2_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class CombinatorialStanleyCup {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        long n = Long.parseLong(st.nextToken());
        System.out.println(countOddBinomialCoefficients(n));
    }

    /**
     * Calcula el número de coeficientes binomiales impares en (x + y)^n.
     *
     * Por el teorema de Lucas módulo 2, C(n, k) es impar si y solo si cada bit
     * encendido en k está también encendido en n. Existen 2^popcount(n) valores
     * válidos para k.
     */
    private static BigInteger countOddBinomialCoefficients(long n) {
        if (n < 0L) {
            return BigInteger.ZERO;
        }
        int setBits = Long.bitCount(n);
        return BigInteger.ONE.shiftLeft(setBits);
    }

    /**
     * Obtiene el siguiente token de la entrada estándar ignorando líneas vacías,
     * compatible con Java 1.7.
     */
    private static StringTokenizer nextTokenSource(BufferedReader br, StringTokenizer current)
            throws IOException {
        while (current == null || !current.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            String trimmed = line.trim();
            if (trimmed.length() > 0) {
                current = new StringTokenizer(trimmed);
            }
        }
        return current;
    }
}