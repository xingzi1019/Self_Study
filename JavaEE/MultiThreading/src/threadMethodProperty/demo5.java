package threadMethodProperty;

import java.util.Scanner;
// 也就是说interrupt也不能保证自己所在的线程也会被终止是吧 还是取决于业务代码 想不想让当前线程终止
// interrupt() 只是发了一个信号，线程要不要死、怎么死、什么时候死，全看业务代码配不配合
// 写不对中断处理，线程就"杀不死"——这是 Java 并发里最经典的坑之一
public class demo5 {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            // while(!t.isInterrupted()) { // t 这个引用还未被初始化 会报错
            while (!Thread.currentThread().isInterrupted()) {  // 可以获取到当前线程的引用 currentThread是Thread的静态方法
                System.out.println("hello thread");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    // throw new RuntimeException(e);
                    break;
                    // 如果没有 break 的话 while 不会终止 线程还在继续
                }
            }
            System.out.println("线程t终止");
        });
        t.start();
        Scanner sc = new Scanner(System.in);
        sc.next();
        t.interrupt(); // 终止线程;
        // 1. interrupt() 会设置线程的中断标志位
        // 2. 如果线程正在 sleep/wait/join，线程会被唤醒并抛出 InterruptedException
        // 3. 抛出异常前，JVM 会【清空中断标志位】
        // 4. 因此如果不手动 break / return，循环条件仍然是 false，线程不会终止
    }
}
