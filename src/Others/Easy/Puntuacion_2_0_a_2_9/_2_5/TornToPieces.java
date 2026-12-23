package Others.Easy.Puntuacion_2_0_a_2_9._2_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class TornToPieces {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = nextNonEmptyLine(br);
        if (firstLine == null) {
            return;
        }

        int n = Integer.parseInt(firstLine.trim());

        // Lista de adyacencia no dirigida: estación -> conjunto de estaciones vecinas.
        Map<String, Set<String>> graph = new HashMap<String, Set<String>>();

        for (int i = 0; i < n; i++) {
            String line = nextNonEmptyLine(br);
            if (line == null) {
                return;
            }
            StringTokenizer st = new StringTokenizer(line);
            if (!st.hasMoreTokens()) {
                continue;
            }

            String station = st.nextToken();
            while (st.hasMoreTokens()) {
                String neighbor = st.nextToken();
                // Las conexiones son bidireccionales; añadimos ambas direcciones
                // y evitamos aristas repetidas con LinkedHashSet.
                addUndirectedEdge(graph, station, neighbor);
            }
        }

        String queryLine = nextNonEmptyLine(br);
        if (queryLine == null) {
            System.out.println("no route found");
            return;
        }

        StringTokenizer querySt = new StringTokenizer(queryLine);
        if (!querySt.hasMoreTokens()) {
            System.out.println("no route found");
            return;
        }
        String start = querySt.nextToken();

        if (!querySt.hasMoreTokens()) {
            System.out.println("no route found");
            return;
        }
        String end = querySt.nextToken();

        List<String> route = findRouteBFS(graph, start, end);
        if (route == null) {
            System.out.println("no route found");
            return;
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < route.size(); i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(route.get(i));
        }
        System.out.println(out.toString());
    }

    /**
     * Añade una conexión bidireccional entre u y v sin duplicar vecinos.
     */
    private static void addUndirectedEdge(Map<String, Set<String>> graph, String u, String v) {
        if (u.equals(v)) {
            return;
        }
        Set<String> adjU = graph.get(u);
        if (adjU == null) {
            adjU = new LinkedHashSet<String>();
            graph.put(u, adjU);
        }
        adjU.add(v);

        Set<String> adjV = graph.get(v);
        if (adjV == null) {
            adjV = new LinkedHashSet<String>();
            graph.put(v, adjV);
        }
        adjV.add(u);
    }

    /**
     * Busca una ruta entre start y end mediante BFS y reconstruye la secuencia
     * de estaciones usando un mapa de predecesores. Devuelve null si no existe.
     */
    private static List<String> findRouteBFS(
            Map<String, Set<String>> graph, String start, String end) {
        if (start.equals(end)) {
            List<String> single = new ArrayList<String>();
            single.add(start);
            return single;
        }

        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            return null;
        }

        Map<String, String> parent = new HashMap<String, String>();
        Queue<String> queue = new ArrayDeque<String>();

        parent.put(start, null);
        queue.add(start);

        boolean found = false;
        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(end)) {
                found = true;
                break;
            }

            Set<String> neighbors = graph.get(current);
            if (neighbors == null) {
                continue;
            }

            for (String next : neighbors) {
                if (!parent.containsKey(next)) {
                    parent.put(next, current);
                    queue.add(next);
                }
            }
        }

        if (!found) {
            return null;
        }

        // Reconstruir el camino desde end hacia start y luego invertirlo.
        List<String> path = new ArrayList<String>();
        for (String at = end; at != null; at = parent.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }

    /**
     * Lee la siguiente línea no vacía de la entrada estándar, compatible con Java 1.7.
     */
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