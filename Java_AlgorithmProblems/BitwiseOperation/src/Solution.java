public class Solution {
    // 191
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    // 338
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        int i = 0, j = 0;
        while (j <= n) {
            int count = 0, tmp = j;
            while (tmp != 0) {
                if ((tmp & 1) == 1) {
                    count++;
                }
                tmp = tmp >> 1;
            }
            ans[i++] = count;
            j++;
        }
        return ans;
    }

    // 461
    public int hammingDistance(int x, int y) {
        int xor = x ^ y; // 不同的位置变成1
        // 问题转化成 计算一个数的二进制位的2的数量
        int count = 0;
        for (int i = 0; i <= 31; i++) {
            int t = xor >> i;
            if ((t & 1) == 1) {
                count++;
            }
        }
        return count;
    }

    // 136
    public int singleNumber(int[] nums) {
        int ret = 0;
        for (int i : nums) {
            ret ^= i;
        }
        return ret;
    }

    // 260
    public int[] singleNumber3(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        // xor为1的最低位说明这两个数不一样 此时我们按照这个分组 就可以把这两个单身狗分到不同的两组
        int pos = -1;
        for (int i = 0; i <= 31; i++) {
            if ((xor >> i & 1) == 1) {
                pos = i;
            }
        }
        int[] ret = new int[2];
        for (int num : nums) {
            if (((num >> pos) & 1) == 1) {
                ret[0] ^= num;
            } else {
                ret[1] ^= num;
            }
        }
        return ret;
    }

    // 面试题01.01
    public boolean isUnique(String astr) {
        int[] arr = new int[26];
        char[] s = astr.toCharArray();
        for (int i = 0; i < s.length; i++) {
            arr[s[i] - 'a'] += 1;
            if (arr[s[i] - 'a'] > 1) {
                return false;
            }
        }
        return true;
    }

    // 位图版
    public boolean isUnique2(String astr) {
        if (astr.length() > 26) {
            return false;
        }
        int bitMap = 0;
        for (int i = 0; i < astr.length(); i++) {
            int x = astr.charAt(i) - 'a';
            if (((bitMap >> x) & 1) == 1) {
                return false;
            }
            bitMap |= 1 << x;
        }
        return true;
    }

    // 268
    public int missingNumber(int[] nums) {
        int need = 0;
        for (int i = 0; i <= nums.length; i++) {
            need ^= i;
        }
        for (int i = 0; i < nums.length; i++) {
            need ^= nums[i];
        }
        return need;
    }

    // 371 有点递归的味道吗
    public int getSum(int a, int b) {
        // a是 a ^ b 无进位相加 那我们就会缺少进位的信息 但是发现进位的信息可以靠 & << 获得
        // 那么最后的结果就是 a ^ b 加上 (a & b) << 1 但是没法相加 又但是 相加不就是我们需要解决的吗
        // 直接循环起来 那么停止的条件是什么呢 b一旦为0那么 a不就是相加的最后结果了吗 不用再进位了
        while (b != 0) {
            int aNew = a ^ b;
            int bNew = (a & b) << 1;
            a = aNew;
            b = bNew;
        }
        return a;
    }

    // 137
    public int singleNumber2(int[] nums) {
        int ret = 0;
        for (int i = 0; i < 32; i++) { // 依次修改 ret 中的每⼀个⽐特位
            int sum = 0;
            for (int x : nums) { // 统计 nums 中所有的数的第 i 位的和
                if ((x >> i & 1) == 1) {
                    sum++;
                }
            }
            sum %= 3;
            if (sum == 1) {
                ret |= 1 << i;
            }
        }
        return ret;
    }

    // 17.39
    public int[] missingTwo(int[] nums) {
        int n = nums.length + 2;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum ^= i;
        }
        for (int x : nums) {
            sum ^= x;
        }
        // 得到缺少的两个数的异或
        int pos = -1;
        for (int i = 0; i <= 31; i++) { // 找到最低位不同
            if (((sum >> i) & 1) == 1) {
                pos = i;
            }
        }
        int[] ret = new int[2];
        for (int i = 1; i <= n; i++) { // 把这两个数分组 两组合起来是 1~N 的 两组里面各有一个数字是原本没有的
            if (((i >> pos) & 1) == 1) {
                ret[0] ^= i;
            } else {
                ret[1] ^= i;
            }
        }
        for (int x : nums) { //
            if (((x >> pos) & 1) == 1) { // 把原数组有的异或掉剩下的就是最早不存在的
                ret[0] ^= x;
            } else {
                ret[1] ^= x;
            }
        }
        return ret;
    }

    public static void main(String[] args) {

    }
}
