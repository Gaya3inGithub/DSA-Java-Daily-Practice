# Day 26 - Number of Islands (Grid BFS / DFS)

## Problem

Given a 2D grid of `'1'` (land) and `'0'` (water), count the number of islands. An island is formed by land cells connected horizontally or vertically. The grid is surrounded by water.

## Example

Input:

```text
[
  ["1","1","0","0","0"],
  ["1","1","0","0","0"],
  ["0","0","1","0","0"],
  ["0","0","0","1","1"]
]
```

Output: `3`

## Approach

Scan each cell. When an unvisited land cell is found, increment the island count and use breadth-first search to visit all horizontally and vertically connected land cells. A separate visited grid keeps the input unchanged.

Null or empty grids return `0`. A grid with null or unequal-length rows is rejected with `IllegalArgumentException`.

## Complexity

- Time: O(rows * columns)
- Extra space: O(rows * columns)

## Run

```bash
javac NumberOfIslands.java
java NumberOfIslands
```

## Java Files

- `NumberOfIslands.java`
- `NumberOfIslands.class`
