
class Solution {
    public int candy(int[] ratings) {
        int cndy = 0;
        int[] rg = new int[ratings.length];
        int[] lef = new int[ratings.length];

        Arrays.fill(lef, 1);
        Arrays.fill(rg, 1);

        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                lef[i] = lef[i - 1] + 1;
            }
        }

        for (int i = ratings.length - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                rg[i] = rg[i + 1] + 1;
            }
        }

        for (int i = 0; i < ratings.length; i++) {
            cndy += Math.max(rg[i], lef[i]);
        }

        return cndy;
    }
}
