package DesignPattern.Structural;

interface NotificationSender{
    void send(String message,String title);
}

class SendSMS{
    void sendSMS(String message,String title){
        System.out.println("Title "+title);
        System.out.println("Message "+message);

    }
}

class SendSMSAdaptor implements NotificationSender{

    private SendSMS sendSMS;

    SendSMSAdaptor(){
        this.sendSMS = new SendSMS();
    }

    @Override
    public void send(String message,String title) {
        sendSMS.sendSMS(message, title);
    }
}

public class AdaptorPattern {
    public static void main(String[] args) {

        NotificationSender notificationSender = new SendSMSAdaptor();
        notificationSender.send("Hello All","Loremmmmm");
    }
}
