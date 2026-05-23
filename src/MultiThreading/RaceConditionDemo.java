package MultiThreading;

class ProgramCounter{
    private int count = 0;


//     void increment(){
//        count++;
//    }
//
//    synchronized void increment(){ // After Adding synchronized only one thread can access it at a time
//        count++;
//    }

    void increment(){
        // I can have many lines here and only which i need with thread safety i have added it here
        synchronized (this){
            count++;
        }
    }

    public int getCount(){
        return count;
    }

}



public class RaceConditionDemo {
    public static void main(String[] args) throws InterruptedException {
        ProgramCounter programCounter = new ProgramCounter();

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                for(int i = 0;i<1000;i++){
                    programCounter.increment();
                }
            }
        };



        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        t1.start();
        t2.start();

        t1.join();
        t2.join();


        System.out.println("Count Value "+programCounter.getCount());

    }
}
