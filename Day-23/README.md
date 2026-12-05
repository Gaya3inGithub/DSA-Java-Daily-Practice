# Day 23 - Find Peak Element

## Problem

Given an integer array `nums`, find a peak element and return its index. A peak element is strictly greater than its adjacent elements. Values outside the array boundaries are treated as negative infinity.

The input is non-empty and adjacent values are distinct, so a peak is guaranteed to exist.

## Example

Input: `[1, 2, 3, 1]`

Output: `2`

The value `3` at index `2` is greater than its neighbors.

## Approach

Use binary search on the slope. If `nums[mid] < nums[mid + 1]`, a peak must exist to the right; otherwise, a peak exists at `mid` or to its left. Continue until both search bounds meet.

The method returns `-1` for a null or empty array.

## Complexity

- Time: O(log n)
- Extra space: O(1)

## Run

```bash
javac FindPeakElement.java
java FindPeakElement
```

## Java Files

- `FindPeakElement.java`
- `FindPeakElement.class`
