# 167. Two Sum II – Input Array Is Sorted

## Problem Details
- **Platform:** LeetCode
- **Problem Link:** [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- **Difficulty:** Medium
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Approach

Used the Two Pointer technique.

1. Initialize `i` at the beginning of the array.
2. Initialize `j` at the end of the array.
3. Calculate the sum of both elements.
4. If the sum equals the target, return their indices.
5. If the sum is greater than the target, decrement `j`.
6. Otherwise, increment `i`.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning

Learned how the Two Pointer technique can solve problems efficiently on sorted arrays.
