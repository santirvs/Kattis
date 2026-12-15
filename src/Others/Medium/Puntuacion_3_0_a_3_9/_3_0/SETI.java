package Others.Medium.Puntuacion_3_0_a_3_9._3_0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SETI {

    // Convierte un carácter transcrito ('*', 'a'..'z') a su valor numérico en [0..26]
    private static int charToValue(char c) {
        if (c == '*') {
            return 0;
        }
        return (c - 'a') + 1;
    }

    // Normaliza un entero cualquiera al rango [0, mod - 1]
    private static long modNorm(long val, long mod) {
        long res = val % mod;
        if (res < 0) {
            res += mod;
        }
        return res;
    }

    // Exponenciación modular rápida: (base ^ exp) mod mod
    private static long modPow(long base, long exp, long mod) {
        long result = 1L;
        long b = modNorm(base, mod);
        long e = exp;
        while (e > 0) {
            if ((e & 1L) == 1L) {
                result = (result * b) % mod;
            }
            b = (b * b) % mod;
            e >>= 1;
        }
        return result;
    }

    // Inverso multiplicativo de 'a' módulo el primo 'p' usando Fermat: a^(p-2) mod p
    private static long modInverse(long a, long p) {
        return modPow(modNorm(a, p), p - 2L, p);
    }

    /**
     * Construye la matriz aumentada de tamaño n x (n + 1) módulo p.
     * Fila i (0-based): coeficientes para x_0 .. x_{n-1} y resultado v_i en columna n.
     *
     * Nota: en la evaluación polinómica en el punto (i + 1) de grado j,
     * el coeficiente de x_j es ((i + 1) ^ j) mod p.
     */
    private static long[][] buildAugmentedMatrix(String s, long p) {
        int n = s.length();
        long[][] aug = new long[n][n + 1];

        for (int i = 0; i < n; i++) {
            long point = (i + 1L) % p;
            long power = 1L; // (i + 1)^0 mod p
            for (int j = 0; j < n; j++) {
                aug[i][j] = power;
                power = (power * point) % p;
            }
            aug[i][n] = charToValue(s.charAt(i)) % p;
        }

        return aug;
    }

    /**
     * Resuelve el sistema lineal A * x = b (mod p) mediante Gauss-Jordan.
     * Devuelve el vector x de longitud n.
     */
    private static long[] solveLinearModPrime(long[][] aug, long p) {
        int n = aug.length;

        for (int col = 0; col < n; col++) {
            // 1. Buscar una fila pivote con coeficiente distinto de 0 en la columna 'col'
            int pivotRow = -1;
            for (int row = col; row < n; row++) {
                if (aug[row][col] != 0L) {
                    pivotRow = row;
                    break;
                }
            }

            if (pivotRow == -1) {
                continue;
            }

            // 2. Intercambiar la fila actual con la fila pivote si es necesario
            if (pivotRow != col) {
                long[] temp = aug[col];
                aug[col] = aug[pivotRow];
                aug[pivotRow] = temp;
            }

            // 3. Normalizar la fila pivote para que el elemento en [col][col] sea 1 (mod p)
            long invPivot = modInverse(aug[col][col], p);
            for (int j = col; j <= n; j++) {
                aug[col][j] = (aug[col][j] * invPivot) % p;
            }

            // 4. Eliminar la variable 'col' en todas las demás filas (arriba y abajo)
            for (int row = 0; row < n; row++) {
                if (row != col && aug[row][col] != 0L) {
                    long factor = aug[row][col];
                    for (int j = col; j <= n; j++) {
                        long sub = (factor * aug[col][j]) % p;
                        aug[row][j] = modNorm(aug[row][j] - sub, p);
                    }
                }
            }
        }

        long[] x = new long[n];
        for (int i = 0; i < n; i++) {
            x[i] = modNorm(aug[i][n], p);
        }
        return x;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        // Leer número de casos de prueba T
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return;
            }
            line = line.trim();
            if (!line.isEmpty()) {
                st = new StringTokenizer(line);
            }
        }

        int testCases = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return;
                }
                line = line.trim();
                if (!line.isEmpty()) {
                    st = new StringTokenizer(line);
                }
            }

            long p = Long.parseLong(st.nextToken());

            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return;
                }
                line = line.trim();
                if (!line.isEmpty()) {
                    st = new StringTokenizer(line);
                }
            }

            String encoded = st.nextToken();

            long[][] aug = buildAugmentedMatrix(encoded, p);
            long[] message = solveLinearModPrime(aug, p);

            for (int i = 0; i < message.length; i++) {
                if (i > 0) {
                    out.append(' ');
                }
                out.append(message[i]);
            }
            out.append('\n');
        }

        System.out.print(out.toString());
    }
}