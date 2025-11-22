package creational.factory.notification;

/**
 * Product Interface - Defines the interface for objects the factory creates
 */
interface Notification {
    void send(String recipient, String message);

    String getType();
}

/**
 * Concrete Product 1 - Email Notification
 */
class EmailNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("📧 Sending EMAIL to: " + recipient);
        System.out.println("   Subject: Notification");
        System.out.println("   Message: " + message);
        System.out.println("   ✓ Email sent successfully!\n");
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}

/**
 * Concrete Product 2 - SMS Notification
 */
class SMSNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("📱 Sending SMS to: " + recipient);
        System.out.println("   Message: " + message);
        System.out.println("   ✓ SMS sent successfully!\n");
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

/**
 * Concrete Product 3 - Push Notification
 */
class PushNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("🔔 Sending PUSH notification to: " + recipient);
        System.out.println("   Alert: " + message);
        System.out.println("   ✓ Push notification sent successfully!\n");
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}

/**
 * Concrete Product 4 - Slack Notification
 */
class SlackNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("💬 Sending SLACK message to: " + recipient);
        System.out.println("   Channel: #notifications");
        System.out.println("   Message: " + message);
        System.out.println("   ✓ Slack message sent successfully!\n");
    }

    @Override
    public String getType() {
        return "SLACK";
    }
}

/**
 * Enum for notification types - Better than using strings
 */
enum NotificationType {
    EMAIL, SMS, PUSH, SLACK
}

/**
 * Factory Class - Creates notification objects based on type
 * This is the Simple Factory approach (not exactly Factory Method pattern,
 * but commonly used and practical)
 */
class NotificationFactory {

    /**
     * Factory method to create notifications
     * 
     * @param type the type of notification to create
     * @return a Notification object
     */
    public static Notification createNotification(NotificationType type) {
        switch (type) {
            case EMAIL:
                return new EmailNotification();
            case SMS:
                return new SMSNotification();
            case PUSH:
                return new PushNotification();
            case SLACK:
                return new SlackNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }

    /**
     * Convenience method - creates and sends notification in one call
     */
    public static void sendNotification(NotificationType type, String recipient, String message) {
        Notification notification = createNotification(type);
        notification.send(recipient, message);
    }
}

/**
 * Demo class showing the Factory Method pattern in action
 */
public class NotificationFactoryDemo {

    public static void main(String[] args) {
        System.out.println("=== Notification Factory Pattern Demo ===\n");

        // Example 1: Create and send notifications individually
        System.out.println("--- Example 1: Individual Notifications ---\n");

        Notification email = NotificationFactory.createNotification(NotificationType.EMAIL);
        email.send("user@example.com", "Welcome to our platform!");

        Notification sms = NotificationFactory.createNotification(NotificationType.SMS);
        sms.send("+1-234-567-8900", "Your verification code is 123456");

        Notification push = NotificationFactory.createNotification(NotificationType.PUSH);
        push.send("user_device_id_123", "You have a new message!");

        Notification slack = NotificationFactory.createNotification(NotificationType.SLACK);
        slack.send("@john.doe", "Deployment completed successfully!");

        // Example 2: Using convenience method
        System.out.println("--- Example 2: Using Convenience Method ---\n");

        NotificationFactory.sendNotification(
                NotificationType.EMAIL,
                "admin@company.com",
                "Server health check passed");

        // Example 3: Polymorphic behavior
        System.out.println("--- Example 3: Polymorphic Behavior ---\n");
        demonstratePolymorphism();

        // Example 4: Real-world scenario - User registration
        System.out.println("--- Example 4: User Registration Flow ---\n");
        simulateUserRegistration("john.doe@email.com", "+1-555-0123");
    }

    /**
     * Demonstrates polymorphism - treating all notifications uniformly
     */
    private static void demonstratePolymorphism() {
        NotificationType[] types = {
                NotificationType.EMAIL,
                NotificationType.SMS,
                NotificationType.PUSH,
                NotificationType.SLACK
        };

        String message = "System maintenance scheduled for tonight";

        for (NotificationType type : types) {
            Notification notification = NotificationFactory.createNotification(type);
            System.out.println("Notification Type: " + notification.getType());
            notification.send("broadcast", message);
        }
    }

    /**
     * Real-world scenario: Send multiple notifications during user registration
     */
    private static void simulateUserRegistration(String email, String phone) {
        System.out.println("🎉 New user registration initiated!\n");

        // Send welcome email
        NotificationFactory.sendNotification(
                NotificationType.EMAIL,
                email,
                "Welcome! Your account has been created successfully.");

        // Send verification SMS
        NotificationFactory.sendNotification(
                NotificationType.SMS,
                phone,
                "Your verification code: 789456");

        // Send push notification
        NotificationFactory.sendNotification(
                NotificationType.PUSH,
                "new_user_device",
                "Complete your profile to get started!");

        // Notify admin via Slack
        NotificationFactory.sendNotification(
                NotificationType.SLACK,
                "@admin",
                "New user registered: " + email);

        System.out.println("✅ User registration notifications sent successfully!");
    }
}
