public class Solution {
    // 724 寻找数组的中心下标
    public int pivotIndex0(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;
        int[] dp = new int[n+1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i - 1] + nums[i - 1];
        }
        for (int i = 1; i <= n; i++) {
            if (dp[i-1] == (dp[n] - dp[i])) {
                return i-1;
            }
        }
        return -1;
    }
    public int pivotIndex(int[] nums) {
        int total = 0, left = 0;
        for (int num : nums) total += num;
        for (int i = 0; i < nums.length; i++) {
            if (left == total - left - nums[i]) {
                return i;
            }
            left += nums[i];
        }
        return -1;
    }
}
