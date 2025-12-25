# 323. Number of Connected Components in an Undirected Graph

Difficulty: Medium  
Topics: Graph, DFS, BFS, Union Find

---

## Problem Statement

You are given an undirected graph with n nodes labeled from 0 to n - 1.

- n represents the number of nodes
- edges[i] = [ai, bi] indicates an undirected edge between ai and bi

Return the number of connected components in the graph.

A connected component is a group of nodes where each node is reachable from any other node in the same group.

---

## Examples

Example 1:
Input:
n = 5
edges = [[0,1],[1,2],[3,4]]
Output:
2

Example 2:
Input:
n = 5
edges = [[0,1],[1,2],[2,3],[3,4]]
Output:
1

---

## Constraints

- 1 <= n <= 2000
- 1 <= edges.length <= 5000
- edges[i].length == 2
- 0 <= ai <= bi < n
- ai != bi
- No repeated edges
