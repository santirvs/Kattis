package Others.Medium.Puntuacion_3_0_a_3_9._3_0;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Arithmetic {

    private static final String[] OCT_TO_BIN3 = {
            "000", "001", "010", "011", "100", "101", "110", "111"
    };

    private static final char[] HEX_CHARS = {
            '0', '1', '2', '3', '4', '5', '6', '7',
            '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'
    };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) {
            return;
        }
        s = s.trim();
        if (s.isEmpty() || "0".equals(s)) {
            System.out.println("0");
            return;
        }

        // 1. Expandir cada dígito octal a 3 bits
        int len = s.length();
        StringBuilder bin = new StringBuilder(len * 3);
        for (int i = 0; i < len; i++) {
            bin.append(OCT_TO_BIN3[s.charAt(i) - '0']);
        }

        // 2. Agrupar de 4 bits de derecha a izquierda
        int bitLen = bin.length();
        int hexLen = (bitLen + 3) / 4;
        char[] hex = new char[hexLen];

        int bitIdx = bitLen - 1;
        for (int h = hexLen - 1; h >= 0; h--) {
            int val = 0;
            int weight = 1;
            for (int b = 0; b < 4 && bitIdx >= 0; b++, bitIdx--) {
                if (bin.charAt(bitIdx) == '1') {
                    val += weight;
                }
                weight <<= 1;
            }
            hex[h] = HEX_CHARS[val];
        }

        // 3. Omitir ceros a la izquierda
        int start = 0;
        while (start < hexLen - 1 && hex[start] == '0') {
            start++;
        }

        System.out.println(new String(hex, start, hexLen - start));
    }
}