package thread;

// 使用 Thread 和 Runnable 都不需要 import 这些都在java.lang(language)里面

// 创建 Thread 的子类来创建线程

/**
 * 业界有人认为 Demo2 的耦合度更低 Runnable 更好
 * 但其实没必要这么过度优化
 */

// 先创建一个 thread 的子类
class MyThread extends Thread {
    // 重写 run 方法
    @Override
    public void run() {
        // 让新线程执行的逻辑就在run方法中实现
        while (true) {
            System.out.println("hello thread");
            try {
                Thread.sleep(1000); // 这个异常没法往上抛了 因为父类run方法没有往上抛 语法那一块哈
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Demo1 {
    // main 方法创建出来的线程是主线程
    public static void main(String[] args) {
        System.out.println("Hello World"); // 这一行代码运行既会产生一个进程 也会产生一个线程
        // 创建实例是一个准备工作 定义一个下线程对象 描述出这个线程要干啥事情
        Thread t = new MyThread(); // 一个 Thread 对象就是一个线程
        // 真正创建出线程 还需要通过另一个方法
        t.start(); // 这才会在系统中创建进程 调用操作系统的API 在操作系统内部创建出PCB(新的PCB和当前进程共享内存资源)
        // t.run(); // 这个代码并没有创建新线程 都是在当前main方法所在的线程中 执行的打印

        while (true) {
            System.out.println("hello world");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        // 发现交替打印 说名两个线程都在打印
        // 如果是t.run()就只会打印 hello thread 而不会打印 hello world
        /*
        通过 start 又创建了一个线程
        一个线程负责打印 hello world
        另一个线程负责打印 hello thread
        cpu会把这两个线程调度执行 可能是"并行"也可能是"并发"
        */

        // 这两个线程在cpu调度的顺序是不确定的 操作系统对于线程调度的顺序是不确定的
        // 操作系统内部有一块线程调度器
        // 负责调度这些线程执行
        // 调度器内部 自然有一套调度的规则
        // 只不过这一套规则不对外开发的
        // 而且换一套操作系统可能就不一样了

        // JDK 里面专门提供了一个工具可以看到线程 jconsole
    }
}
