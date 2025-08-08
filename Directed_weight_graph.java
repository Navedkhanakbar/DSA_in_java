import java.util.*;

public class Directed_weight_graph {
    private Map<Integer, List<pair>> adj;

    public Directed_weight_graph() {
        adj = new HashMap<>();
    }

    public void addedge(int u,int v,int weight) {
        adj.putIfAbsent(u,new  ArrayList<>());

        adj.get(u).add(new pair(v,weight));// directed graph
    }

    public void display() {
        for (int node: adj.keySet()) {
            System.out.println(node+ " -> "+adj.get(node));
        }
    }

    public void DFS_helper(int node, Set<Integer> visted) {
        System.out.println(node+" ");
        visted.add(node);

        for (pair neighbor:adj.get(node)) {
            if (!visted.contains(neighbor.node)) {
                DFS_helper(neighbor.node,visted);
            }
        }
    }

    public void DFS(int node) {
        Set<Integer> visted = new HashSet<>();
        System.out.println("DFS: ");
        DFS_helper(node,visted);
        System.out.println();
    }


    public void BFS(int start) {
        Set<Integer> visted = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visted.add(start);
        queue.add(start);

        System.out.println("BFS: ");

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.println(node);
            for (pair neighbor: adj.get(node)) {
                if (!visted.contains(neighbor.node)) {
                    visted.add(neighbor.node);
                    queue.add(neighbor.node);
                }
            }
        }
    }



    public static void main(String[] args) {
        Directed_weight_graph dg = new Directed_weight_graph();


        dg.addedge(0,1,5);
        dg.addedge(0,2,4);
        dg.addedge(1,3,2);
        dg.addedge(2,3,2);
        dg.addedge(3,0,10);

        dg.display();

        System.out.println();

        dg.DFS(0);

        System.out.println();

        dg.BFS(0);
    }
}
