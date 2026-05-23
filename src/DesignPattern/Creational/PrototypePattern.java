package DesignPattern.Creational;

interface NotificationTemplate{
    NotificationTemplate clone();
    void send();
}


class EmailTemplate implements NotificationTemplate{
    private String subject;
    private String body;

    EmailTemplate(String subject,String body){
        // Heavy DB calls and operations
        this.subject = subject;
        this.body = body;
    }

    EmailTemplate(EmailTemplate source){
        this.subject = source.subject;
        this.body = source.body;
    }

    @Override
    public NotificationTemplate clone() {
        return new EmailTemplate(this);
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public void send() {
        System.out.println("Subject : " + subject);
        System.out.println("Body    : " + body);
    }
}

public class PrototypePattern {
    public static void main(String[] args) {

        EmailTemplate e1 = new EmailTemplate("Test","Testing one and two");
        e1.send();

        EmailTemplate e2 = (EmailTemplate) e1.clone();

        e2.setSubject("Testing 222");

        e2.send();

    }
}
