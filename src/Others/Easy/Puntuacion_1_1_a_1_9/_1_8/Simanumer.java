package Others.Easy.Puntuacion_1_1_a_1_9._1_8;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * Problema: Simanumer (conteo de numeros telefonicos por prefijo).
 *
 * Planteamiento general:
 * - Se construye un Trie en base 10 ('0'..'9') con los n numeros registrados.
 * - Cada nodo almacena cuantos numeros pasan por ese prefijo (count).
 * - Responder una consulta consiste en recorrer los digitos del prefijo en O(|P|):
 *   si falta una rama, el resultado es 0; en caso contrario, es el count del
 *   ultimo nodo alcanzado.
 *
 * Diseno y riesgos numericos/memoria:
 * - Se evitan objetos por nodo con Map/Character para reducir GC y overhead en
 *   Java 1.7. En su lugar se usan bloques de arrays primitivos en un pool
 *   (TriePool) que crece por demanda si n * d es grande.
 * - El conteo cabe holgadamente en int (y se usa int para ahorrar memoria).
 *
 * Complejidad:
 * - Tiempo: O(n * d + q * |P|).
 * - Espacio: O(n * d) en el peor caso de nodos del Trie.
 */
public class Simanumer {

    private static final class TriePool {
        private static final int BLOCK_SIZE = 1 << 16; // 65536 nodos por bloque

        private final ArrayList<int[][]> nextBlocks = new ArrayList<int[][]>();
        private final ArrayList<int[]> countBlocks = new ArrayList<int[]>();
        private int size = 0;

        TriePool() {
            allocateBlock();
            size = 1; // Nodo 0 = raiz
        }

        private void allocateBlock() {
            int[][] next = new int[BLOCK_SIZE][10];
            for (int i = 0; i < BLOCK_SIZE; i++) {
                for (int d = 0; d < 10; d++) {
                    next[i][d] = -1;
                }
            }
            nextBlocks.add(next);
            countBlocks.add(new int[BLOCK_SIZE]);
        }

        private int newNode() {
            int id = size++;
            int blockIdx = id / BLOCK_SIZE;
            if (blockIdx >= nextBlocks.size()) {
                allocateBlock();
            }
            return id;
        }

        private int getNext(int node, int digit) {
            return nextBlocks.get(node / BLOCK_SIZE)[node % BLOCK_SIZE][digit];
        }

        private void setNext(int node, int digit, int child) {
            nextBlocks.get(node / BLOCK_SIZE)[node % BLOCK_SIZE][digit] = child;
        }

        private int getCount(int node) {
            return countBlocks.get(node / BLOCK_SIZE)[node % BLOCK_SIZE];
        }

        private void incrementCount(int node) {
            countBlocks.get(node / BLOCK_SIZE)[node % BLOCK_SIZE]++;
        }

        /**
         * Inserta un numero completo actualizando el contador de cada prefijo.
         */
        void insert(String number) {
            int curr = 0;
            incrementCount(curr);
            for (int i = 0; i < number.length(); i++) {
                int d = number.charAt(i) - '0';
                int next = getNext(curr, d);
                if (next == -1) {
                    next = newNode();
                    setNext(curr, d, next);
                }
                curr = next;
                incrementCount(curr);
            }
        }

        /**
         * Devuelve cuantos numeros registrados comienzan con 'prefix'.
         */
        int countPrefix(String prefix) {
            int curr = 0;
            for (int i = 0; i < prefix.length(); i++) {
                int d = prefix.charAt(i) - '0';
                int next = getNext(curr, d);
                if (next == -1) {
                    return 0;
                }
                curr = next;
            }
            return getCount(curr);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenSource(br, null);
        if (st == null) {
            return;
        }

        // Fase 1: Lectura de n e insercion de los numeros en el Trie.
        int n = Integer.parseInt(st.nextToken());
        TriePool trie = new TriePool();

        for (int i = 0; i < n; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            trie.insert(st.nextToken());
        }

        // Fase 2: Lectura de q y resolucion de consultas de prefijo.
        st = nextTokenSource(br, st);
        if (st == null) {
            return;
        }
        int q = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st = nextTokenSource(br, st);
            if (st == null) {
                break;
            }
            out.append(trie.countPrefix(st.nextToken())).append('\n');
        }

        // Fase 3: Salida en bloque.
        System.out.print(out.toString());
    }

    /**
     * Obtiene el siguiente token ignorando lineas vacias (compatible con Java 1.7).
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