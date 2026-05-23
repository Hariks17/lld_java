package DesignPattern.Creational;

// Abstract Products
interface NotificationSender {
    void send(String recipient, String message);
}

interface NotificationFormatter {
    String format(String rawMessage);
}

// Concrete Email Products
class EmailSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending EMAIL to [" + recipient + "]: " + message);
    }
}

class EmailFormatter implements NotificationFormatter {
    @Override
    public String format(String rawMessage) {
        return "[EMAIL] Subject: Alert | Body: " + rawMessage;
    }
}

// Concrete SMS Products
class SMSSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SMS to [" + recipient + "]: " + message);
    }
}

class SmsFormatter implements NotificationFormatter {
    @Override
    public String format(String rawMessage) {
        return "[SMS] " + rawMessage;
    }
}

class PushNotificationSender implements NotificationSender{

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SMS to [" + recipient + "]: " + message);

    }
}
class PushNotificationFormatter implements NotificationFormatter{

    @Override
    public String format(String rawMessage) {
        return "[SMS] " + rawMessage;

    }
}

// Abstract Factory
interface NotificationFactory {
    NotificationSender createSender();
    NotificationFormatter createFormatter();
}

// Concrete Factories
class EmailNotificationFactory implements NotificationFactory {
    @Override
    public NotificationSender createSender() {
        return new EmailSender();
    }

    @Override
    public NotificationFormatter createFormatter() {
        return new EmailFormatter();
    }
}

class SMSNotificationFactory implements NotificationFactory {
    @Override
    public NotificationSender createSender() {
        return new SMSSender();
    }

    @Override
    public NotificationFormatter createFormatter() {
        return new SmsFormatter();
    }
}

class PushNotificationFactory implements NotificationFactory{

    @Override
    public NotificationSender createSender() {
        return new PushNotificationSender();
    }

    @Override
    public NotificationFormatter createFormatter() {
        return new PushNotificationFormatter();
    }
}

// Client
class NotificationService {
    private final NotificationSender sender;
    private final NotificationFormatter formatter;

    NotificationService(NotificationFactory factory) {
        this.sender = factory.createSender();
        this.formatter = factory.createFormatter();
    }

    public void notify(String recipient, String rawMessage) {
        String formatted = formatter.format(rawMessage);
        sender.send(recipient, formatted);
    }
}

// Main
public class AbstractPattern {
    public static void main(String[] args) {
        NotificationFactory factory = new EmailNotificationFactory();
        NotificationService service = new NotificationService(factory);
        service.notify("hari@example.com", "Your match starts at 6 PM");

        System.out.println("---");

        // Swap entire family — just change the factory
        factory = new SMSNotificationFactory();
        service = new NotificationService(factory);
        service.notify("+91-9876543210", "Your match starts at 6 PM");

        System.out.println("---");


        factory = new PushNotificationFactory();
        service = new NotificationService(factory);

        service.notify("+91-988777777477","Your match starts at 6pm");
    }
}