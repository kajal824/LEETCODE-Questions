class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lb = lowerBound(nums, target);
        
        if (lb == nums.length || nums[lb] != target) {
            return new int[]{-1, -1};
        }
        
        int ub = upperBound(nums, target);
        return new int[]{lb, ub - 1};
    }

    private int lowerBound(int[] nums, int target) {
        int l = 0, h = nums.length - 1;
        int ans = nums.length;
        
        while (l <= h) {
            int mid = l + (h - l) / 2;
            if (nums[mid] >= target) {
                ans = mid;
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    private int upperBound(int[] nums, int target) {
        int l = 0, h = nums.length - 1;
        int ans = nums.length;
        
        while (l <= h) {
            int mid = l + (h - l) / 2;
            if (nums[mid] > target) {
                ans = mid;
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }
}
