package behavioral.chain;

/**
 * Chain of Responsibility Pattern - Support Ticket Example
 * 
 * The Chain of Responsibility pattern lets you pass requests along a chain
 * of handlers. Each handler decides either to process the request or pass
 * it to the next handler.
 * 
 * This example shows a customer support ticket escalation system.
 */

// ============================================================================
// REQUEST
// ============================================================================

/**
 * Support Ticket - Request
 */
class SupportTicket {
    private String id;
    private String issue;
    private Priority priority;

    public enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public SupportTicket(String id, String issue, Priority priority) {
        this.id = id;
        this.issue = issue;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public String getIssue() {
        return issue;
    }

    public Priority getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Ticket #" + id + " [" + priority + "]: " + issue;
    }
}

// ============================================================================
// HANDLER
// ============================================================================

/**
 * Abstract Support Handler
 */
abstract class SupportHandler {
    protected SupportHandler nextHandler;
    protected String level;

    public SupportHandler(String level) {
        this.level = level;
    }

    public void setNext(SupportHandler handler) {
        this.nextHandler = handler;
    }

    public abstract void handleTicket(SupportTicket ticket);

    protected void passToNext(SupportTicket ticket) {
        if (nextHandler != null) {
            System.out.println("   ⬆️  Escalating to " + nextHandler.level);
            nextHandler.handleTicket(ticket);
        } else {
            System.out.println("   ❌ No handler available for this ticket!");
        }
    }
}

// ============================================================================
// CONCRETE HANDLERS
// ============================================================================

/**
 * Level 1 Support - Handles LOW priority
 */
class Level1Support extends SupportHandler {

    public Level1Support() {
        super("Level 1 Support");
    }

    @Override
    public void handleTicket(SupportTicket ticket) {
        System.out.println("\n👤 " + level + " received: " + ticket);

        if (ticket.getPriority() == SupportTicket.Priority.LOW) {
            System.out.println("   ✅ Resolved by " + level);
            System.out.println("   Solution: Basic troubleshooting steps provided");
        } else {
            passToNext(ticket);
        }
    }
}

/**
 * Level 2 Support - Handles MEDIUM priority
 */
class Level2Support extends SupportHandler {

    public Level2Support() {
        super("Level 2 Support");
    }

    @Override
    public void handleTicket(SupportTicket ticket) {
        System.out.println("\n👤 " + level + " received: " + ticket);

        if (ticket.getPriority() == SupportTicket.Priority.MEDIUM) {
            System.out.println("   ✅ Resolved by " + level);
            System.out.println("   Solution: Technical investigation completed");
        } else {
            passToNext(ticket);
        }
    }
}

/**
 * Manager - Handles HIGH priority
 */
class Manager extends SupportHandler {

    public Manager() {
        super("Manager");
    }

    @Override
    public void handleTicket(SupportTicket ticket) {
        System.out.println("\n👤 " + level + " received: " + ticket);

        if (ticket.getPriority() == SupportTicket.Priority.HIGH) {
            System.out.println("   ✅ Resolved by " + level);
            System.out.println("   Solution: Escalated issue resolved with priority");
        } else {
            passToNext(ticket);
        }
    }
}

/**
 * Director - Handles CRITICAL priority
 */
class SupportDirector extends SupportHandler {

    public SupportDirector() {
        super("Director");
    }

    @Override
    public void handleTicket(SupportTicket ticket) {
        System.out.println("\n👤 " + level + " received: " + ticket);

        if (ticket.getPriority() == SupportTicket.Priority.CRITICAL) {
            System.out.println("   ✅ Resolved by " + level);
            System.out.println("   Solution: Critical issue handled at executive level");
        } else {
            passToNext(ticket);
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class SupportTicketDemo {

    public static void main(String[] args) {
        System.out.println("=== Chain of Responsibility Pattern Demo - Support Tickets ===\n");

        // Build the chain
        SupportHandler level1 = new Level1Support();
        SupportHandler level2 = new Level2Support();
        SupportHandler manager = new Manager();
        SupportHandler director = new SupportDirector();

        level1.setNext(level2);
        level2.setNext(manager);
        manager.setNext(director);

        System.out.println("🔗 Support Chain: Level 1 → Level 2 → Manager → Director\n");
        System.out.println("─".repeat(60));

        // Example 1: LOW priority ticket
        System.out.println("\n--- Example 1: LOW Priority Ticket ---");
        SupportTicket ticket1 = new SupportTicket("001",
                "Password reset request",
                SupportTicket.Priority.LOW);
        level1.handleTicket(ticket1);

        // Example 2: MEDIUM priority ticket
        System.out.println("\n--- Example 2: MEDIUM Priority Ticket ---");
        SupportTicket ticket2 = new SupportTicket("002",
                "Software installation issue",
                SupportTicket.Priority.MEDIUM);
        level1.handleTicket(ticket2);

        // Example 3: HIGH priority ticket
        System.out.println("\n--- Example 3: HIGH Priority Ticket ---");
        SupportTicket ticket3 = new SupportTicket("003",
                "System performance degradation",
                SupportTicket.Priority.HIGH);
        level1.handleTicket(ticket3);

        // Example 4: CRITICAL priority ticket
        System.out.println("\n--- Example 4: CRITICAL Priority Ticket ---");
        SupportTicket ticket4 = new SupportTicket("004",
                "Complete system outage",
                SupportTicket.Priority.CRITICAL);
        level1.handleTicket(ticket4);

        // Example 5: Multiple tickets
        System.out.println("\n--- Example 5: Processing Multiple Tickets ---");

        SupportTicket[] tickets = {
                new SupportTicket("005", "Email not working", SupportTicket.Priority.LOW),
                new SupportTicket("006", "Database connection timeout", SupportTicket.Priority.HIGH),
                new SupportTicket("007", "Printer offline", SupportTicket.Priority.LOW),
                new SupportTicket("008", "Security breach detected", SupportTicket.Priority.CRITICAL)
        };

        for (SupportTicket ticket : tickets) {
            level1.handleTicket(ticket);
        }

        System.out.println("\n─".repeat(60));
        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Chain of Responsibility pattern allows support tickets");
        System.out.println("   to be automatically escalated through the chain (Level 1 →");
        System.out.println("   Level 2 → Manager → Director) until the appropriate handler");
        System.out.println("   is found. Each handler decides whether to process or escalate!");
    }
}
