package synchronize;

//class Counter {
//    public int count;
//
//    /*synchronized public void add() {
//        count++;
//    }*/
//    public void add() {
//        count++;
//    }
//}
//
//public class Synchronized {
//    // 专门用一个 Object 当锁 -----> 最推荐的写法  下面也有使用业务对象当锁的
//    // private static Object locker = 1;
//    // private static Object locker = new int[]{1};
//    private static final Object locker = new Object(); // 这是最干净的写法 上面那两行写法很奇怪
//
//    public static void main(String[] args) throws InterruptedException {
//        Counter counter = new Counter();
//        Thread t1 = new Thread(() -> {
//            // synchronized (locker) { // 锁对象不允许为 null
//            synchronized (counter) { // 也可以用业务对象当锁
//                for (int i = 0; i < 50000; i++) {
//                    counter.add();
//                }
//            }
//        });
//        Thread t2 = new Thread(() -> {
//            // synchronized (locker) {
//            synchronized (counter) {
//                for (int i = 0; i < 50000; i++) {
//                    counter.add();
//                }
//            }
//        });
//        t1.start();
//        t2.start();
//        t1.join();
//        t2.join();
//        System.out.println(counter.count);
//    }
//}

// 一种变种写法
class Counter {
    public int count;

    // synchronized 实例方法 = 锁住“调用该方法的对象实例（this）”，不是锁住“那行代码”或“引用变量”
    /*synchronized public void add() {
        count++;  // 这种写法下 不用显式指定锁对象 而是此时的锁对象就是 this 指向的锁对象
    }*/

    // 上下两种写法等价

    public void add() {
        synchronized (this) {
            count++;
        }
    }

    /*synchronized public static void func() {
        // 复习一下
        // static 修饰的方法是"类方法"
        // 没有 static 修饰的方法是"实例方法"
    }*/

    public static void func() {
        synchronized (Counter.class) { // 类对象 回顾反射

        }
    }
}

public class Synchronized {
    private static final Object locker = new Object();

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 50000; i++) {
                counter.add();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 50000; i++) {
                counter.add();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counter.count);
    }
}
// synchronized⽤的锁是存在Java对象头⾥的
// 对象头是什么
// Java 中每个对象 都有一个对象头
// 具体暂时不解释 其中有一个"标志位" 描述当前对象有没有被加锁
// Java 中的锁是 普适 的
// 任何一个对象拿出来 都能作为锁对象使用(任何一个对象都有对象头 都包含了"是否加锁"标志)