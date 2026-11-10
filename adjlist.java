import java.util.ArrayList;
public class adjlist {
    public static void main(String[] args) {
        int n = 5;
        int m = 6;
        
        // Declare the adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();
        
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<Integer>());
        }
        
        // Example edges input simulation:
        // Edge 1-2
        adj.get(1).add(2);
        adj.get(2).add(1);
        
        // Edge 1-3
        adj.get(1).add(3);
        adj.get(3).add(1);
        
        // Edge 2-4
        adj.get(2).add(4);
        adj.get(4).add(2);
        
        // Edge 3-4
        adj.get(3).add(4);
        adj.get(4).add(3);
        
        // Edge 2-5
        adj.get(2).add(5);
        adj.get(5).add(2);
        
        // Edge 4-5
        adj.get(4).add(5);
        adj.get(5).add(4);

        // Printing the graph elements
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
}