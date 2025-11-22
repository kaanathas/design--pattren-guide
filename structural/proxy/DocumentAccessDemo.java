package structural.proxy;

/**
 * Proxy Pattern - Protection Proxy Example (Document Access Control)
 * 
 * Demonstrates using a Protection Proxy to control access to documents
 * based on user roles and permissions.
 */

// ============================================================================
// USER AND ROLE DEFINITIONS
// ============================================================================

enum Role {
    VIEWER, EDITOR, ADMIN
}

class User {
    private String name;
    private Role role;

    public User(String name, Role role) {
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }
}

// ============================================================================
// SUBJECT INTERFACE
// ============================================================================

/**
 * Subject - Document interface
 */
interface Document {
    void view(User user);

    void edit(User user, String content);

    void delete(User user);

    String getContent();
}

// ============================================================================
// REAL SUBJECT
// ============================================================================

/**
 * RealSubject - Actual document
 */
class RealDocument implements Document {
    private String title;
    private String content;

    public RealDocument(String title, String content) {
        this.title = title;
        this.content = content;
        System.out.println("📄 Document created: " + title);
    }

    @Override
    public void view(User user) {
        System.out.println("👁️  " + user.getName() + " viewing document: " + title);
        System.out.println("   Content: " + content);
    }

    @Override
    public void edit(User user, String newContent) {
        System.out.println("✏️  " + user.getName() + " editing document: " + title);
        this.content = newContent;
        System.out.println("   ✅ Document updated");
    }

    @Override
    public void delete(User user) {
        System.out.println("🗑️  " + user.getName() + " deleting document: " + title);
        System.out.println("   ✅ Document deleted");
    }

    @Override
    public String getContent() {
        return content;
    }
}

// ============================================================================
// PROXY
// ============================================================================

/**
 * Proxy - Controls access based on user permissions
 */
class DocumentProxy implements Document {
    private RealDocument realDocument;
    private String title;
    private String initialContent;

    public DocumentProxy(String title, String content) {
        this.title = title;
        this.initialContent = content;
        System.out.println("🔒 Protected document proxy created: " + title);
    }

    private RealDocument getRealDocument() {
        if (realDocument == null) {
            realDocument = new RealDocument(title, initialContent);
        }
        return realDocument;
    }

    @Override
    public void view(User user) {
        // Everyone can view
        System.out.println("🔐 Checking view permission for: " + user.getName() +
                " (" + user.getRole() + ")");
        System.out.println("   ✅ Permission granted");
        getRealDocument().view(user);
    }

    @Override
    public void edit(User user, String content) {
        System.out.println("🔐 Checking edit permission for: " + user.getName() +
                " (" + user.getRole() + ")");

        // Only EDITOR and ADMIN can edit
        if (user.getRole() == Role.EDITOR || user.getRole() == Role.ADMIN) {
            System.out.println("   ✅ Permission granted");
            getRealDocument().edit(user, content);
        } else {
            System.out.println("   ❌ Permission denied - " + user.getRole() +
                    " cannot edit documents");
        }
    }

    @Override
    public void delete(User user) {
        System.out.println("🔐 Checking delete permission for: " + user.getName() +
                " (" + user.getRole() + ")");

        // Only ADMIN can delete
        if (user.getRole() == Role.ADMIN) {
            System.out.println("   ✅ Permission granted");
            getRealDocument().delete(user);
        } else {
            System.out.println("   ❌ Permission denied - Only ADMIN can delete documents");
        }
    }

    @Override
    public String getContent() {
        return getRealDocument().getContent();
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class DocumentAccessDemo {

    public static void main(String[] args) {
        System.out.println("=== Proxy Pattern Demo - Protection Proxy (Access Control) ===\n");

        // Create users with different roles
        User viewer = new User("Alice", Role.VIEWER);
        User editor = new User("Bob", Role.EDITOR);
        User admin = new User("Charlie", Role.ADMIN);

        // Create protected document
        Document doc = new DocumentProxy("Confidential Report",
                "This is sensitive information.");

        System.out.println();

        // Example 1: Viewer trying different operations
        System.out.println("--- Example 1: Viewer Access ---\n");

        doc.view(viewer);
        System.out.println();

        doc.edit(viewer, "Trying to modify...");
        System.out.println();

        doc.delete(viewer);

        // Example 2: Editor trying different operations
        System.out.println("\n--- Example 2: Editor Access ---\n");

        doc.view(editor);
        System.out.println();

        doc.edit(editor, "Updated by editor - new content here.");
        System.out.println();

        doc.delete(editor);

        // Example 3: Admin trying different operations
        System.out.println("\n--- Example 3: Admin Access ---\n");

        doc.view(admin);
        System.out.println();

        doc.edit(admin, "Updated by admin - final version.");
        System.out.println();

        doc.delete(admin);

        // Example 4: Multiple documents with different access patterns
        System.out.println("\n--- Example 4: Multiple Documents ---\n");

        Document publicDoc = new DocumentProxy("Public Announcement",
                "Everyone can read this.");
        Document privateDoc = new DocumentProxy("Private Notes",
                "Only editors and admins can modify.");

        System.out.println("\n📋 Public Document Access:");
        publicDoc.view(viewer);

        System.out.println("\n📋 Private Document Access:");
        privateDoc.view(viewer);
        System.out.println();
        privateDoc.edit(viewer, "Trying to edit private doc...");
        System.out.println();
        privateDoc.edit(editor, "Editor updating private doc.");

        // Example 5: Access log
        System.out.println("\n--- Example 5: Access Patterns Summary ---\n");

        System.out.println("📊 Permission Matrix:");
        System.out.println("   Operation | VIEWER | EDITOR | ADMIN");
        System.out.println("   ----------|--------|--------|-------");
        System.out.println("   View      |   ✅   |   ✅   |   ✅");
        System.out.println("   Edit      |   ❌   |   ✅   |   ✅");
        System.out.println("   Delete    |   ❌   |   ❌   |   ✅");

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Protection Proxy controls access to the real document");
        System.out.println("   based on user roles. It checks permissions before allowing");
        System.out.println("   operations, providing security without changing the document!");
    }
}
