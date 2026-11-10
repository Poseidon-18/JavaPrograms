import java.util.Scanner;

public class adjmatrix {
    public static void main(String[] args) {
        int n = 5; // Number of nodes
        int m = 6; // Number of edges
        
        int[][] adj = new int[n + 1][n + 1];
        int[][] edges = {
            {1, 2},
            {1, 3},
            {2, 4},
            {3, 4},
            {2, 5},
            {4, 5}
        };

        // Input edges so adj matrix fill karde
        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            
            adj[u][v] = 1;
            adj[v][u] = 1;
        }
        System.out.println("Adjacency Matrix:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(adj[i][j] + " ");
            }
            System.out.println();
        }
    }
}