
class Solution {
    public int longestPalindrome(String[] words) {
        HashMap<String, Integer> mp = new HashMap<>();
        int n = words.length;

        for (int i = 0; i < n; i++) {
            mp.put(words[i], mp.getOrDefault(words[i], 0) + 1);
        }

        int ans = 0;
        boolean c = false;
        int i = 0;

        while (i < n) {
            String w = words[i];

            if (mp.get(w) > 0) {
                String rev = "" + w.charAt(1) + w.charAt(0);

                if (w.equals(rev)) {
                    if (mp.get(w) >= 2) {
                        ans += 4;
                        mp.put(w, mp.get(w) - 2);
                    } else if (!c) {
                        ans += 2;
                        mp.put(w, 0);
                        c = true;
                    }
                } else if (mp.getOrDefault(rev, 0) > 0) {
                    ans += 4;
                    mp.put(w, mp.get(w) - 1);
                    mp.put(rev, mp.get(rev) - 1);
                }
            }
            i++;
        }

        return ans;
    }
}
