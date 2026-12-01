# Day 19 - Group Anagrams

## Problem

Given an array of strings, group together the strings that are anagrams of one another. The order of groups and the order of words within each group follow their first appearance in the input.

Anagrams are compared case-sensitively; every Unicode code point is treated as a character.

## Example

Input: `["eat", "tea", "tan", "ate", "nat", "bat"]`

Output: `[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]`

## Approach

For each word, convert it to sorted Unicode code points and use that sorted sequence as a key in a linked hash map. Words with the same key are anagrams and are collected in the same group. The linked hash map preserves the order in which groups first appear.

An empty input produces an empty list. A null array or a null word causes an `IllegalArgumentException`.

## Complexity

- Time: O(n * m log m), where `n` is the number of words and `m` is the maximum word length
- Extra space: O(n * m), including the grouped output and keys

## Run

```bash
javac GroupAnagrams.java
java GroupAnagrams
```

## Java Files

- `GroupAnagrams.java`
- `GroupAnagrams.class`
