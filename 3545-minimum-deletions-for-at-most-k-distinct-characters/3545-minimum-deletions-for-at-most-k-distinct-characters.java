class Solution {
    public int minDeletion(String s, int k) {
    HashMap<Character , Integer> mp =new HashMap<>(); 

    for(char c : s.toCharArray()){
        mp.put(c, mp.getOrDefault(c, 0)+1);
    }



       
       int dif = mp.size()-k;

       if(dif<=0){
        return 0;
       }

       List<Integer> freq = new ArrayList<>(mp.values());
       Collections.sort(freq);
       int sum = 0;

       for(int i=0; i<dif; i++){
        sum+= freq.get(i);
       }
       return sum;


       
        
    }
}