package behavioral.template;

/**
 * Template Method Pattern - Report Generator Example
 * 
 * Demonstrates template method for generating reports in different formats
 * (PDF, HTML, Excel) with a common structure.
 */

// ============================================================================
// ABSTRACT CLASS
// ============================================================================

/**
 * Abstract Report Generator
 */
abstract class ReportGenerator {

    /**
     * Template Method - defines report generation algorithm
     */
    public final void generateReport(String title, String[] data) {
        startDocument();
        addHeader(title);
        addBody(data);
        addFooter();
        endDocument();
        saveReport(title);
    }

    // Primitive operations - must be implemented
    protected abstract void startDocument();

    protected abstract void addHeader(String title);

    protected abstract void addBody(String[] data);

    protected abstract void addFooter();

    protected abstract void endDocument();

    protected abstract void saveReport(String title);

    // Hook - can be overridden
    protected String getAuthor() {
        return "System Generated";
    }

    protected String getTimestamp() {
        return java.time.LocalDateTime.now().toString();
    }
}

// ============================================================================
// CONCRETE CLASSES
// ============================================================================

/**
 * PDF Report Generator
 */
class PDFReportGenerator extends ReportGenerator {

    @Override
    protected void startDocument() {
        System.out.println("📕 Starting PDF document");
        System.out.println("📕 Setting PDF metadata");
    }

    @Override
    protected void addHeader(String title) {
        System.out.println("📕 Adding PDF Header:");
        System.out.println("   ═══════════════════════════════════");
        System.out.println("   " + title.toUpperCase());
        System.out.println("   ═══════════════════════════════════");
        System.out.println("   Author: " + getAuthor());
        System.out.println("   Date: " + getTimestamp());
    }

    @Override
    protected void addBody(String[] data) {
        System.out.println("📕 Adding PDF Body:");
        for (int i = 0; i < data.length; i++) {
            System.out.println("   " + (i + 1) + ". " + data[i]);
        }
    }

    @Override
    protected void addFooter() {
        System.out.println("📕 Adding PDF Footer:");
        System.out.println("   ───────────────────────────────────");
        System.out.println("   Page 1 of 1 | Confidential");
    }

    @Override
    protected void endDocument() {
        System.out.println("📕 Finalizing PDF document");
    }

    @Override
    protected void saveReport(String title) {
        System.out.println("📕 Saving as: " + title.replace(" ", "_") + ".pdf");
    }
}

/**
 * HTML Report Generator
 */
class HTMLReportGenerator extends ReportGenerator {

    @Override
    protected void startDocument() {
        System.out.println("🌐 Starting HTML document");
        System.out.println("🌐 <!DOCTYPE html>");
        System.out.println("🌐 <html><head><title>Report</title></head><body>");
    }

    @Override
    protected void addHeader(String title) {
        System.out.println("🌐 Adding HTML Header:");
        System.out.println("   <header>");
        System.out.println("     <h1>" + title + "</h1>");
        System.out.println("     <p>By: " + getAuthor() + "</p>");
        System.out.println("     <p>Generated: " + getTimestamp() + "</p>");
        System.out.println("   </header>");
    }

    @Override
    protected void addBody(String[] data) {
        System.out.println("🌐 Adding HTML Body:");
        System.out.println("   <main>");
        System.out.println("     <ul>");
        for (String item : data) {
            System.out.println("       <li>" + item + "</li>");
        }
        System.out.println("     </ul>");
        System.out.println("   </main>");
    }

    @Override
    protected void addFooter() {
        System.out.println("🌐 Adding HTML Footer:");
        System.out.println("   <footer>");
        System.out.println("     <p>&copy; 2024 Report System</p>");
        System.out.println("   </footer>");
    }

    @Override
    protected void endDocument() {
        System.out.println("🌐 </body></html>");
        System.out.println("🌐 Finalizing HTML document");
    }

    @Override
    protected void saveReport(String title) {
        System.out.println("🌐 Saving as: " + title.replace(" ", "_") + ".html");
    }
}

/**
 * Excel Report Generator
 */
class ExcelReportGenerator extends ReportGenerator {

    @Override
    protected void startDocument() {
        System.out.println("📗 Starting Excel workbook");
        System.out.println("📗 Creating new worksheet");
    }

    @Override
    protected void addHeader(String title) {
        System.out.println("📗 Adding Excel Header:");
        System.out.println("   Row 1: [" + title + "]");
        System.out.println("   Row 2: [Author: " + getAuthor() + "]");
        System.out.println("   Row 3: [Date: " + getTimestamp() + "]");
        System.out.println("   Row 4: [---]");
    }

