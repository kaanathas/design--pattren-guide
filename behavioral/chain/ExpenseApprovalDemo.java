package behavioral.chain;

/**
 * Chain of Responsibility Pattern - Expense Approval Example
 * 
 * Demonstrates chain of responsibility for expense approval workflow
 * with different approval authorities based on amount.
 */

// ============================================================================
// REQUEST
// ============================================================================

/**
 * Expense Request
 */
class ExpenseRequest {
    private String id;
    private String description;
    private double amount;
    private String requester;

    public ExpenseRequest(String id, String requester, String description, double amount) {
        this.id = id;
        this.requester = requester;
        this.description = description;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getRequester() {
        return requester;
    }

    @Override
    public String toString() {
        return "Expense #" + id + " - $" + String.format("%.2f", amount) +
                " (" + description + ") by " + requester;
    }
}

// ============================================================================
// HANDLER
// ============================================================================

/**
 * Abstract Approver
 */
abstract class Approver {
    protected Approver nextApprover;
    protected String name;
    protected double approvalLimit;

    public Approver(String name, double approvalLimit) {
        this.name = name;
        this.approvalLimit = approvalLimit;
    }

    public void setNext(Approver approver) {
        this.nextApprover = approver;
    }

    public void processRequest(ExpenseRequest request) {
        if (canApprove(request)) {
            approve(request);
        } else {
            escalate(request);
        }
    }

    protected boolean canApprove(ExpenseRequest request) {
        return request.getAmount() <= approvalLimit;
    }

    protected void approve(ExpenseRequest request) {
        System.out.println("   ✅ APPROVED by " + name);
        System.out.println("   Authority: Up to $" + String.format("%.2f", approvalLimit));
    }

    protected void escalate(ExpenseRequest request) {
        if (nextApprover != null) {
            System.out.println("   ⬆️  Escalating to " + nextApprover.name +
                    " (exceeds $" + String.format("%.2f", approvalLimit) + " limit)");
            nextApprover.processRequest(request);
        } else {
            System.out.println("   ❌ REJECTED - Amount exceeds all approval limits!");
        }
    }
}

// ============================================================================
// CONCRETE HANDLERS
// ============================================================================

/**
 * Team Lead - Approves up to $1,000
 */
class TeamLead extends Approver {

    public TeamLead(String name) {
        super(name + " (Team Lead)", 1000.00);
    }

    @Override
    protected void approve(ExpenseRequest request) {
        System.out.println("   ✅ APPROVED by Team Lead: " + name);
        System.out.println("   Authority: Up to $1,000");
        System.out.println("   Note: Standard team expense approved");
    }
}

/**
 * Manager - Approves up to $5,000
 */
class DepartmentManager extends Approver {

    public DepartmentManager(String name) {
        super(name + " (Manager)", 5000.00);
    }

    @Override
    protected void approve(ExpenseRequest request) {
        System.out.println("   ✅ APPROVED by Manager: " + name);
        System.out.println("   Authority: Up to $5,000");
        System.out.println("   Note: Department budget approved");
    }
}

/**
 * Director - Approves up to $25,000
 */
class Director extends Approver {

    public Director(String name) {
        super(name + " (Director)", 25000.00);
    }

    @Override
    protected void approve(ExpenseRequest request) {
        System.out.println("   ✅ APPROVED by Director: " + name);
        System.out.println("   Authority: Up to $25,000");
        System.out.println("   Note: Significant expense approved");
    }
}

/**
 * VP - Approves up to $100,000
 */
class VicePresident extends Approver {

    public VicePresident(String name) {
        super(name + " (VP)", 100000.00);
    }

    @Override
    protected void approve(ExpenseRequest request) {
        System.out.println("   ✅ APPROVED by Vice President: " + name);
        System.out.println("   Authority: Up to $100,000");
        System.out.println("   Note: Major capital expense approved");
    }
}

/**
 * CEO - Approves up to $500,000
 */
class CEO extends Approver {

