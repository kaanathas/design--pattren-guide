package behavioral.chain;

/**
 * Chain of Responsibility Pattern - Logging Example
 * 
 * Demonstrates chain of responsibility for logging system
 * with different log levels and handlers.
 */

// ============================================================================
// REQUEST
// ============================================================================

/**
 * Log Message
 */
class LogMessage {
    private Level level;
    private String message;
    private String timestamp;

    public enum Level {
        DEBUG(1), INFO(2), WARNING(3), ERROR(4), CRITICAL(5);

        private int severity;

        Level(int severity) {
            this.severity = severity;
        }

        public int getSeverity() {
            return severity;
        }
    }

    public LogMessage(Level level, String message) {
        this.level = level;
        this.message = message;
        this.timestamp = java.time.LocalDateTime.now().toString();
    }

    public Level getLevel() {
        return level;
    }

    public String getMessage() {
        return message;
    }

    public String getTimestamp() {
        return timestamp;
    }
}

// ============================================================================
// HANDLER
// ============================================================================

/**
 * Abstract Logger
 */
abstract class Logger {
    protected Logger nextLogger;
    protected LogMessage.Level level;

    public Logger(LogMessage.Level level) {
        this.level = level;
    }

    public void setNext(Logger logger) {
        this.nextLogger = logger;
    }

    public void log(LogMessage message) {
        if (message.getLevel().getSeverity() >= level.getSeverity()) {
            write(message);
        }

        if (nextLogger != null) {
            nextLogger.log(message);
        }
    }

    protected abstract void write(LogMessage message);
}

// ============================================================================
// CONCRETE HANDLERS
// ============================================================================

/**
 * Console Logger - Logs DEBUG and above
 */
class ConsoleLogger extends Logger {

    public ConsoleLogger() {
        super(LogMessage.Level.DEBUG);
    }

    @Override
    protected void write(LogMessage message) {
        String icon = getIcon(message.getLevel());
        System.out.println("📺 CONSOLE: " + icon + " [" + message.getLevel() + "] " +
                message.getMessage());
    }

    private String getIcon(LogMessage.Level level) {
        switch (level) {
            case DEBUG:
                return "🐛";
            case INFO:
                return "ℹ️";
            case WARNING:
                return "⚠️";
            case ERROR:
                return "❌";
            case CRITICAL:
                return "🚨";
            default:
                return "📝";
        }
    }
}

/**
 * File Logger - Logs INFO and above
 */
class FileLogger extends Logger {

    public FileLogger() {
        super(LogMessage.Level.INFO);
    }

    @Override
    protected void write(LogMessage message) {
        System.out.println("📁 FILE: [" + message.getTimestamp() + "] [" +
                message.getLevel() + "] " + message.getMessage());
    }
}

/**
 * Email Logger - Logs ERROR and above
 */
class EmailLogger extends Logger {

    public EmailLogger() {
        super(LogMessage.Level.ERROR);
    }

    @Override
    protected void write(LogMessage message) {
        System.out.println("📧 EMAIL: Sending alert to admin@company.com");
        System.out.println("   Subject: [" + message.getLevel() + "] System Alert");
        System.out.println("   Body: " + message.getMessage());
    }
}

/**
 * SMS Logger - Logs CRITICAL only
 */
class SMSLogger extends Logger {

    public SMSLogger() {
        super(LogMessage.Level.CRITICAL);
    }

    @Override
    protected void write(LogMessage message) {
        System.out.println("📱 SMS: Sending urgent alert to +1-555-0123");
        System.out.println("   Message: CRITICAL - " + message.getMessage());
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class LoggingDemo {

    public static void main(String[] args) {
        System.out.println("=== Chain of Responsibility Pattern Demo - Logging System ===\n");

        // Build logging chain
        Logger consoleLogger = new ConsoleLogger();
        Logger fileLogger = new FileLogger();
        Logger emailLogger = new EmailLogger();
        Logger smsLogger = new SMSLogger();

        consoleLogger.setNext(fileLogger);
        fileLogger.setNext(emailLogger);
        emailLogger.setNext(smsLogger);

        System.out.println("🔗 Logging Chain:");
        System.out.println("   Console (DEBUG+) → File (INFO+) → Email (ERROR+) → SMS (CRITICAL)\n");
        System.out.println("─".repeat(70));

        // Example 1: DEBUG message
        System.out.println("\n--- Example 1: DEBUG Message ---\n");
        LogMessage debug = new LogMessage(LogMessage.Level.DEBUG,
                "Variable x = 42, entering loop iteration 5");
        consoleLogger.log(debug);

        // Example 2: INFO message
        System.out.println("\n--- Example 2: INFO Message ---\n");
        LogMessage info = new LogMessage(LogMessage.Level.INFO,
                "User 'john@example.com' logged in successfully");
        consoleLogger.log(info);

        // Example 3: WARNING message
        System.out.println("\n--- Example 3: WARNING Message ---\n");
        LogMessage warning = new LogMessage(LogMessage.Level.WARNING,
                "Database connection pool at 80% capacity");
        consoleLogger.log(warning);

        // Example 4: ERROR message
        System.out.println("\n--- Example 4: ERROR Message ---\n");
        LogMessage error = new LogMessage(LogMessage.Level.ERROR,
                "Failed to process payment for order #12345");
        consoleLogger.log(error);

        // Example 5: CRITICAL message
        System.out.println("\n--- Example 5: CRITICAL Message ---\n");
        LogMessage critical = new LogMessage(LogMessage.Level.CRITICAL,
                "Database server is down! All services affected!");
        consoleLogger.log(critical);

        // Example 6: Multiple messages
        System.out.println("\n--- Example 6: Application Lifecycle ---\n");

        LogMessage[] messages = {
                new LogMessage(LogMessage.Level.INFO, "Application starting..."),
                new LogMessage(LogMessage.Level.DEBUG, "Loading configuration files"),
                new LogMessage(LogMessage.Level.INFO, "Database connection established"),
                new LogMessage(LogMessage.Level.WARNING, "Deprecated API usage detected"),
                new LogMessage(LogMessage.Level.INFO, "Server listening on port 8080"),
                new LogMessage(LogMessage.Level.ERROR, "Failed to send email notification"),
                new LogMessage(LogMessage.Level.CRITICAL, "Out of memory! Application crash imminent!")
        };

        for (LogMessage msg : messages) {
            consoleLogger.log(msg);
            System.out.println();
        }

        System.out.println("─".repeat(70));
        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Chain of Responsibility pattern allows log messages");
        System.out.println("   to flow through multiple handlers. Each handler processes");
        System.out.println("   messages at or above its severity level (Console → File →");
        System.out.println("   Email → SMS), ensuring appropriate logging and alerting!");
    }
}
