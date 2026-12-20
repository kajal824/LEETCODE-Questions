class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String s2 = "";
        for (int i = 0; i < words.length; i++) {
            s2 += words[i];
            if (s2.length() >= s.length()) {
                break;
            }
        }
        
        if (s2.length() != s.length()) {
            return false;
        }
        
        int i = 0;
        int j = 0;
        while (i < s.length()) {
            if (s.charAt(i) == s2.charAt(j)) {
                i++;
                j++;
            } else {
                return false;
            }
        }
        return true;
    }
}
