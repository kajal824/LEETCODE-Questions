class Solution {
    public int maximum69Number(int num) {
        int s = num;
        int mx = num;
        int place = 1;

        while (s != 0) {
            int dig = s % 10;
            if (dig == 6) {
                int candidate = num + (3 * place);
                mx = Math.max(mx, candidate);
            }
            place *= 10;
            s /= 10;
        }
        return mx;
    }
}
