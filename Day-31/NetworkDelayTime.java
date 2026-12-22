import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class NetworkDelayTime {

    private static final class Edge {
        private final int target;
        private final int travelTime;

        private Edge(int target, int travelTime) {
            this.target = target;
            this.travelTime = travelTime;
        }
    }

    public static int networkDelayTime(int[][] times, int nodes, int source) {
        if (times == null) {
            throw new IllegalArgumentException("Times must not be null");
        }
        if (nodes <= 0) {
            throw new IllegalArgumentException("Nodes must be positive");
        }
        if (source < 1 || source > nodes) {
            throw new IllegalArgumentException("Source must be a valid node");
        }

        List<List<Edge>> graph = new ArrayList<>(nodes + 1);
        for (int node = 0; node <= nodes; node++) {
            graph.add(new ArrayList<>());
        }

        for (int[] time : times) {
            if (time == null || time.length != 3) {
                throw new IllegalArgumentException("Each signal must be [source, target, travelTime]");
            }
            int from = time[0];
            int to = time[1];
            int travelTime = time[2];
            if (from < 1 || from > nodes || to < 1 || to > nodes) {
                throw new IllegalArgumentException("Signal endpoints must be valid nodes");
            }
            if (travelTime < 0) {
                throw new IllegalArgumentException("Travel time must not be negative");
            }
            graph.get(from).add(new Edge(to, travelTime));
        }

        long[] distance = new long[nodes + 1];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[source] = 0;

        PriorityQueue<long[]> queue =
                new PriorityQueue<>(Comparator.comparingLong(entry -> entry[1]));
        queue.add(new long[]{source, 0});

        while (!queue.isEmpty()) {
            long[] current = queue.remove();
            int node = (int) current[0];
            long currentDistance = current[1];
            if (currentDistance != distance[node]) {
                continue;
            }

            for (Edge edge : graph.get(node)) {
                long candidate = currentDistance + edge.travelTime;
                if (candidate < distance[edge.target]) {
                    distance[edge.target] = candidate;
                    queue.add(new long[]{edge.target, candidate});
                }
            }
        }

        long maximumDistance = 0;
        for (int node = 1; node <= nodes; node++) {
            if (distance[node] == Long.MAX_VALUE) {
                return -1;
            }
            maximumDistance = Math.max(maximumDistance, distance[node]);
        }

        if (maximumDistance > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Shortest distance exceeds the int result range");
        }
        return (int) maximumDistance;
    }

    public static void main(String[] args) {
        int[][] times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        System.out.println("Network delay time: " + networkDelayTime(times, 4, 2));
    }
}
