class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> ans = new ArrayList<>();

        Collections.sort(bulbs);
        if(bulbs.size()==1){
            return bulbs;
        }

        for(int i=0; i<bulbs.size(); i++){
           if (i + 1 < bulbs.size() && bulbs.get(i).equals(bulbs.get(i + 1))) {
                i++; 
            } else {
                ans.add(bulbs.get(i));
            }
        }

        return ans;
        
    }
}