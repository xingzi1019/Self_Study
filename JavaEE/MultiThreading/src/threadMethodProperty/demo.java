package threadMethodProperty;


// 线程会继承创建它的线程的 daemon 状态
// main线程：默认是前台（用户）线程
// new出来的线程：默认也是前台（用户）线程
// 守护线程（后台线程）必须手动设置
public class demo {
    public static void main(String[] args) {
        // 前台线程一结束 → JVM 发现没有用户线程了 → 直接退出 → 所有守护线程被强制杀掉
        Thread t = new Thread(() -> {
            while (true) {
                System.out.println("hello thread");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "我的线程");
        // t.setDaemon(true); // 一定得在 start 之前就设置前台后台
        t.start();
        // 打开 jconsole 发现没有 main 线程是因为 main 线程就已经执行完销毁了
        System.out.println(t.isDaemon());
//        Scanner sc = new Scanner(System.in);
//        sc.next();
        // Thread 的几个常见属性
//        System.out.println(t.getId());
//        System.out.println(t.getName());
//        System.out.println(t.getState());
//        System.out.println(t.getPriority()); // 优先级
//        System.out.println(t.isDaemon());
//        System.out.println(t.isAlive());     // 操作系统中的这个线程是否正在执行
//        System.out.println(t.isInterrupted());
//        System.exit(1); // 指定退出码
    }

    // thread 的常见构造方法
    public static void main1(String[] args) {
    /*
    Thread();                                  // 创建线程对象
    Thread(Runnable target);                   // 使用 Runnable 对象创建线程对象
    Thread(String name);                       // 创建线程对象 并命名
    Thread(Runnable target,String name);       // 使用 Runnable 对象创建线程对象 并命名
    Thread(ThreadGroup group,Runnable target); // 线程组 现在用得少因为有上位替代 --> 线程池
    */
        Thread t1 = new Thread();
        Thread t2 = new Thread(new MyRunnable());
        Thread t3 = new Thread("this is myname");
        Thread t4 = new Thread(new MyRunnable(), "这是我的名字");
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        while (true) {
            System.out.println("hello thread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
