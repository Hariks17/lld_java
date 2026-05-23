package MultiThreading;


// Thread and Runnable are fire and forget
public class MultiThreading {
    public static void main(String[] args) {
//        SendSMS sendSMS = new SendSMS();
        Thread sendSmsRunnable = new Thread(new SendSmsRunnable());

        // Instead of creating a new class we can use java 8 lambda

        Thread sendSms = new Thread(()->SendSMS());

        sendSms.start();

        SendEmail sendEmail = new SendEmail();
        EstimateETA estimateETA = new EstimateETA();

        System.out.println("Starting Step 1");
        sendSmsRunnable.start();
        System.out.println("Starting Step 2");
        sendEmail.start();
        System.out.println("Starting Step 3");
        estimateETA.start();

        try{
            sendSmsRunnable.join();
            sendEmail.join();
            estimateETA.join();
            System.out.println("Tasks Completed");
        }catch (InterruptedException e){}
    }

    private static void SendSMS (){
        try{
            Thread.sleep(2000);
            System.out.println("Step 1 Completed");
        }catch (InterruptedException e){
            System.out.println();
        }

    }
}





//class SendSMS extends Thread{
//    @Override
//    public void run() {
//        try{
//            Thread.sleep(2000);
//            System.out.println("Step 1 Completed");
//        }catch (InterruptedException e){
//            System.out.println();
//        }
//    }
//}
//

class SendSmsRunnable implements Runnable{

    @Override
    public void run() {
        try{
            Thread.sleep(2000);
            System.out.println("Step 1 Completed");
        }catch (InterruptedException e){
            System.out.println();
        }
    }
}
class SendEmail extends Thread{
    @Override
    public void run() {
        try{
            Thread.sleep(3000);
            System.out.println("Step 2 Completed");
        }catch (InterruptedException e){
            System.out.println();
        }
    }
}

class EstimateETA extends Thread{
    @Override
    public void run() {
        try{
            Thread.sleep(5000);
            System.out.println("Step 3 Completed");
        }catch (InterruptedException e){
            System.out.println();
        }
    }
}
