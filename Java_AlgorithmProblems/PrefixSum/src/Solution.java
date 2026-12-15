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
        Map<Integer, Integer> hash = new HashMap<>(); // <前缀和,次数>
        hash.put(0, 1);
        int sum = 0, ret = 0;
        for (int x : nums) {
            sum += x; // 计算当前位置的前缀和
            ret += hash.getOrDefault(sum - k, 0);
            hash.put(sum, hash.getOrDefault(sum, 0) + 1);
        }
        return ret;
    }

    // 974
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> hash = new HashMap<>(); // <前缀和的余数,次数>
        hash.put(0 % k, 1);
        int sum = 0, ret = 0;
        for (int x : nums) {
            sum += x;
            int r = (sum % k + k) % k;
            ret += hash.getOrDefault(r, 0);
            hash.put(r, hash.getOrDefault(r, 0) + 1);
        }
        return ret;
    }

    // 525
    public int findMaxLength1(int[] nums) {
        HashMap<Integer, Integer> hash = new HashMap<>();
        hash.put(0, -1); // <前缀和,第一次出现的下标>
        int sum = 0, maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) sum += 1;
            else sum -= 1;
            // 有相同值之后也不要更新
            if (hash.containsKey(sum)) {
                if (i - hash.get(sum) > maxLen) {
                    maxLen = i - hash.get(sum);
                }
                continue;
            }
            hash.put(sum, i);
        }
        return maxLen;
    }

    // 这种写法明显质量更高 上面的 hash.put(sum,i) 那行逻辑有点乱 下面这个解决得很好
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> hash = new HashMap<Integer, Integer>();
        hash.put(0, -1); // 默认存在一个前缀和为 0 的情况
        int sum = 0, ret = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += (nums[i] == 0 ? -1 : 1); // 计算当前位置的前缀和
            if (hash.containsKey(sum)) ret = Math.max(ret, i - hash.get(sum));
            else hash.put(sum, i);
        }
        return ret;
    }

    // 1314
    public int[][] matrixBlockSum1(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i + 1][j + 1] = dp[i][j + 1] + dp[i + 1][j] - dp[i][j] + mat[i][j];
            }
        }
        // 上面这种写法好一点
        /*for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i-1][j] + dp[i][j-1] - dp[i-1][j-1] + mat[i-1][j-1];
                }
            }
        }*/
        int[][] ret = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int x1 = Math.max(i - k, 0);
                int y1 = Math.max(j - k, 0);
                int x2 = Math.min(m - 1, i + k);
                int y2 = Math.min(n - 1, j + k);
                ret[i][j] = dp[x2 + 1][y2 + 1] - dp[x1][y2 + 1] - dp[x2 + 1][y1] + dp[x1][y1];
            }
        }
        return ret;
    }

    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;
        // 1. 预处理前缀和矩阵
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1] - dp[i - 1][j - 1] + mat[i - 1][j - 1];
        // 2. 使用
        int[][] ret = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                int x1 = Math.max(0, i - k) + 1, y1 = Math.max(0, j - k) + 1;
                int x2 = Math.min(m - 1, i + k) + 1, y2 = Math.min(n - 1, j + k) + 1;
                ret[i][j] = dp[x2][y2] - dp[x1 - 1][y2] - dp[x2][y1 - 1] + dp[x1 - 1][y1 - 1];
            }
        return ret;
    }


    public static void main() {
        int[] nums = new int[]{0, 1, 2, 3, 4};

    }
}
