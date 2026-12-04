# Day 22 - Kth Missing Positive Number

## Problem

Given a strictly increasing array of positive integers `nums` and an integer `k`, return the `k`th positive integer that is missing from the array.

## Example

Input: `nums = [2, 3, 4, 7, 11]`, `k = 5`

Output: `9`

The missing positive numbers are `[1, 5, 6, 8, 9, ...]`.

## Approach

For index `i`, the number of missing positive integers before `nums[i]` is `nums[i] - (i + 1)`. Binary search for the first index where this missing count is at least `k`. The answer is the insertion index plus `k`.

The input must be strictly increasing and contain only positive integers. The method throws `IllegalArgumentException` for a null array or non-positive `k`. It returns `long` so the result remains correct even when it exceeds the `int` range.

## Complexity

- Time: O(log n)
- Extra space: O(1)

## Run

```bash
javac KthMissingPositiveNumber.java
java KthMissingPositiveNumber
```

## Java Files

- `KthMissingPositiveNumber.java`
- `KthMissingPositiveNumber.class`
