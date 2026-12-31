class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int mx = 0;
        int sum = 0;


        for(int i=0; i<weights.length; i++){
            mx = Math.max(mx, weights[i]);

            sum +=  weights[i];
        }

        int l = mx;
        int h = sum;

        while(l<=h){
            int mid = l+(h-l)/2;

            int daysneed= 1;
            int load = 0;
            

            for(int i=0; i<weights.length; i++){

                
                if(load+weights[i]<=mid){
                    load+=weights[i];
                }else{
                    daysneed +=1;

                    load = weights[i]; 
                }
            }

            if(daysneed<=days){
                h = mid-1;
            }else{
                l = mid+1;
            }
        }

        return l;


        
    }
}