# 26. Remove Duplicates from Sorted Array

- **Platform:** LeetCode
- **Problem Link:** [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- **Difficulty:** Easy
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Problem Description

Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once.

Return the number of unique elements `k`.

The first `k` elements of the modified array should contain the unique elements in their original relative order.

## Approach: Two Pointers

Used the Two Pointer technique to remove duplicates without creating another array.

1. Initialize two pointers:
   - `i = 0`: Tracks the position of the last unique element.
   - `j = 1`: Searches for the next unique element.
2. Traverse the array using pointer `j`.
3. Compare `nums[i]` with `nums[j]`.
4. If both elements are different:
   - Increment `i`.
   - Copy `nums[j]` to `nums[i]`.
5. If both elements are equal, skip the duplicate.
6. Return `i + 1` as the number of unique elements.

## Example

**Input:**
```text
nums = [1, 1, 2, 2, 3]
```

**Output:**
```text
3
```

**Modified Array:**
```text
[1, 2, 3, 2, 3]
```

The first 3 elements contain the unique values.

## Complexity Analysis

- **Time Complexity:** O(n) – Each element is visited once.
- **Auxiliary Space Complexity:** O(1) – The modifications are performed in-place.

## Key Learnings

- Understood the Two Pointer technique.
- Learned how to remove duplicates from a sorted array in-place.
- Practiced maintaining the relative order of unique elements.
- Improved understanding of array traversal and pointer movement.
