package MultiThreading;

import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

class AtomicCounter{
    private AtomicInteger likes = new AtomicInteger(10);

    void increment(){
        int prev,next;
        do{
            prev = likes.get();
            next = prev+1;
        }while (!likes.compareAndSet(prev,next));
    }

    int getLikes(){
        return likes.get();
    }

}


public class AtomicIntDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicCounter counter = new AtomicCounter();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Counter Value"+counter.getLikes());

    }
}
