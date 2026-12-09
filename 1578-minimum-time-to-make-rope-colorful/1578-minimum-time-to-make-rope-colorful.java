class Solution {
    public int minCost(String colors, int[] neededTime) {

        int mx = 0;
        int mxtime = 0;
        for(int i=0; i<colors.length(); i++){
            if(i>0&&colors.charAt(i)!=colors.charAt(i-1)){
                mxtime = 0;
            }

           mx += Math.min(mxtime, neededTime[i]);
            mxtime = Math.max(mxtime, neededTime[i]);

        }
        return mx;
        
    }
}