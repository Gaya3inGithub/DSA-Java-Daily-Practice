# Day 17 - Find Minimum in Rotated Sorted Array

## Problem

Given an array of distinct integers sorted in ascending order and then rotated at an unknown pivot, find and return the minimum element.

## Example

Input: `[3, 4, 5, 1, 2]`

Output: `1`

## Approach

Use binary search over the rotated array. Compare the middle element with the rightmost element. If the middle value is greater, the minimum is to its right; otherwise, the minimum is at the middle or to its left. Continue narrowing the range until both pointers identify the minimum.

This solution assumes all values are distinct. It throws `IllegalArgumentException` for a null or empty array.

## Complexity

- Time: O(log n)
- Extra space: O(1)

## Run

```bash
javac FindMinimumInRotatedSortedArray.java
java FindMinimumInRotatedSortedArray
```

## Java Files

- `FindMinimumInRotatedSortedArray.java`
- `FindMinimumInRotatedSortedArray.class`
