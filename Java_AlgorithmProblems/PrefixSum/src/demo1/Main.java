package demo1;

import java.util.Scanner;

// NewCoder DP34

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        long[] arr = new long[n + 1];
        arr[0] = 0;
        for (int i = 1; i <= n; i++) {
            int op;
            op = in.nextInt();
            arr[i] = arr[i - 1] + op;
        }
        while (m-- > 0) {
            int l = in.nextInt();
            int r = in.nextInt();
            long out = arr[r] - arr[l-1];
            System.out.println(out);
        }
    }
}
//public class demo1.Main {
//    public static void main(String[] args) {
//        Scanner scan = new Scanner(System.in);
//        int n = scan.nextInt();
//        int q = scan.nextInt();
//        // 为了防止溢出, 用 long 类型的数组
//        int[] arr = new int[n + 1];
//        long[] dp = new long[n + 1];
//
//        for (int i = 1; i <= n; i++) { // 读数据
//            arr[i] = scan.nextInt();
//        }
//        for (int i = 1; i <= n; i++) { // 处理前缀和数组
//            dp[i] = dp[i - 1] + arr[i];
//        }
//        while (q > 0) {
//            int l = scan.nextInt();
//            int r = scan.nextInt();
//            System.out.println(dp[r] - dp[l - 1]); // 使用前缀和数组
//            q--;
//        }
//    }
//}
