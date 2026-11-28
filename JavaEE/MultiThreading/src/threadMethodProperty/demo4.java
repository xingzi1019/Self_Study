package threadMethodProperty;

import java.util.Scanner;
// 柔和的中断线程 Java只支持柔和得中断线程 操作系统有提供粗暴的终止 不过Java没有采用
public class demo4 {
    private static boolean isRunnable = true;

    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            while (isRunnable) {
                System.out.println("hello thread");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println("t 线程终止");
        });
        t.start();
        Scanner sc = new Scanner(System.in);
        sc.next();
        isRunnable = false;
    }
}
