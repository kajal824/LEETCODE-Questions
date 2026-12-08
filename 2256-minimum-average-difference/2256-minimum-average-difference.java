class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIdx = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];
            long rightSum = sum - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == nums.length - 1) ? 0 : rightSum / (nums.length - i - 1);

            long ans = Math.abs(leftAvg - rightAvg);

            if (ans < minDiff) {
                minDiff = ans;
                minIdx = i;
            }
        }

        return minIdx;
    }
}
