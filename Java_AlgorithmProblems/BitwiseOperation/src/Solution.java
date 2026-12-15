public class Solution {
    // 面试题01.01
    public boolean isUnique(String astr) {
        char[] arr = astr.toCharArray();
        int x = arr[0];
        for (int i = 0; i < astr.length(); i++) {
            x ^= arr[i];
        }
        if (x == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

    }
}
