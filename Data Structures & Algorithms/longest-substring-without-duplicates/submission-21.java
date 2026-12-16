class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if (n < 2) {
            return n;
        }
        int res = 0, l = 0, r = 0;
        Set<Character> curr = new HashSet<>();
        while (r < n) {
            if (!curr.add(s.charAt(r))) {
                res = Math.max(res, r - l);
                r = ++l;
                curr = new HashSet<>();
            } else {
                r++;
            }
        }
        return Math.max(res, r - l);
    }
}
