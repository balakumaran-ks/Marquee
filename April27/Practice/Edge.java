public class Edge {
    Node source;
    Node destination;
    Integer weight;
    Edge(Node src,Node des,Integer weight){
        source = src;
        destination = des;
        this.weight = weight;
    }
}
