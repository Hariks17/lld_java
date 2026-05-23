package MultiThreading;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class CallableAndFuture {
    public static void main(String[] args)  {

        // Thead Needs an Runnable but EtaThread is a callable so we use FutureTask

        FutureTask<String> futureTask = new FutureTask<>(new EtaThread("BLR"));

        Thread etaThread = new Thread(futureTask);

        etaThread.start();

        try{
            etaThread.join();
            String eta = futureTask.get();
            System.out.println(eta);
        }catch (Exception e){}




    }

    public static class EtaThread implements Callable<String>{
        private String location;

        EtaThread(String location){
            this.location = location;
        }

        @Override
        public String call() throws Exception {
            System.out.println("Call method is called "+Thread.currentThread().getName());
            Thread.sleep(3000);
            return "ETA to "+location+" is 20 mins";
        }
    }
}
