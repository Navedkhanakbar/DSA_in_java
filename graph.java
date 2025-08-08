import java.util.*;

public class graph {
    private Map<Integer, List<Integer>> adj;

    public graph() {
        adj = new HashMap<>();
    }

    // adding edges to it.
    public void AddEdge(int u,int v) {
        adj.putIfAbsent(u,new  ArrayList<>());
        adj.putIfAbsent(v,new  ArrayList<>());

        // don't add this for directed graph
        adj.get(u).add(v);
        adj.get(v).add(u);
    }


    public void Display_graph() {
        for (int node: adj.keySet()) {
            System.out.println(node+" -> "+adj.get(node));
        }
    }


    public void dfs_helper(int node, Set<Integer> visited) {
        System.out.print(node+" ");
        visited.add(node);

        for (int neighbor: adj.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs_helper(neighbor,visited);
            }
        }

    }

    public void dfs(int node) {
        Set<Integer> visited = new HashSet<>();
        System.out.print("dfs: ");
        dfs_helper(node,visited);
        System.out.println();
    }


    public void BFS(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node+" ");



            for (int neighbor: adj.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }

        }
        System.out.println();
    }

    public static void main(String[] args) {
        graph gp = new graph();

        gp.AddEdge(0,1);
        gp.AddEdge(0,2);
        gp.AddEdge(1,3);
        gp.AddEdge(2,3);
        gp.AddEdge(1,4);
        gp.AddEdge(2,4);

        gp.Display_graph();

        System.out.println();

        gp.dfs(2);

        System.out.println();

        gp.BFS(2);
    }


}
