import java.util.ArrayDeque;
import java.util.Queue;

public class NumberOfIslands {

    public static int countIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        if (grid[0] == null) {
            throw new IllegalArgumentException("Grid rows must not be null");
        }

        int rows = grid.length;
        int columns = grid[0].length;
        for (char[] row : grid) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("Grid must be rectangular and contain no null rows");
            }
        }

        boolean[][] visited = new boolean[rows][columns];
        int islands = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] != '1' || visited[row][column]) {
                    continue;
                }

                islands++;
                Queue<int[]> queue = new ArrayDeque<>();
                queue.add(new int[]{row, column});
                visited[row][column] = true;

                while (!queue.isEmpty()) {
                    int[] cell = queue.remove();
                    for (int[] direction : directions) {
                        int nextRow = cell[0] + direction[0];
                        int nextColumn = cell[1] + direction[1];
                        if (nextRow >= 0 && nextRow < rows
                                && nextColumn >= 0 && nextColumn < columns
                                && grid[nextRow][nextColumn] == '1'
                                && !visited[nextRow][nextColumn]) {
                            visited[nextRow][nextColumn] = true;
                            queue.add(new int[]{nextRow, nextColumn});
                        }
                    }
                }
            }
        }

        return islands;
    }

    public static void main(String[] args) {
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };
        System.out.println("Number of islands: " + countIslands(grid));
    }
}
