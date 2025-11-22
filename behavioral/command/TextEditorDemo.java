package behavioral.command;

/**
 * Command Pattern - Text Editor Example
 * 
 * Demonstrates Command pattern with undo/redo functionality in a text editor.
 * Shows how commands can maintain state for reversible operations.
 */

import java.util.Stack;

// ============================================================================
// COMMAND INTERFACE
// ============================================================================

/**
 * Command interface with execute and undo
 */
interface TextCommand {
    void execute();

    void undo();
}

// ============================================================================
// RECEIVER
// ============================================================================

/**
 * Receiver - Text Document
 */
class TextDocument {
    private StringBuilder content;

    public TextDocument() {
        this.content = new StringBuilder();
    }

    public void insertText(String text, int position) {
        content.insert(position, text);
        System.out.println("✏️  Inserted: \"" + text + "\" at position " + position);
    }

    public void deleteText(int position, int length) {
        String deleted = content.substring(position, position + length);
        content.delete(position, position + length);
        System.out.println("🗑️  Deleted: \"" + deleted + "\" from position " + position);
    }

    public void replaceText(int position, int length, String newText) {
        String old = content.substring(position, position + length);
        content.replace(position, position + length, newText);
        System.out.println("🔄 Replaced: \"" + old + "\" with \"" + newText + "\"");
    }

    public String getContent() {
        return content.toString();
    }

    public int getLength() {
        return content.length();
    }

    public void display() {
        System.out.println("📄 Document: \"" + content.toString() + "\"");
    }
}

// ============================================================================
// CONCRETE COMMANDS
// ============================================================================

/**
 * Command - Insert Text
 */
class InsertTextCommand implements TextCommand {
    private TextDocument document;
    private String text;
    private int position;

    public InsertTextCommand(TextDocument document, String text, int position) {
        this.document = document;
        this.text = text;
        this.position = position;
    }

    @Override
    public void execute() {
        document.insertText(text, position);
    }

    @Override
    public void undo() {
        document.deleteText(position, text.length());
    }
}

/**
 * Command - Delete Text
 */
class DeleteTextCommand implements TextCommand {
    private TextDocument document;
    private int position;
    private int length;
    private String deletedText;

    public DeleteTextCommand(TextDocument document, int position, int length) {
        this.document = document;
        this.position = position;
        this.length = length;
        // Save the text that will be deleted
        this.deletedText = document.getContent().substring(position, position + length);
    }

    @Override
    public void execute() {
        document.deleteText(position, length);
    }

    @Override
    public void undo() {
        document.insertText(deletedText, position);
    }
}

/**
 * Command - Replace Text
 */
class ReplaceTextCommand implements TextCommand {
    private TextDocument document;
    private int position;
    private int length;
    private String newText;
    private String oldText;

    public ReplaceTextCommand(TextDocument document, int position, int length, String newText) {
        this.document = document;
        this.position = position;
        this.length = length;
        this.newText = newText;
        // Save the old text
        this.oldText = document.getContent().substring(position, position + length);
    }

    @Override
    public void execute() {
        document.replaceText(position, length, newText);
    }

    @Override
    public void undo() {
        document.replaceText(position, newText.length(), oldText);
    }
}

// ============================================================================
// INVOKER
// ============================================================================

/**
 * Invoker - Text Editor with undo/redo
 */
class TextEditor {
    private TextDocument document;
    private Stack<TextCommand> undoStack;
    private Stack<TextCommand> redoStack;

    public TextEditor() {
        this.document = new TextDocument();
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public void executeCommand(TextCommand command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear(); // Clear redo stack when new command is executed
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("❌ Nothing to undo");
            return;
        }

        System.out.println("⏪ Undo");
        TextCommand command = undoStack.pop();
        command.undo();
        redoStack.push(command);
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("❌ Nothing to redo");
            return;
        }

        System.out.println("⏩ Redo");
        TextCommand command = redoStack.pop();
        command.execute();
        undoStack.push(command);
    }

    public void display() {
        document.display();
    }

    public TextDocument getDocument() {
        return document;
    }

    public void printHistory() {
        System.out.println("\n📊 Command History:");
        System.out.println("   Undo stack size: " + undoStack.size());
        System.out.println("   Redo stack size: " + redoStack.size());
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class TextEditorDemo {

    public static void main(String[] args) {
        System.out.println("=== Command Pattern Demo - Text Editor (Undo/Redo) ===\n");

        TextEditor editor = new TextEditor();

        // Example 1: Basic text operations
        System.out.println("--- Example 1: Basic Operations ---\n");

        editor.executeCommand(new InsertTextCommand(editor.getDocument(), "Hello", 0));
        editor.display();

        System.out.println();
        editor.executeCommand(new InsertTextCommand(editor.getDocument(), " World", 5));
        editor.display();

        System.out.println();
        editor.executeCommand(new InsertTextCommand(editor.getDocument(), "!", 11));
        editor.display();

        // Example 2: Undo operations
        System.out.println("\n--- Example 2: Undo Operations ---\n");

        editor.undo();
        editor.display();

        System.out.println();
        editor.undo();
        editor.display();

        // Example 3: Redo operations
        System.out.println("\n--- Example 3: Redo Operations ---\n");

        editor.redo();
        editor.display();

        System.out.println();
        editor.redo();
        editor.display();

        // Example 4: Delete and undo
        System.out.println("\n--- Example 4: Delete and Undo ---\n");

        editor.executeCommand(new DeleteTextCommand(editor.getDocument(), 5, 6)); // Delete " World"
        editor.display();

        System.out.println();
        editor.undo();
        editor.display();

        // Example 5: Replace and undo
        System.out.println("\n--- Example 5: Replace and Undo ---\n");

        editor.executeCommand(new ReplaceTextCommand(editor.getDocument(), 0, 5, "Hi")); // Replace "Hello"
        editor.display();

        System.out.println();
        editor.undo();
        editor.display();

        // Example 6: Complex editing session
        System.out.println("\n--- Example 6: Complex Editing Session ---\n");

        TextEditor editor2 = new TextEditor();

        editor2.executeCommand(new InsertTextCommand(editor2.getDocument(), "The quick brown fox", 0));
        editor2.display();

        System.out.println();
        editor2.executeCommand(new InsertTextCommand(editor2.getDocument(), " jumps over the lazy dog", 19));
        editor2.display();

        System.out.println();
        editor2.executeCommand(new ReplaceTextCommand(editor2.getDocument(), 4, 5, "slow")); // Replace "quick"
        editor2.display();

        System.out.println();
        editor2.executeCommand(new DeleteTextCommand(editor2.getDocument(), 10, 6)); // Delete "brown "
        editor2.display();

        editor2.printHistory();

        System.out.println("\n⏪ Undoing all changes...\n");

        editor2.undo();
        editor2.display();

        System.out.println();
        editor2.undo();
        editor2.display();

        System.out.println();
        editor2.undo();
        editor2.display();

        System.out.println();
        editor2.undo();
        editor2.display();

        editor2.printHistory();

        System.out.println("\n⏩ Redoing all changes...\n");

        for (int i = 0; i < 4; i++) {
            editor2.redo();
            editor2.display();
            System.out.println();
        }

        editor2.printHistory();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Command pattern enables undo/redo by storing command");
        System.out.println("   history. Each command knows how to execute and undo itself,");
        System.out.println("   making it perfect for text editors and similar applications!");
    }
}
