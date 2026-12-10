import java.util.ArrayDeque;
import java.util.Queue;

public class RottingOranges {

    public static int minutesToRot(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        if (grid[0] == null) {
            throw new IllegalArgumentException("Grid rows must not be null");
        }

        int rows = grid.length;
        int columns = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int freshCount = 0;

        for (int row = 0; row < rows; row++) {
            if (grid[row] == null || grid[row].length != columns) {
                throw new IllegalArgumentException("Grid must be rectangular and contain no null rows");
            }

            for (int column = 0; column < columns; column++) {
                int cell = grid[row][column];
                if (cell < 0 || cell > 2) {
                    throw new IllegalArgumentException("Grid values must be 0, 1, or 2");
                }
                if (cell == 2) {
                    queue.add(new int[]{row, column});
                } else if (cell == 1) {
                    freshCount++;
                }
            }
        }

        if (freshCount == 0) {
            return 0;
        }

        int minutes = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty() && freshCount > 0) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] orange = queue.remove();
                for (int[] direction : directions) {
                    int nextRow = orange[0] + direction[0];
                    int nextColumn = orange[1] + direction[1];
                    if (nextRow >= 0 && nextRow < rows
                            && nextColumn >= 0 && nextColumn < columns
                            && grid[nextRow][nextColumn] == 1) {
                        grid[nextRow][nextColumn] = 2;
                        freshCount--;
                        queue.add(new int[]{nextRow, nextColumn});
                    }
                }
            }
            minutes++;
        }

        return freshCount == 0 ? minutes : -1;
    }

    public static void main(String[] args) {
        int[][] grid = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };
        System.out.println("Minutes to rot all oranges: " + minutesToRot(grid));
    }
}
