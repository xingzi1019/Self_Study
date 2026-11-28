package threadMethodProperty;

public class demo3 {
    public static void main(String[] args){
        Thread t = new Thread(() -> {
            while (true) {
                System.out.println("hello");
            }
        });
        t.start();
        t.start();
        // 一个 thread 对象只能创建一个线程
    }
}
