class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> v = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            v.add(new ArrayList<>());
        }
        int[] vis = new int[numCourses];
        int[] rst = new int[numCourses];
        for (int[] x : prerequisites) {
            v.get(x[1]).add(x[0]);
        }

        for(int i=0;i<numCourses;i++){
            if(vis[i] == 0)
                if(dfs(i, vis, rst, v))
                    return false;
        }

        return true;
    }

    public boolean dfs(int curr, int[] vis, int[] stack, List<List<Integer>> adj){
        vis[curr] = 1;
        stack[curr] = 1;

        for(int nbr : adj.get(curr)){
            if(vis[nbr] == 0){
                if(dfs(nbr, vis, stack, adj))
                    return true;
            }
            else{
                if(stack[nbr] == 1)
                    return true;
            }
        }
        stack[curr] = 0; 
        return false;
    }
}


// Time complexity:O(V+E)
// Space complexity:O(V+E)