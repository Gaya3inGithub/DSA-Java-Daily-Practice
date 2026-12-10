# Day 27 - Rotting Oranges (Multi-Source BFS)

## Problem

Given a grid where `0` is an empty cell, `1` is a fresh orange, and `2` is a rotten orange, return the minimum number of minutes until no fresh orange remains. Each minute, fresh oranges adjacent vertically or horizontally to any rotten orange become rotten simultaneously. Return `-1` if some fresh oranges can never rot.

## Example

Input:

```text
[
  [2, 1, 1],
  [1, 1, 0],
  [0, 1, 1]
]
```

Output: `4`

## Approach

Initialize a BFS queue with every rotten orange and count all fresh oranges. Process the queue one level at a time; each level represents one minute. Rot adjacent fresh oranges, decrement the fresh count, and add newly rotten cells to the queue. If BFS ends while fresh oranges remain, return `-1`.

The method returns `0` for null or empty grids and grids with no fresh oranges. It rejects non-rectangular grids, null rows, and cell values outside `0`, `1`, and `2`. The input grid is updated as oranges rot.

## Complexity

- Time: O(rows * columns)
- Extra space: O(rows * columns)

## Run

```bash
javac RottingOranges.java
java RottingOranges
```

## Java Files

- `RottingOranges.java`
- `RottingOranges.class`
