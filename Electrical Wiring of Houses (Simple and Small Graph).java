/* Problem: Designing electrical wiring between houses 
using minimum wire cost.*/

public class Electrical Wiring of Houses (Simple and Small Graph) {
    public static void main(String[] args) {
        int[][] graph = {
            {0,2,3},
            {2,0,1},
            {3,1,0}
        };
        int n = 3;
        boolean[] used = new boolean[n];
        int[] min = new int[n];
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) min[i] = Integer.MAX_VALUE;
        min[0] = 0;
        parent[0] = -1;
        for (int i = 0; i < n - 1; i++) {
            int u = -1;
            for (int j = 0; j < n; j++)
                if (!used[j] && (u == -1 || min[j] < min[u])) u = j;
            used[u] = true;
            for (int v = 0; v < n; v++)
                if (graph[u][v] != 0 && !used[v] && graph[u][v] < min[v]) {
                    parent[v] = u;
                    min[v] = graph[u][v];
                }
        }
        for (int i = 1; i < n; i++)
            System.out.println("House " + parent[i] + " - House " + i + " cost: " + graph[i][parent[i]]);
    }
}
