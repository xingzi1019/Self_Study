package synchronize;

public class Synchronized3 {
    private static Object locker1 = new Object();
    private static Object locker2 = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            synchronized (locker1) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (locker2) {
                    System.out.println("t1");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (locker2) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (locker1) {
                    System.out.println("t2");
                }
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }
    // 这就是一个典型的死锁 两个线程两把锁
    // 实际开发中可能还会出现 n 个线程 m 把锁 哲学家就餐问题
    /**
     * 死锁形成的必要条件 (缺一不可 少一个就不会成为死锁)
     * 1）锁是互斥的
     *    (Java 的 synchronized 是互斥的 其他的不好说)   读锁就是共享的
     * 2）锁是不可抢占/不可剥夺的
     *    (Java 的 synchronized 是不可抢占的 但是其他也不一定)
     * 3）保持和请求 代码中是线程获取到第一把锁之后 不释放的前提下 尝试获取第二把锁
     *    有时候锁的嵌套不好避免
     * 4）循环等待/环路等待 a等b b等a这种
     *    这个可以通过让加锁操作遵守一定的顺序 让所有线程按照同一套约定的顺序加锁 就能有效避免出现循环等待 也就破除了死锁
     */
    // 除了破坏上面四个必要条件 还可以通过银行家算法(不过太复杂了 实用性较低)
}
// 程序出现死锁是一个很严重的 bug 死锁会"卡死"若干个线程
// 而且由于线程的调度是随机的 死锁在开发和测试阶段还不一定能被发现