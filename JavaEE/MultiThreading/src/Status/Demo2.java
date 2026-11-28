package Status;

public class Demo2 {
    public static void main1(String[] args) throws InterruptedException {
        long beg = System.currentTimeMillis(); // 获取到系统的时间戳
        Thread.sleep(1000);
        long end = System.currentTimeMillis();
        System.out.println(end - beg);
        // 实际输出会大于 1000
        // 此处sleep(1000)
        // 只是决定了这个PCB什么时候回到就绪队列。
        // 回到就绪队列就意味着“立即到cpu上执行”？?
        // 线程调度自身，也是有开销的~~
    }

    public static void main(String[] args) throws InterruptedException {
        // 实际开发中 会遇到一种 sleep(0) 的写法
        Thread.sleep(0);
        // 其实就是在 放权 给其他更重要的线程让出 cpu 资源
        // 值得注意的事这个写法有点隐晦 有更明显易读的
        Thread.yield(); // 效果一样
        // 不过有些语言的yield()方法的功能可能不太一样
    }
}
