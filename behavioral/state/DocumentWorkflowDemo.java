package behavioral.state;

/**
 * State Pattern - Document Workflow Example
 * 
 * Demonstrates state pattern for document approval workflow
 * with states: Draft, Moderation, Published, Rejected
 */

// ============================================================================
// STATE INTERFACE
// ============================================================================

/**
 * Document State interface
 */
interface DocumentState {
    void publish(Document document);

    void reject(Document document);

    void approve(Document document);

    void edit(Document document, String content);
}

// ============================================================================
// CONCRETE STATES
// ============================================================================

/**
 * Draft State
 */
class DraftState implements DocumentState {

    @Override
    public void publish(Document document) {
        System.out.println("📝 Submitting draft for moderation...");
        document.setState(new ModerationState());
    }

    @Override
    public void reject(Document document) {
        System.out.println("❌ Cannot reject a draft");
    }

    @Override
    public void approve(Document document) {
        System.out.println("❌ Cannot approve a draft - submit for moderation first");
    }

    @Override
    public void edit(Document document, String content) {
        System.out.println("✏️  Editing draft content");
        document.setContent(content);
    }
}

/**
 * Moderation State
 */
class ModerationState implements DocumentState {

    @Override
    public void publish(Document document) {
        System.out.println("❌ Document is under moderation");
    }

    @Override
    public void reject(Document document) {
        System.out.println("❌ Document rejected - returning to draft");
        document.setState(new DraftState());
    }

    @Override
    public void approve(Document document) {
        System.out.println("✅ Document approved - publishing...");
        document.setState(new PublishedState());
    }

    @Override
    public void edit(Document document, String content) {
        System.out.println("❌ Cannot edit during moderation");
    }
}

/**
 * Published State
 */
class PublishedState implements DocumentState {

    @Override
    public void publish(Document document) {
        System.out.println("❌ Document is already published");
    }

    @Override
    public void reject(Document document) {
        System.out.println("❌ Cannot reject published document");
    }

    @Override
    public void approve(Document document) {
        System.out.println("❌ Document is already approved");
    }

    @Override
    public void edit(Document document, String content) {
        System.out.println("❌ Cannot edit published document - create new draft");
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Document - Context
 */
class Document {
    private DocumentState state;
    private String title;
    private String content;
    private String author;

    public Document(String title, String author) {
        this.title = title;
        this.author = author;
        this.content = "";
        this.state = new DraftState();
        System.out.println("📄 New document created: \"" + title + "\" by " + author);
    }

    public void publish() {
        state.publish(this);
    }

    public void reject() {
        state.reject(this);
    }

    public void approve() {
        state.approve(this);
    }

    public void edit(String content) {
        state.edit(this, content);
    }

    public void setState(DocumentState state) {
        this.state = state;
        System.out.println("🔄 State changed to: " + state.getClass().getSimpleName());
    }

    public void setContent(String content) {
        this.content = content;
        System.out.println("   Content updated: " + content.substring(0, Math.min(50, content.length())) + "...");
    }

    public void printStatus() {
        System.out.println("\n📊 Document Status:");
        System.out.println("   Title: " + title);
        System.out.println("   Author: " + author);
        System.out.println("   State: " + state.getClass().getSimpleName());
        System.out.println("   Content: "
                + (content.isEmpty() ? "(empty)" : content.substring(0, Math.min(50, content.length())) + "..."));
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class DocumentWorkflowDemo {

    public static void main(String[] args) {
        System.out.println("=== State Pattern Demo - Document Workflow ===\n");

        // Example 1: Normal workflow
        System.out.println("--- Example 1: Normal Workflow ---\n");

        Document doc1 = new Document("Design Patterns Guide", "Alice");
        doc1.edit("Introduction to design patterns...");
        doc1.publish();
        doc1.approve();
        doc1.printStatus();

        // Example 2: Rejection workflow
        System.out.println("\n--- Example 2: Rejection Workflow ---\n");

        Document doc2 = new Document("Java Tutorial", "Bob");
        doc2.edit("This is a tutorial about Java programming...");
        doc2.publish();
        doc2.reject();
        doc2.edit("Updated content with improvements...");
        doc2.publish();
        doc2.approve();
        doc2.printStatus();

        // Example 3: Invalid operations
        System.out.println("\n--- Example 3: Invalid Operations ---\n");

        Document doc3 = new Document("Quick Guide", "Charlie");
        doc3.approve(); // Cannot approve draft
        doc3.reject(); // Cannot reject draft

        // Example 4: Try to edit published document
        System.out.println("\n--- Example 4: Edit Published Document ---\n");

        Document doc4 = new Document("Final Report", "Diana");
        doc4.edit("Final report content...");
        doc4.publish();
        doc4.approve();
        doc4.edit("Trying to modify published content..."); // Not allowed
        doc4.printStatus();

        // Example 5: Complete lifecycle
        System.out.println("\n--- Example 5: Complete Lifecycle ---\n");

        Document doc5 = new Document("Research Paper", "Eve");

        System.out.println("\n📝 Step 1: Draft");
        doc5.edit("Abstract: This paper discusses...");
        doc5.printStatus();

        System.out.println("\n📝 Step 2: Submit for Moderation");
        doc5.publish();
        doc5.printStatus();

        System.out.println("\n📝 Step 3: Approve and Publish");
        doc5.approve();
        doc5.printStatus();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The State pattern manages document workflow states");
        System.out.println("   (Draft, Moderation, Published). Each state defines");
        System.out.println("   what operations are allowed, preventing invalid");
        System.out.println("   transitions and maintaining workflow integrity!");
    }
}
