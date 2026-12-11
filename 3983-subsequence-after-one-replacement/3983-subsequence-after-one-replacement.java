class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n>m){
            return false;
        }
        int[] ans =  new int[n];
        int tti = 0;

        for(int i=0; i<n; i++){

            while(tti <m && t.charAt(tti) != s.charAt(i)){
                tti++;
            }

            ans[i] = tti;
            if(tti<m){
                tti++;
            }
        }
            if(ans[n-1]<m){
                return true;
                
            }

            int[] ans2 = new int[n];

            tti = m-1;

            for(int i= n-1; i >=0; i--){
                while(tti>=0 && t.charAt(tti) != s.charAt(i)){
                    tti--;
                }
                ans2[i] = tti;

                if(tti>=0){
                    tti--;
                }
            }
            for(int i=0; i<n; i++){
                int lb = (i==0) ? -1 : ans[i-1];
                int rb = (i==n-1) ? m : ans2[i+1];

                if(lb <m && rb >=0 && rb-lb >=2){

                    return true;
                    
                }
            }
        
        return false;
    }
}