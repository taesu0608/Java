package algorithm.graph;

import java.util.Arrays;

public class FloydWarshall {
    public static void main(String[] args) {
        final long INF = Long.MAX_VALUE / 2;
        int n = 5;
        long[][] dist = new long[n][n];
        int[][] edges = {
                {0, 1, 6},
                {0, 2, 7},
                {1, 2, 8},
                {1, 3, 5},
                {1, 4, -4},
                {2, 3, -3},
                {2, 4, 9},
                {3, 1, -2},
                {4, 0, 2},
                {4, 3, 7}
        };

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = Integer.MAX_VALUE;
                if(i==j) dist[i][j] = 0;
            }
        }

        for (int i = 0; i < edges.length; i++) {
            dist[edges[i][0]][edges[i][1]] = edges[i][2];
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    if (dist[j][i] == INF || dist[i][k] == INF){continue;}
                    dist[j][k] = Math.min(dist[j][k], dist[j][i] + dist[i][k]);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (dist[i][i] < 0) {
                System.out.println("음수 사이클 존재");
                break;
            }
        }

        for (long[] d : dist) {
            System.out.println(Arrays.toString(d));
        }
    }
}
