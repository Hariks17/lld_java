package MultiThreading;


import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class EmailService{
    private static final ExecutorService executor = Executors.newFixedThreadPool(10);

    public static void sendEmail(String id){
            executor.execute(()->{
                System.out.println("Sending Email for id "+id+"with thread "+Thread.currentThread().getName());
                try{
                Thread.sleep(1000);
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }

                System.out.println("Email send "+id);
            });
    }
    public static void main(){
        for(int i = 1;i<=25;i++){
            sendEmail("user"+i+"@gmail.com");
        }
        executor.shutdown();
    }
}

class FutureService{
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

//        ExecutorService executorService = Executors.newCachedThreadPool(); Creates as thread as well as reuses previous threads



        Future<Integer> future = executorService.submit(()->{
                Thread.sleep(1000);
                return 42;
        });

        System.out.println("Executor Tasks Running");

        Integer number = future.get();

        System.out.println("Number returned "+number);

        executorService.shutdown(); // No new Tasks will wait for remaining to finish
        //executorService.shutdownNow();// Shuts down all the tasks


    }
}

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        EmailService.main();
    }
}
