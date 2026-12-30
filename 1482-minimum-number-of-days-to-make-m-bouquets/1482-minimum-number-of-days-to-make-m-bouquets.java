class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int mn = Integer.MAX_VALUE;
        int mx = 0;
        for (int i = 0; i < bloomDay.length; i++) {
            mn = Math.min(mn, bloomDay[i]);
            mx = Math.max(mx, bloomDay[i]);
        }

        int l = mn;
        int h = mx;
        int ans = -1;

        while (l <= h) {
            int mid = l + (h - l) / 2;
            int b = 0;
            int cnt = 0;

            for (int i = 0; i < bloomDay.length; i++) {
                if (bloomDay[i] <= mid) {
                    cnt++;
                    if (cnt == k) {
                        b++;
                        cnt = 0;
                    }
                } else {
                    cnt= 0;
                }
            }

            if (b >= m) {
                ans = mid;
                h = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }
}