    public CEO(String name) {
        super(name + " (CEO)", 500000.00);
    }

    @Override
    protected void approve(ExpenseRequest request) {
        System.out.println("   ✅ APPROVED by CEO: " + name);
        System.out.println("   Authority: Up to $500,000");
        System.out.println("   Note: Executive-level approval granted");
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class ExpenseApprovalDemo {

    public static void main(String[] args) {
        System.out.println("=== Chain of Responsibility Pattern Demo - Expense Approval ===\n");

        // Build approval chain
        Approver teamLead = new TeamLead("Alice");
        Approver manager = new DepartmentManager("Bob");
        Approver director = new Director("Charlie");
        Approver vp = new VicePresident("Diana");
        Approver ceo = new CEO("Eve");

        teamLead.setNext(manager);
        manager.setNext(director);
        director.setNext(vp);
        vp.setNext(ceo);

        System.out.println("🔗 Approval Chain:");
        System.out.println("   Team Lead ($1K) → Manager ($5K) → Director ($25K) → VP ($100K) → CEO ($500K)\n");
        System.out.println("─".repeat(70));

        // Example 1: Small expense
        System.out.println("\n--- Example 1: Team Expense ($500) ---");
        ExpenseRequest req1 = new ExpenseRequest("EXP001", "John",
                "Office supplies", 500.00);
        System.out.println("\n📋 " + req1);
        teamLead.processRequest(req1);

        // Example 2: Medium expense
        System.out.println("\n--- Example 2: Department Expense ($3,500) ---");
        ExpenseRequest req2 = new ExpenseRequest("EXP002", "Sarah",
                "New laptops for team", 3500.00);
        System.out.println("\n📋 " + req2);
        teamLead.processRequest(req2);

        // Example 3: Large expense
        System.out.println("\n--- Example 3: Major Equipment ($15,000) ---");
        ExpenseRequest req3 = new ExpenseRequest("EXP003", "Mike",
                "Server infrastructure upgrade", 15000.00);
        System.out.println("\n📋 " + req3);
        teamLead.processRequest(req3);

        // Example 4: Very large expense
        System.out.println("\n--- Example 4: Capital Investment ($75,000) ---");
        ExpenseRequest req4 = new ExpenseRequest("EXP004", "Lisa",
                "New office renovation", 75000.00);
        System.out.println("\n📋 " + req4);
        teamLead.processRequest(req4);

        // Example 5: Executive level expense
        System.out.println("\n--- Example 5: Strategic Investment ($250,000) ---");
        ExpenseRequest req5 = new ExpenseRequest("EXP005", "Tom",
                "Acquisition of startup company", 250000.00);
        System.out.println("\n📋 " + req5);
        teamLead.processRequest(req5);

        // Example 6: Exceeds all limits
        System.out.println("\n--- Example 6: Exceeds All Limits ($750,000) ---");
        ExpenseRequest req6 = new ExpenseRequest("EXP006", "Rachel",
                "Major facility expansion", 750000.00);
        System.out.println("\n📋 " + req6);
        teamLead.processRequest(req6);

        // Example 7: Batch processing
        System.out.println("\n--- Example 7: Processing Multiple Requests ---");

        ExpenseRequest[] requests = {
                new ExpenseRequest("EXP007", "Alex", "Team lunch", 200.00),
                new ExpenseRequest("EXP008", "Emma", "Conference tickets", 2500.00),
                new ExpenseRequest("EXP009", "David", "Marketing campaign", 45000.00),
                new ExpenseRequest("EXP010", "Sophie", "Software licenses", 800.00)
        };

        for (ExpenseRequest req : requests) {
            System.out.println("\n📋 " + req);
            teamLead.processRequest(req);
        }

        System.out.println("\n─".repeat(70));
        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Chain of Responsibility pattern automatically routes");
        System.out.println("   expense requests to the appropriate approval authority");
        System.out.println("   based on amount. Each approver has a spending limit and");
        System.out.println("   escalates to the next level when exceeded!");
    }
}
