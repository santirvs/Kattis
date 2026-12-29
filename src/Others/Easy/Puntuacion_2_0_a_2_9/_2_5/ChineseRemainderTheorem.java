package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class ChineseRemainderTheorem {

    private static final class EgcdResult {
        final BigInteger g;
        final BigInteger x;
        final BigInteger y;

        EgcdResult(BigInteger g, BigInteger x, BigInteger y) {
            this.g = g;
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        int tCases = Integer.parseInt(st.nextToken());

        for (int tc = 0; tc < tCases; tc++) {
            st = nextTokenSource(br, st);
            BigInteger a = new BigInteger(st.nextToken());
            st = nextTokenSource(br, st);
            BigInteger n = new BigInteger(st.nextToken());
            st = nextTokenSource(br, st);
            BigInteger b = new BigInteger(st.nextToken());
            st = nextTokenSource(br, st);
            BigInteger m = new BigInteger(st.nextToken());

            // 1. Euclides extendido: g = gcd(n, m) = u*n + v*m
            EgcdResult eg = extGcd(n, m);
            BigInteger g = eg.g;

            // 2. Comprobar existencia: (a - b) debe ser divisible por g
            BigInteger diff = a.subtract(b);
            if (!diff.mod(g).equals(BigInteger.ZERO)) {
                out.append("no solution\n");
                continue;
            }

            // 3. k = lcm(n, m) = (n / g) * m
            BigInteger nDivG = n.divide(g);
            BigInteger mDivG = m.divide(g);
            BigInteger k = nDivG.multiply(m);

            // 4. Resolver (n/g) * t = (b - a) / g  (mod m/g)
            BigInteger diffDivG = b.subtract(a).divide(g);
            BigInteger inv = eg.x.mod(mDivG);
            BigInteger t = diffDivG.multiply(inv).mod(mDivG);

            // 5. x = (a + n * t) mod k en [0, k - 1]
            BigInteger x = a.add(n.multiply(t)).mod(k);

            out.append(x.toString()).append(' ').append(k.toString()).append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Algoritmo de Euclides extendido iterativo en BigInteger.
     */
    private static EgcdResult extGcd(BigInteger a, BigInteger b) {
        BigInteger oldR = a;
        BigInteger r = b;
        BigInteger oldS = BigInteger.ONE;
        BigInteger s = BigInteger.ZERO;
        BigInteger oldT = BigInteger.ZERO;
        BigInteger t = BigInteger.ONE;

        while (r.signum() != 0) {
            BigInteger[] qr = oldR.divideAndRemainder(r);
            BigInteger q = qr[0];

            oldR = r;
            r = qr[1];

            BigInteger tmpS = oldS.subtract(q.multiply(s));
            oldS = s;
            s = tmpS;

            BigInteger tmpT = oldT.subtract(q.multiply(t));
            oldT = t;
            t = tmpT;
        }

        return new EgcdResult(oldR, oldS, oldT);
    }

    /**
     * Obtiene el siguiente token ignorando líneas vacías, compatible con Java 1.7.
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