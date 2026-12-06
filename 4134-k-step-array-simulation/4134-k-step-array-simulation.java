

class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;

        for (int st = 0; st< k; st++) {
            
            int[] upd = Arrays.copyOf(nums, n);

            for (int i = 0; i < n; i++) {
               
                if (i > 0 && nums[i] > nums[i - 1]) {
                    upd[i] += 1;
                }
                
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    upd[i] -= 1;
                }
            }

            
            nums = upd;
        }

        return nums;
    }
}
