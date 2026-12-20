class Solution {
    public double extremumRatioSum(int[] nums) {
        double sum = 0;
        for(int i =0; i<nums.length; i++){
            int mx = nums[i];
            int mn = nums[i];
            for(int j=i ;j<nums.length; j++){
                if(nums[j]>mx) mx = nums[j];
                if(nums[j]<mn) mn = nums[j];

                sum += (double) mx/mn ;
                
            }
        }
        return sum ;
        
    }
}