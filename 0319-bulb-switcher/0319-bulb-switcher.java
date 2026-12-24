class Solution {
    public int bulbSwitch(int n) {
    double ans  = 0;

        if(n==1){
            return 1;
        }

        if(n>=2){

            ans =   Math.sqrt(n);
        }

        return (int)ans;
        
    }
}