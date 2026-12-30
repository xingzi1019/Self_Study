package synchronize;

public class Synchronized2 {
    private static Object locker = new Object();

    public static void func() {
        synchronized (locker)  {

        }
    }

    public static void main(String[] args) {
        func(); // 像这样也是锁了两重
    }

    public static void main1(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            synchronized (locker) {
               synchronized (locker) {
                   System.out.println("hello thread");
               }
            }
            // 本该死锁的 但是synchronized 对这种情况进行了特殊处理   (C++/Python还是会死锁)
            // 称之为 “可重入”
            // 在可重⼊锁的内部, 包含了 "线程持有者" 和 "计数器" 两个信息.
            //• 如果某个线程加锁的时候, 发现锁已经被⼈占用, 但是恰好占用的正是自己, 那么仍然可以继续获取到锁, 并让计数器自增.
            //• 解锁的时候计数器递减为 0 的时候, 才真正释放锁. (才能被别的线程获取到)
            // 本质就是让锁对象内部 保存一下 当前是谁(哪个线程)获取到了这把锁 有了这个记录
            // 第二次加锁的时候 就可以判断当前线程是否是已经持有当前锁的线程
            // 如果是 就不需要堵塞 直接往前 是的话在堵塞
        });
        t.start();
        t.join();
        System.out.println("main");
    }
}
