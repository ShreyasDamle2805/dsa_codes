import java.util.*;

public class GraphAdvanced {
    private static Scanner sc = new Scanner(System.in);

    public static void run() {
        while (true) {
            System.out.println("\n--- Advanced Graph Algorithms Module ---");
            System.out.println("1) DFS Traversal");
            System.out.println("2) Topological Sort (DAG)");
            System.out.println("3) Dijkstra's Shortest Path");
            System.out.println("0) Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1: dfsDemo(); break;
                case 2: topoSortDemo(); break;
                case 3: dijkstraDemo(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ------------------- DFS -------------------
    private static void dfsDemo() {
        System.out.print("Enter number of nodes: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter number of edges: ");
        int m = Integer.parseInt(sc.nextLine().trim());

        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 1; i <= n; i++) graph.put(i, new ArrayList<>());

        System.out.println("Enter edges (u v) one per line:");
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            graph.get(u).add(v);
            graph.get(v).add(u); // Undirected
        }

        System.out.print("Enter starting node for DFS: ");
        int start = Integer.parseInt(sc.nextLine().trim());

        Set<Integer> visited = new HashSet<>();
        List<Integer> order = new ArrayList<>();
        dfs(graph, start, visited, order);
        System.out.println("DFS traversal order: " + order);
    }

    private static void dfs(Map<Integer, List<Integer>> graph, int node, Set<Integer> visited, List<Integer> order) {
        visited.add(node);
        order.add(node);
        for (int neighbor : graph.get(node)) {
            if (!visited.contains(neighbor)) dfs(graph, neighbor, visited, order);
        }
    }

    // ------------------- Topological Sort -------------------
    private static void topoSortDemo() {
        System.out.print("Enter number of nodes: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter number of edges: ");
        int m = Integer.parseInt(sc.nextLine().trim());

        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 1; i <= n; i++) graph.put(i, new ArrayList<>());

        System.out.println("Enter directed edges (u v) one per line:");
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            graph.get(u).add(v);
        }

        List<Integer> topoOrder = topoSort(graph, n);
        System.out.println("Topological Sort order: " + topoOrder);
    }

    private static List<Integer> topoSort(Map<Integer, List<Integer>> graph, int n) {
        int[] inDegree = new int[n+1];
        for (int u : graph.keySet()) {
            for (int v : graph.get(u)) inDegree[v]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) if (inDegree[i] == 0) q.add(i);

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.poll();
            order.add(node);
            for (int neighbor : graph.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) q.add(neighbor);
            }
        }
        return order;
    }

    // ------------------- Dijkstra -------------------
    private static void dijkstraDemo() {
        System.out.print("Enter number of nodes: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter number of edges: ");
        int m = Integer.parseInt(sc.nextLine().trim());

        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int i = 1; i <= n; i++) graph.put(i, new ArrayList<>());

        System.out.println("Enter edges (u v weight) one per line:");
        for (int i = 0; i < m; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            int w = Integer.parseInt(parts[2]);
            graph.get(u).add(new int[]{v, w});
            graph.get(v).add(new int[]{u, w}); // undirected
        }

        System.out.print("Enter starting node: ");
        int start = Integer.parseInt(sc.nextLine().trim());

        int[] dist = dijkstra(graph, n, start);
        System.out.println("Shortest distances from node " + start + ":");
        for (int i = 1; i <= n; i++) {
            System.out.println(i + " -> " + (dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]));
        }
    }

    private static int[] dijkstra(Map<Integer, List<int[]>> graph, int n, int start) {
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0], d = curr[1];
            if (d > dist[node]) continue;

            for (int[] edge : graph.get(node)) {
                int neighbor = edge[0], weight = edge[1];
                if (dist[node] + weight < dist[neighbor]) {
                    dist[neighbor] = dist[node] + weight;
                    pq.add(new int[]{neighbor, dist[neighbor]});
                }
            }
        }
        return dist;
    }
}
