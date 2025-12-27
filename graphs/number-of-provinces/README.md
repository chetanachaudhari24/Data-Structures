# 547. Number of Provinces

Difficulty: Medium  
Topic: Graph, DFS, BFS, Union Find  

There are n cities, some of which are connected directly or indirectly.

If city a is directly connected to city b, and city b is directly connected to city c, then city a is indirectly connected to city c.

A province is a group of cities that are directly or indirectly connected, with no connections to cities outside the group.

You are given an n x n adjacency matrix isConnected where:
isConnected[i][j] = 1 means city i and city j are directly connected  
isConnected[i][j] = 0 means no direct connection  

Return the total number of provinces.

Example 1
Input:  isConnected = [[1,1,0],[1,1,0],[0,0,1]]
Output: 2

Example 2
Input:  isConnected = [[1,0,0],[0,1,0],[0,0,1]]
Output: 3

Approach
This problem is solved by finding the number of connected components in an undirected graph.
Use DFS or BFS to traverse connected cities.
Each new traversal indicates a new province.

Time and Space Complexity
Time Complexity: O(n^2)
Space Complexity: O(n)

Constraints
1 <= n <= 200
n == isConnected.length
n == isConnected[i].length
isConnected[i][j] is 0 or 1
isConnected[i][i] == 1
isConnected[i][j] == isConnected[j][i]

Tags
Graph, DFS, BFS, Union Find, Connected Components