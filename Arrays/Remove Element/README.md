# 27. Remove Element

- **Platform:** LeetCode
- **Problem Link:** [Remove Element](https://leetcode.com/problems/remove-element/)
- **Difficulty:** Easy
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Problem Description

Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in-place.

The relative order of the remaining elements may be changed.

Return the number of elements that are not equal to `val`.

## Approach: Two Pointers (Opposite Direction)

Used two pointers to remove unwanted elements by replacing them with valid elements from the end of the array.

1. Initialize two pointers:
   - `i = 0`: Starts from the beginning of the array.
   - `j = nums.length - 1`: Starts from the end of the array.
2. Traverse the array while `i <= j`.
3. If `nums[i]` is equal to `val`:
   - Replace `nums[i]` with `nums[j]`.
   - Decrement `j`.
4. Otherwise, increment `i` because the current element is valid.
5. Continue until both pointers cross.
6. Return `i` as the number of remaining valid elements.

## Example

**Input:**
```text
nums = [3, 2, 2, 3]
val = 3
```

**Output:**
```text
2
```

**Modified Array:**
```text
[2, 2, 2, 3]
```

The first 2 elements contain the valid values.

## Complexity Analysis

- **Time Complexity:** O(n) – Each element is processed at most once.
- **Auxiliary Space Complexity:** O(1) – The array is modified in-place without using an additional data structure.

## Key Learnings

- Practiced the Two Pointer technique.
- Learned how to remove elements in-place.
- Understood how opposite-direction pointers can reduce unnecessary shifting.
- Improved understanding of array manipulation and pointer movement.
