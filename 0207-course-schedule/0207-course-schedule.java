class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        List<List<Integer>> l = new ArrayList<>();
        int[] indg = new int[ numCourses];
        for(int i=0; i<numCourses; i++){
            l.add(new ArrayList<>());

        }

        for(int arr[]:prerequisites ){
            int u = arr[0];
            int v = arr[1];


            l.get(u).add(v);
            indg[v]++;
        }

        int cnt = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<indg.length; i++){
            if(indg[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int rv = q.poll();
            cnt++;

            for(int ngh:l.get(rv)){

                indg[ngh]--;
                
                    if (indg[ngh] == 0) {
                    q.add(ngh);
                    }

                

            }
        }

        return cnt==numCourses;
        
    }
}