package Others.Easy.Puntuacion_1_1_a_1_9._1_6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * Problema: Ordenacion multicriterio de cartas (Card Database).
 *
 * Planteamiento general:
 * - Cada carta se parsea en 4 campos separados por ", ":
 *   nombre, id (8 digitos, puede tener ceros a la izquierda), tipo [- subtipo] y fecha.
 * - El tipo y subtipo se codifican como dos rangos enteros (typeRank, subtypeRank)
 *   segun la jerarquia exacta del enunciado para comparar en O(1).
 * - Se lee el orden de prioridades (nafn, id, flokkur, dagsetning) y se ordena
 *   el arreglo con Arrays.sort + Comparator dinamico.
 *
 * Riesgos y casos borde:
 * - Ceros a la izquierda en el ID: se parsea con Long.parseLong para ordenar por
 *   valor numerico ascendente y no lexicograficamente.
 * - Subtipos repetidos entre clases (p. ej., Bodunar en Skrimsli y Galdur):
 *   se resuelven con un mapa anidado (tipo -> (subtipo -> rango)).
 * - Lectura de lineas con espacios: se usa BufferedReader.readLine() (no nextToken()
 *   sobre la linea completa) para conservar nombres con espacios internos.
 *
 * Complejidad:
 * - Tiempo: O(N log N) para ordenar, O(N) para parseo y salida.
 * - Espacio: O(N) para almacenar las cartas.
 */
public class CardsSorting {

    private static final class Card {
        final String name;
        final long id;
        final int typeRank;
        final int subtypeRank;
        final String date;

        Card(String name, long id, int typeRank, int subtypeRank, String date) {
            this.name = name;
            this.id = id;
            this.typeRank = typeRank;
            this.subtypeRank = subtypeRank;
            this.date = date;
        }
    }

    private static final Map<String, Integer> TYPE_ORDER = new HashMap<String, Integer>();
    private static final Map<String, Map<String, Integer>> SUBTYPE_ORDER =
            new HashMap<String, Map<String, Integer>>();

    static {
        // Fase 0: Registro de la jerarquia exacta de tipos y subtipos.
        registerType("Skrimsli", 0, new String[] {
                "Venjulegt", "Ahrifa", "Bodunar", "Samruna",
                "Samstillt", "Thaeo", "Penduls", "Tengis"
        });
        registerType("Galdur", 1, new String[] {
                "Venjulegur", "Bunadar", "Svida", "Samfelldur",
                "Bodunar", "Hradur"
        });
        registerType("Gildra", 2, new String[] {
                "Venjuleg", "Samfelld", "Mot"
        });
        registerType("Annad", 3, new String[0]);
    }

    private static void registerType(String type, int rank, String[] subtypes) {
        TYPE_ORDER.put(type, Integer.valueOf(rank));
        Map<String, Integer> subMap = new HashMap<String, Integer>();
        for (int i = 0; i < subtypes.length; i++) {
            subMap.put(subtypes[i], Integer.valueOf(i));
        }
        SUBTYPE_ORDER.put(type, subMap);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Fase 1: Lectura de N (saltando posibles lineas vacias).
        String line = nextNonEmptyLine(br);
        if (line == null) {
            return;
        }
        int n = Integer.parseInt(line.trim());

        // Fase 2: Parseo de cada carta.
        Card[] cards = new Card[n];
        for (int i = 0; i < n; i++) {
            String cardLine = nextNonEmptyLine(br);
            if (cardLine == null) {
                break;
            }
            cards[i] = parseCard(cardLine);
        }

        // Fase 3: Lectura del orden de criterios.
        String orderLine = nextNonEmptyLine(br);
        if (orderLine == null) {
            return;
        }
        final String[] criteria = new String[4];
        StringTokenizer st = new StringTokenizer(orderLine);
        int k = 0;
        while (st.hasMoreTokens() && k < 4) {
            criteria[k++] = st.nextToken().trim();
        }

        // Fase 4: Ordenacion multicriterio con desempate en cascada.
        Arrays.sort(cards, new Comparator<Card>() {
            @Override
            public int compare(Card a, Card b) {
                for (int i = 0; i < criteria.length; i++) {
                    String key = criteria[i];
                    if (key == null) {
                        continue;
                    }
                    int cmp = 0;
                    if ("nafn".equals(key)) {
                        cmp = a.name.compareTo(b.name);
                    } else if ("id".equals(key)) {
                        if (a.id < b.id) {
                            cmp = -1;
                        } else if (a.id > b.id) {
                            cmp = 1;
                        }
                    } else if ("flokkur".equals(key)) {
                        if (a.typeRank != b.typeRank) {
                            cmp = (a.typeRank < b.typeRank) ? -1 : 1;
                        } else if (a.subtypeRank != b.subtypeRank) {
                            cmp = (a.subtypeRank < b.subtypeRank) ? -1 : 1;
                        }
                    } else if ("dagsetning".equals(key)) {
                        cmp = a.date.compareTo(b.date);
                    }
                    if (cmp != 0) {
                        return cmp;
                    }
                }
                return 0;
            }
        });

        // Fase 5: Impresion de los nombres en el orden resultante.
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            out.append(cards[i].name).append('\n');
        }
        System.out.print(out.toString());
    }

    private static Card parseCard(String rawLine) {
        // Formato esperado: "<name>, <id>, <type[ - subtype]>, <yyyy-mm-dd>"
        String[] parts = rawLine.split(", ");
        String name = parts[0].trim();
        long id = Long.parseLong(parts[1].trim());
        String typeField = parts[2].trim();
        String date = parts[3].trim();

        int sep = typeField.indexOf(" - ");
        String type;
        int subtypeRank = -1;

        if (sep == -1) {
            type = typeField;
        } else {
            type = typeField.substring(0, sep).trim();
            String subtype = typeField.substring(sep + 3).trim();
            Map<String, Integer> subMap = SUBTYPE_ORDER.get(type);
            if (subMap != null && subMap.containsKey(subtype)) {
                subtypeRank = subMap.get(subtype).intValue();
            }
        }

        Integer tRankObj = TYPE_ORDER.get(type);
        int typeRank = (tRankObj != null) ? tRankObj.intValue() : Integer.MAX_VALUE;

        return new Card(name, id, typeRank, subtypeRank, date);
    }

    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().length() > 0) {
                return line;
            }
        }
        return null;
    }
}