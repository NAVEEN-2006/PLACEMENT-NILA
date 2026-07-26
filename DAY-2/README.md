# 📘 Day 2 – Arrays: Array Traversal, Prefix Sum & In-place Operations

## 🎯 Objective

Learn and practice basic array techniques by solving common interview problems. This day's focus was on array traversal, prefix sums, and in-place operations while understanding their time and space complexity.

---

# 📚 Topics Covered

- Array Traversal
- Prefix Sum
- In-place Operations
- Brute Force Approach
- Single Pass Traversal

---

# 💻 Problems Solved

## 1️⃣ Two Sum (LeetCode #1)

**Pattern Used:** Brute Force (Nested Loops)

**Explanation:**
The array is traversed using two nested loops to check every possible pair of elements. If the sum of a pair equals the target value, their indices are returned.

**Time Complexity:** O(n²)

**Space Complexity:** O(1)

---

## 2️⃣ Best Time to Buy and Sell Stock (LeetCode #121)

**Pattern Used:** Single Pass / Minimum Price Tracking

**Explanation:**
The array is traversed once while keeping track of the minimum stock price seen so far. The maximum profit is updated whenever a better selling price is found.

**Time Complexity:** O(n)

**Space Complexity:** O(1)

---

## 3️⃣ Running Sum of 1D Array (LeetCode #1480)

**Pattern Used:** Prefix Sum

**Explanation:**
A new array stores the cumulative sum of the original array. Each element is calculated by adding the previous running sum to the current element.

**Time Complexity:** O(n)

**Space Complexity:** O(n)

---


# 📷 Output Screenshots
<img width="1917" height="970" alt="image" src="https://github.com/user-attachments/assets/f6b79f0c-f279-40ec-ba05-c37cf712ebb3" />
<img width="1917" height="961" alt="image" src="https://github.com/user-attachments/assets/e4d4284d-3481-4d7c-8b6f-74fc870433dc" />
<img width="1917" height="965" alt="image" src="https://github.com/user-attachments/assets/d73a1317-1487-4ff8-b2fa-d213ca90f2f8" />




---

# 📊 Complexity Summary

| Problem | Pattern | Time | Space |
|---------|---------|------|-------|
| Two Sum | Brute Force (Nested Loops) | O(n²) | O(1) |
| Best Time to Buy & Sell Stock | Single Pass / Minimum Tracking | O(n) | O(1) |
| Running Sum of 1D Array | Prefix Sum | O(n) | O(n) |

---

# 🎥 Project / Career Task

### Stock Profit Explanation (Under 2 Minutes)

The problem is to find the maximum profit that can be earned by buying a stock on one day and selling it on a later day. We can make only one buy and one sell. If no profit is possible, return 0.
Traverse the array once while keeping track of the minimum stock price seen so far. For each day's price, calculate the profit by subtracting the minimum price, and update the maximum profit if it is greater than the current maximum. This solves the problem efficiently in a single pass.

---

# 💼 Interview Question

## When is a prefix sum useful?

**My Answer:**

A prefix sum is useful when we need to calculate the sum of multiple ranges or subarrays efficiently. Instead of adding the elements repeatedly, we store cumulative sums once and use them to answer range sum queries quickly.

---

# ⏱ Time Spent

**2 Hours** *10AM - 12PM*

---

# 📖 What I Learned

- Learned different ways to traverse an array efficiently.
- Understood how Prefix Sum works to calculate cumulative sums.
- Learned how tracking the minimum value helps solve the stock profit problem in a single traversal.

---

# 🔧 Mistake Corrected

Instead of brute force appraoch,I optimised the solution using prefix sum which gives better time complexity.

---

# ❓ Doubt / Blocker

Need more practice identifying when to use Prefix Sum and when an in-place solution is more efficient than using an extra array.

---

## ✅ Day 2 Status

**Status:** Complete ✔️
