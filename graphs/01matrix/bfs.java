class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<Pair> q = new LinkedList<>();
        int[][] dir = new int[][]{{0,1}, {0,-1}, {1,0}, {-1,0}};

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j] == 0){
                    visited[i][j] = true;
                    q.add(new Pair(i,j,0));
                }
            }
        }

        while(!q.isEmpty()){
            Pair pair = q.poll();
            int i = pair.i;
            int j = pair.j;
            int dist = pair.d;

            for(int[] d: dir){
                int x = i+d[0];
                int y = j+d[1];
                if(x<0 || y<0 || x>=m || y>=n || visited[x][y])
                    continue;
                visited[x][y] = true;
                mat[x][y] = dist+1;
                q.add(new Pair(x,y,dist+1));
            }
        }
    return mat;   
    }
}

class Pair{
    int i;
    int j;
    int d;

    public Pair(int i, int j, int d){
        this.i = i;
        this.j = j;
        this.d = d;
    }
}



/*
Given m as the number of rows and n as the number of columns,

Time complexity: O(m⋅n)

The BFS never visits a node more than once due to seen. Each node has at most 4 neighbors, so the work done at each node is O(1). This gives us a time complexity of O(m⋅n), the number of nodes.

Space complexity: O(m⋅n)

Note: some people may choose to modify the input mat instead of creating a copy matrix and using seen.

It is generally not considered good practice to modify the input, especially if it's an array as they are passed by reference. Even then, you would only be saving on auxiliary space - if you modify the input as part of your algorithm, you still need to count it towards the space complexity.

We could also elect to not count matrix as part of the space complexity as it serves only as the output and the output does not count towards the space complexity if it is not used in any logic during the algorithm.

There is a lot of nuance when it comes to these decisions and you should always clarify your decisions with the interviewer.

In our implementation, seen and queue uses O(m⋅n) space regardless of interpretation, so that is our space complexity.
*/ 