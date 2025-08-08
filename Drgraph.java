import java.util.*;

public class Drgraph {
    private Map<Integer, List<Integer>> adj;

    public Drgraph() {
        adj = new HashMap<>();
    }


    // directed graph
    public void addedge(int u,int v) {
        adj.putIfAbsent(u,new  ArrayList<>());
        adj.get(u).add(v);
    }

    public void display_g() {
        for (int node: adj.keySet()) {
            System.out.println(node+" -> "+ adj.get(node));
        }
    }

    public void Dfs_helper(int start, Set<Integer> visited) {
        System.out.println(start+" ");
        visited.add(start);

        for (int neighbor: adj.get(start)) {
            if (!visited.contains(neighbor)) {
                Dfs_helper(neighbor,visited);
            }
        }
    }

    public void dfs(int node) {
        Set<Integer> visited = new HashSet<>();
        System.out.println("Dfs: ");
        Dfs_helper(node,visited);
        System.out.println();
    }

    public void Bfs(int start) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        System.out.println("BFS: ");

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.println(node+" ");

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
        Drgraph dg = new Drgraph();

        dg.addedge(0,1);
        dg.addedge(0,2);
        dg.addedge(1,3);
        dg.addedge(2,3);
        dg.addedge(3,1);

        dg.display_g();

        System.out.println();

        dg.Bfs(0);

        System.out.println();

        dg.dfs(0);
    }
}
