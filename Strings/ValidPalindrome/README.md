# 125. Valid Palindrome

- **Platform:** LeetCode
- **Problem:** [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)
- **Difficulty:** Easy
- **Topic:** Two Pointers, Strings
- **Language:** Java

## Approach

Used the Two Pointer technique.

1. Convert the string into lowercase.
2. Remove all characters except alphabets and numbers.
3. Initialize two pointers:
   - `i` at the beginning.
   - `j` at the end.
4. Compare characters at both pointers.
5. If they don't match, return false.
6. If they match, move both pointers towards the center.
7. If all characters match, return true.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Auxiliary Space Complexity:** O(n) due to the cleaned string.

## Key Learning

Learned how the Two Pointer technique can efficiently check whether a string is a palindrome.
