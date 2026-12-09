class Solution {
    public boolean checkValidString(String s) {
        int mx = 0;
        int mn = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='('){
                mx += 1;
                mn +=1; 

            }else if(ch==')'){
                mx -= 1;
                mn -= 1;
            }else{
                mx += 1;
                mn -=1;
            }

            if(mn<0){
                mn = 0;
            }
            if(mx<0){
                return false;
            }
        }

        return mn==0;
        
    }
}