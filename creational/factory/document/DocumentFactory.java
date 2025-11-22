package creational.factory.document;

/**
 * This demonstrates the TRUE Factory Method Pattern using inheritance
 * (Different from Simple Factory which uses a static method)
 */

// ============================================================================
// PRODUCT HIERARCHY
// ============================================================================

/**
 * Product Interface - Document
 */
interface Document {
    void open();

    void save();

    void close();

    String getType();
}

/**
 * Concrete Product - PDF Document
 */
class PDFDocument implements Document {
    private String name;

    public PDFDocument(String name) {
        this.name = name;
    }

    @Override
    public void open() {
        System.out.println("📄 Opening PDF document: " + name);
        System.out.println("   Loading PDF renderer...");
    }

    @Override
    public void save() {
        System.out.println("💾 Saving PDF document: " + name);
        System.out.println("   Compressing and optimizing...");
    }

    @Override
    public void close() {
        System.out.println("❌ Closing PDF document: " + name);
    }

    @Override
    public String getType() {
        return "PDF";
    }
}

/**
 * Concrete Product - Word Document
 */
class WordDocument implements Document {
    private String name;

    public WordDocument(String name) {
        this.name = name;
    }

    @Override
    public void open() {
        System.out.println("📝 Opening Word document: " + name);
        System.out.println("   Loading Microsoft Word...");
    }

    @Override
    public void save() {
        System.out.println("💾 Saving Word document: " + name);
        System.out.println("   Applying formatting...");
    }

    @Override
    public void close() {
        System.out.println("❌ Closing Word document: " + name);
    }

    @Override
    public String getType() {
        return "WORD";
    }
}

/**
 * Concrete Product - Excel Document
 */
class ExcelDocument implements Document {
    private String name;

    public ExcelDocument(String name) {
        this.name = name;
    }

    @Override
    public void open() {
        System.out.println("📊 Opening Excel spreadsheet: " + name);
        System.out.println("   Loading formulas and charts...");
    }

    @Override
    public void save() {
        System.out.println("💾 Saving Excel spreadsheet: " + name);
        System.out.println("   Recalculating formulas...");
    }

    @Override
    public void close() {
        System.out.println("❌ Closing Excel spreadsheet: " + name);
    }

    @Override
    public String getType() {
        return "EXCEL";
    }
}

// ============================================================================
// CREATOR HIERARCHY (Factory Method Pattern)
// ============================================================================

/**
 * Abstract Creator - Declares the factory method
 * This is the key to Factory Method pattern
 */
abstract class DocumentCreator {

    /**
     * Factory Method - subclasses override this to create specific documents
     * This is the "factory method" that gives the pattern its name
     */
    public abstract Document createDocument(String name);

    /**
     * Template method that uses the factory method
     * This shows how the creator uses the factory method
     */
    public void newDocument(String name) {
        System.out.println("\n=== Creating New Document ===");
        Document doc = createDocument(name); // Calls the factory method
        doc.open();
        System.out.println("✓ Document ready for editing\n");
    }

    /**
     * Another operation that uses the factory method
     */
    public void openAndEdit(String name, String content) {
        Document doc = createDocument(name);
        doc.open();
        System.out.println("✏️  Editing content: " + content);
        doc.save();
        doc.close();
        System.out.println();
    }
}

/**
 * Concrete Creator - Creates PDF documents
 */
class PDFDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument(String name) {
        return new PDFDocument(name);
    }
}

/**
 * Concrete Creator - Creates Word documents
 */
class WordDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument(String name) {
        return new WordDocument(name);
    }
}

/**
 * Concrete Creator - Creates Excel documents
 */
class ExcelDocumentCreator extends DocumentCreator {
    @Override
    public Document createDocument(String name) {
        return new ExcelDocument(name);
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demonstrates the Factory Method Pattern
 */
public class DocumentFactory {

    public static void main(String[] args) {
        System.out.println("=== Factory Method Pattern Demo ===");
        System.out.println("(Document Management System)\n");

        // Example 1: Using different creators
        System.out.println("--- Example 1: Different Document Types ---");

        DocumentCreator pdfCreator = new PDFDocumentCreator();
        pdfCreator.newDocument("Report_2024.pdf");

        DocumentCreator wordCreator = new WordDocumentCreator();
        wordCreator.newDocument("Letter.docx");

        DocumentCreator excelCreator = new ExcelDocumentCreator();
        excelCreator.newDocument("Budget.xlsx");

        // Example 2: Polymorphic usage
        System.out.println("--- Example 2: Polymorphic Usage ---\n");
        demonstratePolymorphism();

        // Example 3: Real-world scenario
        System.out.println("--- Example 3: Document Processing ---\n");
        processDocuments();
    }

    /**
     * Demonstrates polymorphism - same code works with different creators
     */
    private static void demonstratePolymorphism() {
        // Array of different creators
        DocumentCreator[] creators = {
                new PDFDocumentCreator(),
                new WordDocumentCreator(),
                new ExcelDocumentCreator()
        };

        String[] names = {
                "Annual_Report.pdf",
                "Meeting_Notes.docx",
                "Sales_Data.xlsx"
        };

        // Same code works with all document types!
        for (int i = 0; i < creators.length; i++) {
            creators[i].openAndEdit(names[i], "Sample content for " + names[i]);
        }
    }

    /**
     * Real-world scenario: Processing different document types
     */
    private static void processDocuments() {
        // Simulate a document management system
        DocumentCreator creator;

        // Determine which creator to use based on file extension
        String fileName = "presentation.pdf";

        if (fileName.endsWith(".pdf")) {
            creator = new PDFDocumentCreator();
        } else if (fileName.endsWith(".docx")) {
            creator = new WordDocumentCreator();
        } else if (fileName.endsWith(".xlsx")) {
            creator = new ExcelDocumentCreator();
        } else {
            System.out.println("❌ Unsupported file type");
            return;
        }

        // Use the creator - client code doesn't need to know the concrete type
        Document doc = creator.createDocument(fileName);
        doc.open();
        doc.save();
        doc.close();

        System.out.println("\n✅ Document processed successfully!");
        System.out.println("   Type: " + doc.getType());
    }
}
