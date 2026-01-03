import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;


public class GraphBFS {
    private Map<Integer, List<Integer>> adj = new HashMap<>();

    public void addEdge(int u, int v) {
        adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        // if undirected graph: also add reverse edge
        adj.computeIfAbsent(v, k -> new ArrayList<>());
    }

    public List<Integer> bfs(int start) {
        List<Integer> visitedOrder = new ArrayList<>();
        if (!adj.containsKey(start)) return visitedOrder;

        Set<Integer> vis = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        vis.add(start);
        while (!q.isEmpty()) {
            int u = q.poll();
            visitedOrder.add(u);
            List<Integer> neighbors = adj.getOrDefault(u, Collections.emptyList());
            for (int v : neighbors) {
                if (!vis.contains(v)) {
                    vis.add(v);
                    q.add(v);
                }
            }
        }
        return visitedOrder;
    }

    // sample graph for quick testing
    public static GraphBFS sampleGraph() {
        GraphBFS g = new GraphBFS();
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(4, 6);
        return g;
    }
}
