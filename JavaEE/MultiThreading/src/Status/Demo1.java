package Status;

public class Demo1 {
    public static int result1 = 0;
    public static int result2 = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                result1 += i;
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 1001; i <= 2000; i++) {
                result2 += i;
            }
        });
        t1.start();
        t2.start();
        // 增加线程等待
        // 不加下面这两行会输出0 因为主线程 main 执行结束了 不会等你其他线程
        t1.join(); // 会抛异常 这里往上抛
        t2.join();
        System.out.println(result1 + result2);
        // 2001000
    }
}
