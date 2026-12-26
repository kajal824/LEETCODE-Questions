class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> mp = new HashMap<>();

        mp.put(0,1);

        int cnt = 0;
        int csum = 0;

        for(int i=0; i<nums.length; i++){
            csum += nums[i];

            if(mp.containsKey(csum-k)){
                cnt += mp.get(csum-k);
            }

            mp.put(csum, mp.getOrDefault(csum, 0)+1);
        }

        

        return cnt;
        
    }
}