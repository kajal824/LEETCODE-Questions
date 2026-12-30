class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 0;
        for (int pile : piles) {
            r = Math.max(r, pile);
        }

        int ans = r;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            long sum = 0;

            for (int i = 0; i < piles.length; i++) {
                sum += (piles[i] + mid - 1) / mid;
            }

            if (sum <= h) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }
}
