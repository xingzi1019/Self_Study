package synchronize;

// synchronized 的使用
public class synchronized_ues {
    private Object locker = new Object();
    // 一.修饰代码块
    public void method() {
        // 锁任意对象
        synchronized (locker) {

        }
        // 锁当前对象
        synchronized (this) {

        }
    }
    // 二.直接修饰普通方法
    public synchronized void method(int a) {

    }
    // 三.修饰静态方法
    public synchronized static void method(String s) {

    }
}
