class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long p1 = (long) nums[n - 1] * nums[n - 2] * 100000;
        long p2 = (long) nums[0] * nums[1] * 100000;
        long p3 = (long) nums[0] * nums[n - 1] * -100000;
        return Math.max(p1, Math.max(p2, p3));
    }
}

