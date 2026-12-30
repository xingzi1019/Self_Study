package synchronize;

import java.util.Vector;

public class demo {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>();
        v.add(1); // 点进源代码 发现有 synchronized 修饰
        // 锁可能会引起阻塞=>极大的影响到程序的执行效率
        // 一个代码中引入了锁那基本上可以和高性能告别
        // 涉及到线程调度和切换
        // 虽然 Java 也没那么讲究性能 那也不是可以随便乱加锁
    }
    // String 是个线程安全的类
    // 没有加锁 但是禁止修改 来保证线程安全 "不可变对象"
    // final 修饰变量 表示不可修改 修饰类表示不可被继承 不过 String 的不可修改和这个没关系
    //
    // String内部主要是依靠byte[]存储每个字符的数据
    // String就把针对 byte[]的各种set 相关的修改操作，统统设为 private
    // String并没有提供任何的public的方法来进行修改内部数据...
    // String 之所以真的不可变，靠的是 private + 没有修改方法 + 不对外暴露内部数组这三件事一起，而不是单靠 final
    // 反射可以做到(不过是非常规手段)

    // String为啥要设计成不可变??
    // 1)天然线程安全
    // 2)HashCode也就是固定的
    // 3)更适合在内存池中进行缓存

    //  不过 Java 还提供了可变的 StringBuilder
    // 大部分的语言的 String 都是可变的
}
