import java.util.ArrayList;
public class DFSmethod {

    static void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> adj) {
        // Mark the current node 
        visited[node] = true;
        System.out.print(node + " ");
        // now first node marked hai iske neigbours dekhenge
        for (int neighbor : adj.get(node)) {
            //recursion.
            if (!visited[neighbor]) { // if the neighbour is visited or not, if its false then recusrsion call works and we go there
                dfs(neighbor, visited, adj);
            }
        }
    }
// the part i had truble with: 
    public static void main(String[] args) {
        int V = 5; // Number of vertices 
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        addelements(adj, 0, 1);
        addelements(adj, 0, 2);
        addelements(adj, 1, 3);
        addelements(adj, 2, 3);
        addelements(adj, 2, 4);
        addelements(adj, 3, 4);

        boolean[] visited = new boolean[V];

        System.out.print("DFS Traversal starting from node 0: ");
        dfs(0, visited, adj); 
    }

    static void addelements(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
}
// DIDNT GET PART 
// Step-by-Step Execution of the psvm
// Here is exactly what happens sequentially when you run the main block to trigger the DFS:1.Initialize the Graph Structure:The code sets V = 5 and loops 5 times to create an empty ArrayList for each node. Right now, it's a map with 5 cities but zero roads.
// 2.Build the Roads (Add Edges):The code executes addEdge(adj, 0, 1), connecting node 0 and 1. It repeats this for all the edges. The graph is now fully connected in memory, matching the table above.
// 3.Create the Visited Checklist:boolean[] visited = new boolean[V]; is executed. In memory, this creates an array: [false, false, false, false, false]. This acts as our breadcrumbs so DFS knows where it has been.
// 4.Trigger the DFS Algorithm:dfs(0, visited, adj); is called. The algorithm jumps to Node 0, marks visited[0] = true, prints "0", looks at its first neighbor (Node 1), and immediately dives deep into Node 1. The traversal has begun.