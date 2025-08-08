public class pair {
    int node,weight;

    public pair(int node, int weight) {
        this.node = node;
        this.weight = weight;
    }


    @Override
    public String toString() {
        return "(" + node + ", weight: " + weight + " )";
    }
}
