class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh = 0;
        int rot = 0;
        int total = 0;
        Queue<int[]> queue = new LinkedList<>();

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 2){
                    queue.add(new int[]{i,j,0});
                    rot++;
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int[][] dir = new int[][]{{0,1}, {0,-1}, {1,0}, {-1,0}};
        int time = 0;

        while(!queue.isEmpty()){
            int[] pair = queue.poll();
            int t = pair[2];

            time = Math.max(time, t);

            for(int[] d: dir){
                int x = pair[0] + d[0];
                int y = pair[1] + d[1];


                if(x<0 || y<0 || x>=grid.length || y>=grid[0].length || grid[x][y] != 1)
                    continue;

                grid[x][y] = 2;
                fresh--;
                rot++;
                queue.add(new int[]{x,y,t+1});
            }
        }

        if(fresh==0)
            return time;
        return -1;
    }
}


// Time Complexity: O(n × n × 4) In the worst case, every cell in the grid may contain an orange, and for each rotten orange we explore 4 directions (up, down, left, right). So we iterate through all cells (n × n) and perform 4 operations per orange. Hence, the complexity becomes O(n × n × 4), which simplifies to O(n²).

// Space Complexity: O(n × n) In the worst case, all the oranges might be rotten and will be stored in the queue simultaneously. The maximum size of the queue can be equal to the total number of oranges in the grid, i.e., n × n. Therefore, the space complexity is O(n²).