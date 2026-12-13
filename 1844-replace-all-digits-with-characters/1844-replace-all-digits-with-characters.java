class Solution {
    public String replaceDigits(String s) {
        char[] alfa = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
                'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };

        int i = 0;
        int j = 1;
        StringBuilder sb = new StringBuilder();

        while (j < s.length()) {
            char lett = s.charAt(i);
            int shift = s.charAt(j) - '0';

            sb.append(lett);
            sb.append(alfa[(lett - 'a') + shift]);
            i += 2;
            j += 2;

        }
        if (i < s.length()) {
            sb.append(s.charAt(i));
        }

        return sb.toString();

    }
}