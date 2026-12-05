# 283. Move Zeroes

- **Platform:** LeetCode
- **Problem Link:** [Move Zeroes](https://leetcode.com/problems/move-zeroes/)
- **Difficulty:** Easy
- **Topic:** Arrays, Two Pointers
- **Language:** Java

## Problem Description

Given an integer array `nums`, move all `0's` to the end of it while maintaining the relative order of the non-zero elements.

The operation must be performed in-place without making a copy of the array.

## Approach: Two Pointers

Used the Two Pointer technique to move all non-zero elements to the beginning while shifting zeroes to the end.

1. Initialize a pointer `i = 0` to track the position where the next non-zero element should be placed.
2. Use another pointer `j = 0` to traverse the entire array.
3. Check whether `nums[j]` is non-zero.
4. If it is non-zero:
   - Swap `nums[i]` and `nums[j]`.
   - Increment `i`.
5. If it is zero, continue traversing without changing `i`.
6. After traversing the array, all zeroes will be at the end.

## Example

**Input:**
```text
nums = [0, 1, 0, 3, 12]
```

**Output:**
```text
[1, 3, 12, 0, 0]
```

## Complexity Analysis

- **Time Complexity:** O(n) – Each element is visited exactly once.
- **Auxiliary Space Complexity:** O(1) – The array is modified in-place without using an additional array.

## Key Learnings

- Practiced the Two Pointer technique.
- Learned how to move elements in-place.
- Understood how to maintain the relative order of non-zero elements.
- Improved understanding of array traversal and swapping.
