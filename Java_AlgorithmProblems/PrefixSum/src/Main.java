import java.util.*;

public class Main {
    static class Time {
        int s, t;

        Time(int s, int t) {
            this.s = s;
            this.t = t;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Time[] arr = new Time[n];
        for (int i = 0; i < n; i++) {
            int s = sc.nextInt();
            int t = sc.nextInt();
            arr[i] = new Time(s, t);
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a.t, b.t));
        int ans = 0;
        int bef = 0;
        for (Time cur : arr) {
            if (cur.s > bef) {
                ans++;
                bef = cur.t;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}