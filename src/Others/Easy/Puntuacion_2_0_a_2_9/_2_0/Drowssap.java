package Others.Easy.Puntuacion_2_0_a_2_9._2_0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Drowssap {

    // Máscaras de 20 bits y 40 bits (usamos 'L' para trabajar en 64 bits con long)
    private static final long MASK_20 = 0xfffffL;
    private static final long MASK_40 = 0xffffffffffL;

    // Constantes exactas del algoritmo original
    private static final long CONST_OR   = 0xaaaaaL; // 10101010101010101010 en binario (10 bits activos)
    private static final long CONST_XOR1 = 0xc21f3L;
    private static final long CONST_XOR2 = 0xbf83fL;

    /**
     * Rotación circular a la derecha en un espacio de 20 bits.
     * Mueve 'amount' bits hacia la derecha y reintroduce los que salen por la izquierda.
     */
    private static long rotateRight(long msg, int amount) {
        return ((msg >>> amount) | (msg << (20 - amount))) & MASK_20;
    }

    /**
     * Inversa de rotateRight: rotación circular a la izquierda en 20 bits.
     * Usamos '>>>' (desplazamiento sin signo) para evitar arrastrar bits de signo.
     */
    private static long rotateLeft(long msg, int amount) {
        return ((msg << amount) | (msg >>> (20 - amount))) & MASK_20;
    }

    /**
     * Función original de transformación para verificar que el candidato encontrado
     * produce exactamente el resultado esperado.
     */
    private static long transform(long msg) {
        msg = msg & MASK_40;

        long a = msg & MASK_20;
        a = rotateRight(a, 6);
        a = a ^ CONST_XOR1;
        a = a | CONST_OR;

        long b = (msg >>> 20) & MASK_20;
        b = b ^ a;
        b = b | CONST_OR;
        b = b ^ CONST_XOR2;
        b = rotateRight(b, 6);

        a = a ^ b;

        return (a << 20) | b;
    }

    /**
     * Invierte la función transform(msg) reconstruyendo los bloques de 20 bits
     * de atrás hacia adelante y resolviendo la ambigüedad del operador OR.
     */
    private static long solve(long target) {
        // 1. Separar el resultado final de 40 bits en sus dos mitades de 20 bits
        long aFinal = (target >>> 20) & MASK_20;
        long bFinal = target & MASK_20;

        // 2. Deshacer el último paso:
        //    En transform: a_out = a_3 ^ b_4  y  b_out = b_4
        long b4 = bFinal;
        long a3 = aFinal ^ b4;

        // 3. Deshacer las operaciones reversibles en la rama de 'b':
        //    b4 = rotateRight(b3, 6)  =>  b3 = rotateLeft(b4, 6)
        long b3 = rotateLeft(b4, 6);
        //    b3 = b2 ^ 0xbf83f        =>  b2 = b3 ^ 0xbf83f
        long b2 = b3 ^ CONST_XOR2;

        // 4. Manejo de las operaciones no invertibles (OR con 0xaaaaa):
        //    Sabemos que:
        //      a3 = a2 | 0xaaaaa
        //      b2 = b1 | 0xaaaaa
        //    En cualquier posición donde 0xaaaaa tiene un '0', el bit original de a2 (o b1)
        //    se conservó intacto. En las 10 posiciones donde 0xaaaaa tiene un '1',
        //    el bit original pudo haber sido 0 o 1.
        //
        //    Por tanto, como mínimo necesitamos que los bits donde 0xaaaaa vale '0'
        //    coincidan con a3 y b2 (y podemos elegir 0 para todos los bits ambiguos
        //    de forma directa, o iterar sobre las 2^10 = 1024 combinaciones).

        // Identificamos las 10 posiciones de bits donde CONST_OR tiene un 1
        int[] ambiguousBitPositions = new int[10];
        int count = 0;
        for (int bit = 0; bit < 20; bit++) {
            if (((CONST_OR >>> bit) & 1L) == 1L) {
                ambiguousBitPositions[count++] = bit;
            }
        }

        // Base fija: limpiamos los bits donde CONST_OR vale 1 (poniéndolos a 0)
        // y mantenemos los bits conocidos donde CONST_OR vale 0.
        long a2Base = a3 & (~CONST_OR) & MASK_20;
        long b1Base = b2 & (~CONST_OR) & MASK_20;

        // Iteramos sobre las 1024 (2^10) posibilidades de los bits ocultos de a2.
        // (Para b1 ni siquiera hace falta iterar: basta con b1Base, ya que al hacer
        //  b1Base | CONST_OR se recupera b2 de forma garantizada).
        int totalCombinations = 1 << 10; // 1024
        for (int mask = 0; mask < totalCombinations; mask++) {
            long a2Candidate = a2Base;

            // Rellenamos las 10 posiciones ambiguas según los bits de 'mask'
            for (int i = 0; i < 10; i++) {
                if (((mask >>> i) & 1) == 1) {
                    a2Candidate |= (1L << ambiguousBitPositions[i]);
                }
            }

            // Deshacemos el resto de la rama 'a' para obtener los 20 bits bajos originales (a0):
            // a2 = a1 ^ 0xc21f3         =>  a1 = a2 ^ 0xc21f3
            long a1 = a2Candidate ^ CONST_XOR1;
            // a1 = rotateRight(a0, 6)   =>  a0 = rotateLeft(a1, 6)
            long a0 = rotateLeft(a1, 6);

            // Deshacemos el inicio de la rama 'b' para obtener los 20 bits altos originales (b0):
            // b1 = b0 ^ a3              =>  b0 = b1 ^ a3
            long b0 = b1Base ^ a3;

            // Reconstruimos el mensaje original de 40 bits
            long msgCandidate = (b0 << 20) | a0;

            // Verificamos con la función original antes de devolver
            if (transform(msgCandidate) == target) {
                return msgCandidate;
            }
        }

        return -1L; // No debería ocurrir si la entrada es válida
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line = reader.readLine();
        if (line != null && line.trim().length() > 0) {
            long target = Long.parseLong(line.trim());
            long answer = solve(target);
            System.out.println(answer);
        }
    }
}