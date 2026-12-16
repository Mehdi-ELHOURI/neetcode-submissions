class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if (n < 2) {
            return n;
        }
        int res = 0, l = 0, r = 0;
        Map<Character, Integer> lastOcc = new HashMap<>();
        while (r < n && l <= r) {
            if (lastOcc.containsKey(s.charAt(r))) {
                res = Math.max(res, r - l);
                l = Math.max(l, lastOcc.get(s.charAt(r)) + 1);
            }
            lastOcc.put(s.charAt(r), r);
            r++;
        }
        return Math.max(res, r - l);
    }
}