class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Deque<Integer> mono = new ArrayDeque<>();
        for(int i = 0; i < n ; i++) {
            res[i] = 0;
            while (mono.size() > 0 && temperatures[i] > temperatures[mono.peekLast()]) {
                res[mono.peekLast()] = i - mono.pollLast();
            }
            mono.offerLast(i);  
        }
        return res;
    }
}