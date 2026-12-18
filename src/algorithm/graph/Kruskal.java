package algorithm.graph;

import java.util.Arrays;
import java.util.Comparator;

public class Kruskal {
    record Edge(int from, int to, int weight) {}
    static int vertexCount = 6;
    static int[] parents = new int[vertexCount];

    static Edge[] edges = {
            new Edge(3, 5, 4),
            new Edge(1, 2, 5),
            new Edge(3, 4, 2),
            new Edge(2, 3, 6),
            new Edge(0, 1, 1),
            new Edge(4, 5, 3)
    };
    public static void main(String[] args) {
        Edge[] copiedEdges = edges.clone();
        Arrays.sort(copiedEdges, Comparator.comparingInt(Edge::weight));

        // parents 초기화
        for (int i = 0; i < vertexCount; i++) {
            parents[i] = i;
        }
        int edgesCount = 0;
        int totalCost = 0;
        for (int i = 0; i < copiedEdges.length && edgesCount < vertexCount - 1; i++) {
            Edge e = copiedEdges[i];
            // 집합 연결
            if(find(e.from()) != find(e.to())) {
                parents[find(e.from())] = find(e.to());
                edgesCount++;
                totalCost += e.weight;
            }
        }

        if (edgesCount == vertexCount - 1) {
            System.out.println("Total cost: " + totalCost);
        } else {
            System.out.println("모든 정점을 연결할 수 없음");
        }
    }
    public static int find(int idx) {
        if (parents[idx] != idx) {
            parents[idx] = find(parents[idx]);
        }

        return parents[idx];
    }
}
