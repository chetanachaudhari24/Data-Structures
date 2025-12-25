class Solution {
    public int countComponents(int n, int[][] edges) {
        //create adjacency list
        ArrayList<Integer>[] adjlist = new ArrayList[n];
        boolean[] visited = new boolean[n];

        for(int i=0;i<n;i++){
            adjlist[i] = new ArrayList<>();
            visited[i] = false;
        }   

        for(int[] e : edges){
            int u = e[0];
            int v = e[1];
            adjlist[u].add(v);
            adjlist[v].add(u);
            //because it is undirected graph
        }

        //count connected components
        int cnt = 0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                // dfs(i, adjlist, visited);
                bfs(i, adjlist, visited);
                cnt++;
            }
        }

        return cnt;
    }

    public void dfs(int parent, List<Integer>[] adjlist, boolean[] visited){
        visited[parent] = true;
        for(Integer nbr: adjlist[parent]){
            if(!visited[nbr]){
                dfs(nbr, adjlist, visited);
            }
        }
    }


    public void bfs(int parent, List<Integer>[] adjlist, boolean[] visited){
        Queue<Integer> queue = new LinkedList<>();

        queue.add(parent);

        while(!queue.isEmpty()){
            int curr = queue.poll();
            visited[curr] = true;

            for(Integer nbr : adjlist[curr]){
                if(!visited[nbr]){
                    queue.add(nbr);
                }
            }
        }
    }


}


// Time complexity: O(E+V).
// Building the adjacency list will take O(E) operations, as we iterate over the list of edges once, and insert each edge into two lists.
// During the DFS traversal, each vertex will only be visited once. This is because we mark each vertex as visited as soon as we see it, and then we only visit vertices that are not marked as visited. In addition, when we iterate over the edge list of each vertex, we look at each edge once. This has a total cost of O(E+V).
// Space complexity: O(E+V).
// Building the adjacency list will take O(E) space. To keep track of visited vertices, an array of size O(V) is required. Also, the run-time stack for DFS will use O(V) space.