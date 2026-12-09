import java.util.HashMap;
import java.util.Map;

public class Solution {
    // 724 寻找数组的中心下标
    public int pivotIndex0(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i - 1] + nums[i - 1];
        }
        for (int i = 1; i <= n; i++) {
            if (dp[i - 1] == (dp[n] - dp[i])) {
                return i - 1;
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

    // 238
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }
        int[] answer = new int[n];
        for (int i = 0; i < n; i++) {
            answer[i] = prefix[i] * suffix[i];
        }
        return answer;
    }

    // 560 和为K的子数组
    public int subarraySum(int[] nums, int k) {
        // 这题没单调性 不能用双指针优化
        Map<Integer, Integer> hash = new HashMap<>();
        hash.put(0, 1);
        int sum = 0, ret = 0;
        for (int x : nums) {
            sum += x;
            ret += hash.getOrDefault(sum - k, 0);
            hash.put(sum, hash.getOrDefault(sum, 0) + 1);
        }
        return ret;
    }

    // 974
    public int subarraysDivByK(int[] nums, int k) {
        return 0;
    }

    public static void main() {
        int[] nums = new int[]{0, 1, 2, 3, 4};

    }
}
