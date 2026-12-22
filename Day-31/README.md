# Day 31 - Network Delay Time (Dijkstra's Shortest Path)

## Problem

You are given directed network signals `times[i] = [source, target, travelTime]`, a node count `n`, and a starting node `k`. Find the minimum time until every node receives the signal. If some nodes cannot be reached, return `-1`.

## Example

Input: `times = [[2, 1, 1], [2, 3, 1], [3, 4, 1]]`, `nodes = 4`, `source = 2`

Output: `2`

The signal reaches nodes `1` and `3` in 1 unit, and node `4` in 2 units.

## Approach

Build an adjacency list of directed weighted edges. Use Dijkstra's algorithm with a min-heap to find the shortest distance from the source to every node. Track the largest reachable shortest distance. If any node remains unreachable, return `-1`.

The method validates positive node counts and source nodes, valid directed-edge endpoints, and non-negative travel times. It throws `IllegalArgumentException` if a shortest distance cannot be represented by the `int` result.

## Complexity

- Time: O((V + E) log V)
- Extra space: O(V + E)

## Run

```bash
javac NetworkDelayTime.java
java NetworkDelayTime
```

## Java Files

- `NetworkDelayTime.java`
- `NetworkDelayTime.class`
