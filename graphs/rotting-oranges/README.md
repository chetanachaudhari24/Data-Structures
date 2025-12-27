# 994. Rotting Oranges

Difficulty: Medium
Topics: Breadth-First Search (BFS), Matrix, Queue
Companies: Amazon, Google, Microsoft, Facebook

--------------------------------------------------

## Problem Description

You are given an m x n grid where each cell can have one of three values:

0 representing an empty cell
1 representing a fresh orange
2 representing a rotten orange

Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.

Return the minimum number of minutes that must elapse until no cell has a fresh orange.
If this is impossible, return -1.

--------------------------------------------------

## Approach

- Use Breadth-First Search (BFS)
- Add all initially rotten oranges to a queue
- Traverse the grid minute by minute
- Convert adjacent fresh oranges into rotten ones
- Count minutes until no fresh oranges remain

--------------------------------------------------

## Examples

Example 1:
Input:
grid = [[2,1,1],[1,1,0],[0,1,1]]
Output:
4

Example 2:
Input:
grid = [[2,1,1],[0,1,1],[1,0,1]]
Output:
-1
Explanation:
The orange in the bottom left corner is never rotten because rotting only happens 4-directionally.

Example 3:
Input:
grid = [[0,2]]
Output:
0
Explanation:
There are no fresh oranges initially.

--------------------------------------------------

## Complexity Analysis

Time Complexity: O(m * n)
Space Complexity: O(m * n)

--------------------------------------------------

## Constraints

m == grid.length
n == grid[i].length
1 <= m, n <= 10
grid[i][j] is 0, 1, or 2

--------------------------------------------------

## LeetCode Link

https://leetcode.com/problems/rotting-oranges/
