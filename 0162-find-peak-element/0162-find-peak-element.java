class Solution {
    public int findPeakElement(int[] nums) {

        int n = nums.length;

        int l = 1;
        int h = n-2;
        if(n==1){
            return 0;
        }
        if(nums[0]>nums[1]){
            return 0;
        }
        if(nums[n-1]>nums[n-2]){
            return n-1;
        }

        while(l<=h){
            int mid = l+(h-l)/2;
            int mx = Integer.MIN_VALUE;

            if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]){
               // mx = nums[mid];
               return mid;

            }else if(nums[mid]>nums[mid-1]){
                l = mid+1;
            }else{
                h = mid-1;
            }
        
            
        }
        return -1;
        
    }
}