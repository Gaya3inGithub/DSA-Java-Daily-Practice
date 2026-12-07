# Day 25 - Minimum Window Substring (Sliding Window)

## Problem

Given strings `source` and `target`, return the shortest substring of `source` that contains every character in `target`, including duplicate characters. If no such window exists, return an empty string.

## Example

Input: `source = "ADOBECODEBANC"`, `target = "ABC"`

Output: `"BANC"`

## Approach

Use a sliding window with a frequency map for the characters required by `target`. Expand the right edge until the window contains all required characters, then move the left edge forward while it remains valid. Track the shortest valid window found. Character counts ensure repeated target characters must appear the required number of times.

The comparison is case-sensitive and operates on Java `char` values. Null inputs, an empty target, or no valid window return an empty string.

## Complexity

- Time: O(n + m), where `n` and `m` are the source and target lengths
- Extra space: O(u), where `u` is the number of distinct target characters

## Run

```bash
javac MinimumWindowSubstring.java
java MinimumWindowSubstring
```

## Java Files

- `MinimumWindowSubstring.java`
- `MinimumWindowSubstring.class`
