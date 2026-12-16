class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if (n < 2) {
            return n;
        }
        int res = 0, l = 0;
        Map<Character, Integer> lastOcc = new HashMap<>();
        for (int r = 0; r < n; r++) {
            if (lastOcc.containsKey(s.charAt(r))) {
                l = Math.max(lastOcc.get(s.charAt(r)) + 1, l);
            }
            lastOcc.put(s.charAt(r), r);
            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}