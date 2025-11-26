import java.util.Arrays;

class DijkstraOSPF {
    static final int INF = Integer.MAX_VALUE;
    static final int SIZE = 7;
    static String[] NODE_LABELS = {"H", "I", "J", "K", "L", "M", "N"};

    public static void runDijkstra(int[][] graph, int startNode) {
        int[] distances = new int[SIZE];
        boolean[] visited = new boolean[SIZE];
        String[] paths = new String[SIZE];

        Arrays.fill(distances, INF);
        Arrays.fill(visited, false);

        for (int i = 0; i < SIZE; i++) {
            paths[i] = NODE_LABELS[startNode];
        }

        System.out.println("Initial Value");
        System.out.println("Visited: " + Arrays.toString(visited));
        System.out.println("Distance: " + Arrays.toString(distances));
        System.out.println("Path: " + Arrays.toString(paths) + "\n");

        distances[startNode] = 0;

        for (int step = 0; step < SIZE - 1; step++) {
            int current = findMinDistance(distances, visited);
            visited[current] = true;

            System.out.println("Step " + (step + 1) + ":");
            System.out.println("Visited: " + Arrays.toString(visited));
            System.out.println("Distance: " + Arrays.toString(distances));

            for (int next = 0; next < SIZE; next++) {
                if (!visited[next] && graph[current][next] != 0 &&
                    distances[current] != INF &&
                    distances[current] + graph[current][next] < distances[next]) {

                    distances[next] = distances[current] + graph[current][next];
                    paths[next] = paths[current] + " -> " + NODE_LABELS[next];
                }
            }

            System.out.println("Updated distance and path:");
            System.out.println("Distance: " + Arrays.toString(distances));
            System.out.println("Path: " + Arrays.toString(paths) + "\n");
        }

        System.out.println("\nVertex\tDistance\tPath");
        for (int i = 0; i < SIZE; i++) {
            if (i != startNode) {
                System.out.println(NODE_LABELS[startNode] + " -> " + NODE_LABELS[i] + "\t"
                        + distances[i] + "\t\t" + paths[i]);
            }
        }
    }

    public static int findMinDistance(int[] distances, boolean[] visited) {
        int minValue = INF, index = -1;
        for (int i = 0; i < SIZE; i++) {
            if (!visited[i] && distances[i] <= minValue) {
                minValue = distances[i];
                index = i;
            }
        }
        return index;
    }

    public static void main(String[] args) {
        int[][] adjacencyMatrix = {
            {0, 3, 6, 0, 0, 0, 0},
            {3, 0, 2, 5, 6, 0, 0},
            {6, 2, 0, 0, 4, 8, 0},
            {0, 5, 0, 0, 2, 7, 0},
            {0, 6, 4, 2, 0, 0, 3},
            {0, 0, 8, 7, 0, 0, 1},
            {0, 0, 0, 0, 3, 1, 0}
        };
        runDijkstra(adjacencyMatrix, 0);
    }
}
