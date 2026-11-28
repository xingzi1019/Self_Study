package Status;

public class Demo3 {
    // 一共是有6种状态
    // NEW           线程对象已经创建出来了 但是操作系统中的线程还没有被创建出来 start() 之前
    // TERMINATED    系统中的线程 已经执行结束了 然后 Thread() 对象还在
    // RUNNABLE      就绪状态 a.随时可以被调度到CPU上执行 b.正在CPU上执行
    // BLOCKED       一种堵塞状态
    // WAITING       也是一种堵塞状态
    // TIMED WAITING 还是一种堵塞状态
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            System.out.println("hello thread");
        });
        System.out.println(t.getState()); // NEW
        t.start();
        System.out.println(t.getState()); // RUNNABLE
        Thread.sleep(1000);
        System.out.println(t.getState()); // TERMINATED
    }
}
