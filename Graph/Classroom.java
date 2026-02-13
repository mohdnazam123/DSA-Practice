import java.util.*;

public class Classroom {
  static class Edge {
    int src;
    int dest;

    public Edge(int s, int d) {
      this.src = s;
      this.dest = d;

    }
  }
static void createGraph(ArrayList<Edge> graph[]){
  for(int i=0; i<graph.length; i++) {
    graph[i] = new ArrayList<>();
  }
  graph[0].add(new Edge(s: 0, d: 1));
  graph[0].add(new Edge(s: 0, d: 1));

  graph[1].add(new Edge(s: 0, d: 1));
  graph[1].add(new Edge(s: 0, d: 1));

  graph[2].add(new Edge(s: 0, d: 1));
  graph[2].add(new Edge(s: 0, d: 1));

  graph[3].add(new Edge(s: 0, d: 1));
  graph[3].add(new Edge(s: 0, d: 1));

  graph[4].add(new Edge(s: 0, d: 1));
  graph[4].add(new Edge(s: 0, d: 1));




}


}
