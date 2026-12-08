class Solution {
    public int brokenCalc(int startValue, int target) {
        int cnt = 0;
        if (startValue == target) {
            return 0;
        }
        if (startValue > target) {
            return startValue - target;
        }
        while (target > startValue) {
           if(target%2==0){
            cnt++;
            target/=2;
           }else{
            target += 1;
            cnt++;
           }
        }
        return cnt + (startValue - target);
    }
}
