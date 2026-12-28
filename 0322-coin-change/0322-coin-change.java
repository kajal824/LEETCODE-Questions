class Solution {
    public int coinChange(int[] coins, int amount) {

        int[][] dp = new int[coins.length+1][amount+1];

        for(int[] a: dp){
            Arrays.fill(a, -1);
        }


       int ans =  solve(coins, amount, 0, dp);

       if(ans>=Integer.MAX_VALUE){
        return -1;
       }

       return ans;
        
    }

    public int solve(int[] coins, int amount, int i, int[][] dp ){
        
        if(amount==0){
            return 0;
        }
        if(i==coins.length){
            return Integer.MAX_VALUE; 
        }

        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
        int inc =Integer.MAX_VALUE ;
        
        int mn = Integer.MAX_VALUE;
        if(coins[i]<=amount){
           int res =  solve(coins, amount-coins[i], i, dp);
           if(res!=Integer.MAX_VALUE ){
            inc = 1+res;
           }
        }
       int  exc = solve(coins, amount, i+1, dp);

        return dp[i][amount]=  Math.min(inc,exc);

       
    }
}