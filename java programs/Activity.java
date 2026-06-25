
class Shared{
    synchronized void consume(){
         System.out.println("consumer is waiting...");
       
        
            try {
                 wait();
            }
             catch (InterruptedException e) { }
        
        System.out.println("consumer consumed the item");

    }
    synchronized void notifyThread()
    {
        notify();
    }
}

public class Activity
{
    public static void main(String[] args) {
        Shared obj = new Shared();

        Thread t1 = new Thread(()->obj.consume());
        Thread t2 = new Thread(()->{
            try {
                Thread.sleep(2000);
        
            } catch (Exception e) {}
            obj.notifyThread();
        });
        t1.start();
        t2.start();
    }
}