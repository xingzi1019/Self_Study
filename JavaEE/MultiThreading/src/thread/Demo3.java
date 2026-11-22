package thread;

// 使用匿名内部类来实现
public class Demo3 {
    public static void main(String[] args) {
        Thread t = new Thread() {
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
        };
        /*
            1.创建了一个继承自 Thread 的匿名内部类
            2.这个匿名内部类里 重写了 run 方法
            3.同时创建了该匿名内部类的一个实例，并赋值给 t
        */
        t.start();
        while (true) {
            System.out.println("hello main");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
