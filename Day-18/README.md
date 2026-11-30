# Day 18 - Longest Consecutive Sequence

## Problem

Given an unsorted integer array, return the length of the longest sequence of consecutive values. The consecutive values do not need to be adjacent in the input array.

## Example

Input: `[100, 4, 200, 1, 3, 2]`

Output: `4`

Explanation: The longest consecutive sequence is `[1, 2, 3, 4]`.

## Approach

Put the values in a hash set. Only start counting from values that have no predecessor in the set; then walk forward through each consecutive sequence. This avoids sorting and ensures each value is visited a constant number of times on average. Duplicate values are naturally ignored by the set.

The method returns `0` for a null or empty array and handles integer boundary values without overflow.

## Complexity

- Time: O(n) average
- Extra space: O(n)

## Run

```bash
javac LongestConsecutiveSequence.java
java LongestConsecutiveSequence
```

## Java Files

- `LongestConsecutiveSequence.java`
- `LongestConsecutiveSequence.class`
