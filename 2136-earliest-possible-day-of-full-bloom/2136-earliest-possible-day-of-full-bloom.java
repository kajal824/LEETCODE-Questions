

class Solution {
    public int earliestFullBloom(int[] plantTime, int[] growTime) {
        int n = plantTime.length;
        List<int[]> pairs = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            pairs.add(new int[]{plantTime[i], growTime[i]});
        }

       
        Collections.sort(pairs, (a, b) -> Integer.compare(b[1], a[1]));

        int currentPlantDay = 0;
        int maxBloomDay = 0;

        for (int[] p : pairs) {
            currentPlantDay += p[0];
            maxBloomDay = Math.max(maxBloomDay, currentPlantDay + p[1]);
        }

        return maxBloomDay;
    }
}
