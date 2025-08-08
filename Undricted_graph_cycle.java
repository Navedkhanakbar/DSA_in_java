import java.util.*;

public class Undricted_graph_cycle {
    
    private Map<Integer, List<Integer>> adj = new HashMap<>();
    
    public void addedge(int u,int v) {
        adj.putIfAbsent(u,new ArrayList<>());
        adj.putIfAbsent(v,new ArrayList<>());
        
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
    
    public Boolean DFS(int node, int parent, Set<Integer> visited) {
        visited.add(node);
        
        for (int neighbor: adj.get(node)) {
            if (!visited.contains(neighbor)) {
                if (DFS(neighbor,node,visited)) return true;
            }
            else if (neighbor != parent) {
                return true;
                
            }
        }

        return false;
    }

    public Boolean hasCycle() {
        Set<Integer> visited = new HashSet<>();

        for (int node: adj.keySet()) {
            if (!visited.contains(node)) {
                if (DFS(node,-1,visited)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {


        Undricted_graph_cycle udc = new Undricted_graph_cycle();


        udc.addedge(0,1);
        udc.addedge(0,2);
        udc.addedge(2,0);


        System.out.println("true if it has cycle or else false it doesn't -> "+ udc.hasCycle());
    }




}
