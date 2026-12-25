package Others.Medium.Puntuacion_3_0_a_3_9._3_7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PolishNotation {

    /**
     * Nodo del AST para expresiones en notación prefija (polaca).
     * Puede representar:
     * - Una constante entera (isConstant = true)
     * - Una variable de una letra (varName != null)
     * - Un operador binario con hijos left y right (op != 0)
     */
    private static final class Node {
        private final boolean isConstant;
        private final int value;
        private final char op; // '+', '-', '*' o 0 si es hoja
        private final String varName;
        private final Node left;
        private final Node right;

        private Node(int value) {
            this.isConstant = true;
            this.value = value;
            this.op = 0;
            this.varName = null;
            this.left = null;
            this.right = null;
        }

        private Node(String varName) {
            this.isConstant = false;
            this.value = 0;
            this.op = 0;
            this.varName = varName;
            this.left = null;
            this.right = null;
        }

        private Node(char op, Node left, Node right) {
            this.isConstant = false;
            this.value = 0;
            this.op = op;
            this.varName = null;
            this.left = left;
            this.right = right;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        String line;
        int caseNum = 0;

        while ((line = br.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.length() == 0) {
                continue;
            }

            caseNum++;
            StringTokenizer st = new StringTokenizer(trimmed);
            Node root = parseNode(st);
            Node simplified = simplify(root);

            out.append("Case ").append(caseNum).append(": ");
            appendPrefix(simplified, out);
            out.append('\n');
        }

        System.out.print(out.toString());
    }

    /**
     * Construye recursivamente el AST a partir de los tokens en preorden.
     */
    private static Node parseNode(StringTokenizer st) {
        String token = st.nextToken();

        if (isOperator(token)) {
            char op = token.charAt(0);
            Node left = parseNode(st);
            Node right = parseNode(st);
            return new Node(op, left, right);
        }

        // Si no es operador, es un entero constante o una variable de una letra.
        if (token.length() == 1 && Character.isLowerCase(token.charAt(0))) {
            return new Node(token);
        }

        int value = Integer.parseInt(token);
        return new Node(value);
    }

    /**
     * Simplifica el subárbol plegando únicamente subexpresiones sin variables.
     * No aplica identidades algebraicas con variables (p. ej. - x x o * 0 c).
     */
    private static Node simplify(Node node) {
        if (node.op == 0) {
            return node;
        }

        Node left = simplify(node.left);
        Node right = simplify(node.right);

        if (left.isConstant && right.isConstant) {
            int result = applyOp(node.op, left.value, right.value);
            return new Node(result);
        }

        // Si se mantuvo algún hijo igual, podemos devolver el nodo original;
        // si cambió alguno, creamos un nuevo nodo con los hijos simplificados.
        if (left == node.left && right == node.right) {
            return node;
        }
        return new Node(node.op, left, right);
    }

    private static int applyOp(char op, int a, int b) {
        if (op == '+') {
            return a + b;
        }
        if (op == '-') {
            return a - b;
        }
        return a * b;
    }

    private static boolean isOperator(String token) {
        if (token.length() != 1) {
            return false;
        }
        char c = token.charAt(0);
        return c == '+' || c == '-' || c == '*';
    }

    /**
     * Serializa el AST en notación prefija separando los símbolos por espacios.
     */
    private static void appendPrefix(Node node, StringBuilder sb) {
        if (node.op != 0) {
            sb.append(node.op).append(' ');
            appendPrefix(node.left, sb);
            sb.append(' ');
            appendPrefix(node.right, sb);
        } else if (node.isConstant) {
            sb.append(node.value);
        } else {
            sb.append(node.varName);
        }
    }
}