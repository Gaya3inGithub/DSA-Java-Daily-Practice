# Day 30 - Redundant Connection (Disjoint Set Union / Union-Find)

## Problem

An undirected graph started as a tree with nodes labeled from `1` through `n`. One additional edge was added, creating a cycle. Given the edges of the resulting graph, return the edge that can be removed so the graph becomes a tree again. If more than one edge could be removed, return the one that appears last in the input.

## Example

Input: `[[1, 2], [1, 3], [2, 3]]`

Output: `[2, 3]`

## Approach

Process each edge with a Disjoint Set Union structure. Before joining its endpoints, find their set representatives. If both endpoints already belong to the same set, this edge connects vertices already connected by a path and is redundant. Otherwise, union the sets using path compression and union by size.

The method returns an empty array if no redundant edge is found. Edges must contain two positive node labels; null or malformed input throws `IllegalArgumentException`.

## Complexity

- Time: O(E * α(V)) amortized, where `E` is the number of edges, `V` is the largest node label, and `α` is the inverse Ackermann function
- Extra space: O(V)

## Run

```bash
javac RedundantConnection.java
java RedundantConnection
```

## Java Files

- `RedundantConnection.java`
- `RedundantConnection.class`
