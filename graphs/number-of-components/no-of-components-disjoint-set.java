class Solution {
    public int countComponents(int n, int[][] edges) {
        DisjointSet ds = new DisjointSet(n);

        for(int[] e: edges){
            ds.union(e[0], e[1]);
        }

        return ds.noOfComponents(); 
    }
}

class DisjointSet{
    int[] parent;
    int[] rank;
    int cnt;

    public DisjointSet(int n){
        parent = new int[n];
        rank = new int[n];
        for(int i=0;i<n;i++){
            parent[i] = i;
            rank[i] = 0;
        }
        cnt = n;
    }

    public int find(int u){
        if(u == parent[u])
            return u;
        return parent[u] = find(parent[u]);
    }

    public void union(int u, int v){
        int parent_u = find(u);
        int parent_v = find(v);

        if(parent_u == parent_v)
            return;
        
        //to count number of components once union happens
        cnt--;
        if(rank[parent_u] < rank[parent_v]){
            parent[parent_u] = parent_v;
        }
        else if(rank[parent_u] > rank[parent_v]){
            parent[parent_v] = parent_u;
        }
        else{
            parent[parent_u] = parent_v;
            rank[parent_v]++;
        }
    }

    public int noOfComponents(){
        return cnt;
    }
}

// Time complexity: O(V+E⋅α(n)).
// Iterating over every edge requires O(E) operations, and for every operation, we are performing the combine method which is O(α(n)), where α(n) is the inverse Ackermann function. We also require O(V) time to initialize the DSU arrays.
// Space complexity: O(V).
// Storing the representative/immediate-parent of each vertex takes O(V) space. Furthermore, storing the size of components also takes O(V) space.