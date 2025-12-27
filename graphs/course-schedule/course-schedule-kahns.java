class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] adjlist = new List[numCourses];
        Queue<Integer> queue = new LinkedList<>();
        int[] indegree = new int[numCourses];
        for(int i=0;i<numCourses;i++)
            adjlist[i] = new ArrayList<>();


        //create adjacency list and indegree of all nodes
        for(int[] e: prerequisites){
            adjlist[e[1]].add(e[0]);
            indegree[e[0]]++;
        }    

        //push all nodes whose indegree is zero to queue
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0)
                queue.add(i);
        }

        int cnt = 0;
        while(!queue.isEmpty()){
            int curr = queue.poll();
            cnt++;

            for(int nbr : adjlist[curr]){
                indegree[nbr]--;
                if(indegree[nbr] == 0)
                    queue.add(nbr);
            }
        }

        return cnt == numCourses;
    }
}

/* 
Time complexity: O(m+n)

Initializing the adj list takes O(m) time as we go through all the edges. The indegree array take O(n) time.
Each queue operation takes O(1) time, and a single node will be pushed once, leading to O(n) operations for n nodes. We iterate over the neighbors of each node that is popped out of the queue iterating over all the edges once. Since there are total of m edges, it would take O(m) time to iterate over the edges.
Space complexity: O(m+n)

The adj arrays takes O(m) space. The indegree array takes O(n) space.
The queue can have no more than n elements in the worst-case scenario. It would take up O(n) space in that case.
*/