# Day 20 - Top K Frequent Elements

## Problem

Given an integer array `nums` and an integer `k`, return the `k` values that occur most frequently. The order of values with equal frequency is unspecified.

## Example

Input: `nums = [1, 1, 1, 2, 2, 3]`, `k = 2`

Output: `[1, 2]`

## Approach

Count the frequency of each value with a hash map. Place each distinct value into a bucket indexed by its frequency, then scan the buckets from highest frequency to lowest until `k` values have been collected.

The method supports `k = 0`, which returns an empty array. It throws `IllegalArgumentException` for a null input or when `k` is outside the range from zero to the number of distinct values.

## Complexity

- Time: O(n) average
- Extra space: O(n)

## Run

```bash
javac TopKFrequentElements.java
java TopKFrequentElements
```

## Java Files

- `TopKFrequentElements.java`
- `TopKFrequentElements.class`
