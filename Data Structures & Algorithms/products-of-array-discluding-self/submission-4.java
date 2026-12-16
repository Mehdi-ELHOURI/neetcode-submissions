class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n], post = new int[n], res = new int[n];
        pre[0] = post[n - 1] = 1;
        for (int i = 1; i < n; i++) {
            pre[i] = nums[i - 1] * pre[i - 1];
            post[n - 1 - i] = nums[n - i] * post[n - i];
        }
        for (int i = 0; i < n; i++) {
            res[i] = pre[i] * post[i];
        }
        return res;
    }
}
