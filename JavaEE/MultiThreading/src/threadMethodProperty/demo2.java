package threadMethodProperty;

public class demo2 {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(()-> {
           while(true) {
               System.out.println("hello thread");
               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               break;
           }
        });
        System.out.println(t.isAlive());
        t.start();
        Thread.sleep(2000);
        System.out.println(t.isAlive());
    }
}
