import java.util.*;

public class WeightedGraph {
    Map<Integer, List<pair>> adj;

    public WeightedGraph() {
        adj = new HashMap<>();
    }




    public void addEdge(int u,int v,int weight) {
        adj.putIfAbsent(u,new ArrayList<>());
        adj.putIfAbsent(v,new ArrayList<>());

        adj.get(u).add(new pair(v,weight));
        adj.get(v).add(new pair(u,weight));//remove this for directed Weight graph
    }

    public void display() {
        for (int node: adj.keySet()) {
            System.out.println(node+ " -> " + adj.get(node));
        }
    }


    public void DFS_helper(int node, Set<Integer> visited) {
        System.out.println(node+" ");
        visited.add(node);

        for (pair neighbor: adj.get(node)){
            if (!visited.contains(neighbor.node)) {
                DFS_helper(neighbor.node,visited);
            }
        }
    }

    public void DFS(int node) {
        Set<Integer> visited = new HashSet<>();
        System.out.println("DFS: ");
        DFS_helper(node,visited);
        System.out.println();
    }


    public void BFS(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.println("BFS: ");
        while (!queue.isEmpty()) {
            int node= queue.poll();
            System.out.println(node+" ");
            for (pair neighbor: adj.get(node)) {
                if (!visited.contains(neighbor.node)) {
                    visited.add(neighbor.node);
                    queue.add(neighbor.node);
                }
            }
        }
     }

    public static void main(String[] args) {
        WeightedGraph wg = new WeightedGraph();

        wg.addEdge(0,1,5);
        wg.addEdge(0,2,3);
        wg.addEdge(1,3,2);
        wg.addEdge(2,3,1);

        wg.display();

        System.out.println();

        wg.DFS(0);

        System.out.println();

        wg.BFS(0);
    }


}
