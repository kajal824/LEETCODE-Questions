class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int[] diff = new int[rocks.length];
        for(int i=0; i<rocks.length ; i++){
            diff[i] = capacity[i]-rocks[i];

            
        }

        Arrays.sort(diff);

        int ans = 0; 
        int cnt = 0;

        for(int i=0; i<diff.length; i++){
            cnt += diff[i];

            if(cnt>additionalRocks){
                break;
                
            }
            ans++;
        }

        return ans;

        
    }
}