    @Override
    protected void addBody(String[] data) {
        System.out.println("📗 Adding Excel Data:");
        for (int i = 0; i < data.length; i++) {
            System.out.println("   Row " + (i + 5) + ": [" + (i + 1) + " | " + data[i] + "]");
        }
    }

    @Override
    protected void addFooter() {
        System.out.println("📗 Adding Excel Footer:");
        System.out.println("   Last Row: [Total Items: " +
                (5 + 3) + " | End of Report]");
    }

    @Override
    protected void endDocument() {
        System.out.println("📗 Applying formatting and styles");
        System.out.println("📗 Finalizing Excel workbook");
    }

    @Override
    protected void saveReport(String title) {
        System.out.println("📗 Saving as: " + title.replace(" ", "_") + ".xlsx");
    }
}

/**
 * Markdown Report Generator
 */
class MarkdownReportGenerator extends ReportGenerator {

    @Override
    protected void startDocument() {
        System.out.println("📝 Starting Markdown document");
    }

    @Override
    protected void addHeader(String title) {
        System.out.println("📝 Adding Markdown Header:");
        System.out.println("   # " + title);
        System.out.println("   **Author:** " + getAuthor());
        System.out.println("   **Date:** " + getTimestamp());
        System.out.println("   ---");
    }

    @Override
    protected void addBody(String[] data) {
        System.out.println("📝 Adding Markdown Body:");
        for (int i = 0; i < data.length; i++) {
            System.out.println("   " + (i + 1) + ". " + data[i]);
        }
    }

    @Override
    protected void addFooter() {
        System.out.println("📝 Adding Markdown Footer:");
        System.out.println("   ---");
        System.out.println("   *Generated by Report System*");
    }

    @Override
    protected void endDocument() {
        System.out.println("📝 Finalizing Markdown document");
    }

    @Override
    protected void saveReport(String title) {
        System.out.println("📝 Saving as: " + title.replace(" ", "_") + ".md");
    }

    @Override
    protected String getAuthor() {
        return "Markdown Generator v1.0";
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class ReportGeneratorDemo {

    public static void main(String[] args) {
        System.out.println("=== Template Method Pattern Demo - Report Generator ===\n");

        String[] salesData = {
                "Q1 Sales: $125,000",
                "Q2 Sales: $150,000",
                "Q3 Sales: $175,000",
                "Q4 Sales: $200,000"
        };

        // Example 1: Generate PDF Report
        System.out.println("--- Example 1: PDF Report ---\n");
        ReportGenerator pdfReport = new PDFReportGenerator();
        pdfReport.generateReport("Annual Sales Report", salesData);

        // Example 2: Generate HTML Report
        System.out.println("\n--- Example 2: HTML Report ---\n");
        ReportGenerator htmlReport = new HTMLReportGenerator();
        htmlReport.generateReport("Annual Sales Report", salesData);

        // Example 3: Generate Excel Report
        System.out.println("\n--- Example 3: Excel Report ---\n");
        ReportGenerator excelReport = new ExcelReportGenerator();
        excelReport.generateReport("Annual Sales Report", salesData);

        // Example 4: Generate Markdown Report
        System.out.println("\n--- Example 4: Markdown Report ---\n");
        ReportGenerator mdReport = new MarkdownReportGenerator();
        mdReport.generateReport("Annual Sales Report", salesData);

        // Example 5: Batch Report Generation
        System.out.println("\n--- Example 5: Batch Report Generation ---\n");

        ReportGenerator[] generators = {
                new PDFReportGenerator(),
                new HTMLReportGenerator(),
                new ExcelReportGenerator(),
                new MarkdownReportGenerator()
        };

        String[] formats = { "PDF", "HTML", "Excel", "Markdown" };
        String[] productData = {
                "Product A: 1,200 units",
                "Product B: 850 units",
                "Product C: 2,100 units"
        };

        for (int i = 0; i < generators.length; i++) {
            System.out.println("📊 Generating " + formats[i] + " report...");
            System.out.println("─".repeat(50));
            generators[i].generateReport("Product Inventory", productData);
            System.out.println();
        }

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Template Method pattern defines a fixed report structure");
        System.out.println("   (start → header → body → footer → end → save) while each");
        System.out.println("   format implements its own specific rendering. The hook method");
        System.out.println("   (getAuthor) can be customized or use the default value!");
    }
}
