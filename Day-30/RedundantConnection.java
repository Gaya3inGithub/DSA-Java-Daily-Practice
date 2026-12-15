import java.util.Arrays;

public class RedundantConnection {

    public static int[] findRedundantConnection(int[][] edges) {
        if (edges == null) {
            throw new IllegalArgumentException("Edges must not be null");
        }

        int maxNode = 0;
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2 || edge[0] <= 0 || edge[1] <= 0) {
                throw new IllegalArgumentException("Each edge must contain two positive node labels");
            }
            maxNode = Math.max(maxNode, Math.max(edge[0], edge[1]));
        }

        DisjointSetUnion dsu = new DisjointSetUnion(maxNode + 1);
        int[] redundantEdge = new int[0];
        for (int[] edge : edges) {
            if (!dsu.union(edge[0], edge[1])) {
                redundantEdge = edge.clone();
            }
        }

        return redundantEdge;
    }

    private static final class DisjointSetUnion {
        private final int[] parent;
        private final int[] size;

        private DisjointSetUnion(int nodeCount) {
            parent = new int[nodeCount];
            size = new int[nodeCount];
            for (int node = 0; node < nodeCount; node++) {
                parent[node] = node;
                size[node] = 1;
            }
        }

        private int find(int node) {
            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }
            return parent[node];
        }

        private boolean union(int first, int second) {
            int firstRoot = find(first);
            int secondRoot = find(second);
            if (firstRoot == secondRoot) {
                return false;
            }

            if (size[firstRoot] < size[secondRoot]) {
                int temp = firstRoot;
                firstRoot = secondRoot;
                secondRoot = temp;
            }
            parent[secondRoot] = firstRoot;
            size[firstRoot] += size[secondRoot];
            return true;
        }
    }

    public static void main(String[] args) {
        int[][] edges = {{1, 2}, {1, 3}, {2, 3}};
        System.out.println("Redundant connection: " + Arrays.toString(findRedundantConnection(edges)));
    }
}
