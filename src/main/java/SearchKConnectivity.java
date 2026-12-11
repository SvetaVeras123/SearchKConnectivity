import ru.leti.wise.task.graph.model.Edge;
import ru.leti.wise.task.graph.model.Graph;
import ru.leti.wise.task.graph.model.Vertex;
import ru.leti.wise.task.plugin.graph.GraphCharacteristic;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;


public class SearchKConnectivity implements GraphCharacteristic {

    private Graph graph;
    private int n; // количество вершин
    private Map<Integer, Integer> indexById;
    private boolean[][] adjacent; // матрица смежности исходного графа

    // Заполняет indexById и матрицу смежности
    private void buildAdjacency() {
        n = graph.getVertexList().size();
        indexById = new HashMap<Integer, Integer>();
        int index = 0;
        for (Vertex vertex : graph.getVertexList()) {
            indexById.put(vertex.getId(), index);
            index++;
        }

        adjacent = new boolean[n][n];
        for (Edge edge : graph.getEdgeList()) {
            int a = indexById.get(edge.getSource());
            int b = indexById.get(edge.getTarget());
            if (a != b) {
                adjacent[a][b] = true;
                adjacent[b][a] = true;
            }
        }
    }

    // Строит матрицу пропускных способностей сети с разделенными вершинами
    private int[][] buildNetwork(int s, int t) {
        int[][] capacity = new int[2 * n][2 * n];
        int INF = n;
        for (int i = 0; i < n; i++) {
            if (i == s || i == t)
                capacity[2 * i][2 * i + 1] = INF;
            else
                capacity[2 * i][2 * i + 1] = 1;
            for (int j = 0; j < n; j++) {
                if (adjacent[i][j])
                    capacity[2 * i + 1][2 * j] = INF;
            }
        }
        return capacity;
    }

    // Ищет в остаточной сети путь из source в sink обходом в ширину
    // Заполняет parent[] и возвращает true, если путь найден
    private boolean bfs(int[][] network, int source, int sink, int[] parent) {
        for (int i = 0; i < parent.length; i++)
            parent[i] = -1;
        parent[source] = source;
        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(source);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int next = 0; next < network.length; next++) {
                if (parent[next] == -1 && network[current][next] > 0) {
                    parent[next] = current;
                    if (next == sink)
                        return true;
                    queue.add(next);
                }
            }
        }
        return false;
    }

    // Ищет максимальный поток между вершинами s и t (кол-во верщинно-непересекающихся путей)
    private int maxFlow(int s, int t) {
        int[][] network = buildNetwork(s, t);
        int source = 2 * s + 1;
        int sink = 2 * t;
        int[] parent = new int[2 * n];
        int flow = 0;

        while (bfs(network, source, sink, parent)) {
            for (int v = sink; v != source; v = parent[v]) {
                network[parent[v]][v] -= 1;
                network[v][parent[v]] += 1;
            }
            flow += 1;
        }
        return flow;
    }

    @Override
    public int run(Graph graph) {
        this.graph = graph;
        buildAdjacency();
        if (n == 0)
            return 0;

        int result = n - 1;
        for (int s = 0; s < n; s++) {
            for (int t = s + 1; t < n; t++) {
                if (!adjacent[s][t]) {
                    result = Math.min(result, maxFlow(s, t));
                }
            }
        }
        return result;
    }
}