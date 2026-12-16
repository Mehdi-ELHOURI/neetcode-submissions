class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if (n < 2) {
            return n;
        }
        int res = 0, l = 0, r = 0;
        Set<Character> seen = new HashSet<>();
        while (r < n) {
            while (seen.contains(s.charAt(r))) {
                seen.remove(s.charAt(l++));
            }
            seen.add(s.charAt(r));
            res = Math.max(res, seen.size());
            r++;
        }
        return res;
    }
}
