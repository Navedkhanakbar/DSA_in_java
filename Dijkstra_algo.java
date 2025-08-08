import java.util.*;

public class Dijkstra_algo {
    Map<Integer, List<pair>> adj;

    public Dijkstra_algo() {
        adj = new HashMap<>();
    }

    //adding edge

    public void AddEdge(int u,int v,int weight) {
        adj.putIfAbsent(u,new ArrayList<>());
        adj.putIfAbsent(v,new ArrayList<>());

        adj.get(u).add(new pair(v,weight));
        adj.get(v).add(new pair(u,weight));
    }

    public void Display() {
        for (int node: adj.keySet()) {
            System.out.println(node+" -> "+adj.get(node));
        }
    }


    public void dijkstra(int source,int number_of_nodes) {
        int[] dist = new int[number_of_nodes];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[source] = 0;

        PriorityQueue<pair> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p.weight));
        pq.add(new pair(source,0));

        while (!pq.isEmpty()) {


            pair current = pq.poll();
            int u = current.node;

            for (pair neighbor: adj.get(u)) {
                int v = neighbor.node;
                int w = neighbor.weight;

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new pair(v,dist[v]));

                }
            }
        }

        System.out.println("shortest path from " + source+ " : ");
        for (int i = 0;i<number_of_nodes;i++) {
            System.out.println("to node "+ i + " -> "+ dist[i]);
        }
    }

    public static void main(String[] args) {
        Dijkstra_algo djk = new Dijkstra_algo();

        djk.AddEdge(0,1,1);
        djk.AddEdge(0,2,4);
        djk.AddEdge(1,3,2);
        djk.AddEdge(2,3,1);

        djk.dijkstra(0,4);
    }
}
