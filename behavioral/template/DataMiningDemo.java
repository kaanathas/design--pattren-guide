package behavioral.template;

/**
 * Template Method Pattern - Data Mining Example
 * 
 * Demonstrates template method for data mining from different sources
 * (PDF, CSV, Database) with a common algorithm structure.
 */

// ============================================================================
// ABSTRACT CLASS
// ============================================================================

/**
 * Abstract class for data mining
 */
abstract class DataMiner {

    /**
     * Template Method - defines data mining algorithm
     */
    public final void mine(String path) {
        openFile(path);
        extractData();
        parseData();
        analyzeData();
        sendReport();
        closeFile();
    }

    // Common operations
    private void sendReport() {
        System.out.println("📧 Sending report to stakeholders");
    }

    // Primitive operations - must be implemented by subclasses
    protected abstract void openFile(String path);

    protected abstract void extractData();

    protected abstract void parseData();

    protected abstract void closeFile();

    // Hook - can be overridden
    protected void analyzeData() {
        System.out.println("📊 Performing standard data analysis");
    }
}

// ============================================================================
// CONCRETE CLASSES
// ============================================================================

/**
 * PDF Data Miner
 */
class PDFDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("📕 Opening PDF file: " + path);
    }

    @Override
    protected void extractData() {
        System.out.println("📕 Extracting text from PDF");
    }

    @Override
    protected void parseData() {
        System.out.println("📕 Parsing PDF data into structured format");
    }

    @Override
    protected void closeFile() {
        System.out.println("📕 Closing PDF file");
    }

    @Override
    protected void analyzeData() {
        System.out.println("📊 Analyzing PDF data with OCR enhancement");
    }
}

/**
 * CSV Data Miner
 */
class CSVDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("📊 Opening CSV file: " + path);
    }

    @Override
    protected void extractData() {
        System.out.println("📊 Reading CSV rows");
    }

    @Override
    protected void parseData() {
        System.out.println("📊 Parsing CSV columns and values");
    }

    @Override
    protected void closeFile() {
        System.out.println("📊 Closing CSV file");
    }
}

/**
 * Database Data Miner
 */
class DatabaseDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("🗄️  Connecting to database: " + path);
    }

    @Override
    protected void extractData() {
        System.out.println("🗄️  Executing SQL queries");
    }

    @Override
    protected void parseData() {
        System.out.println("🗄️  Parsing result sets");
    }

    @Override
    protected void closeFile() {
        System.out.println("🗄️  Closing database connection");
    }

    @Override
    protected void analyzeData() {
        System.out.println("📊 Analyzing database data with statistical models");
    }
}

/**
 * Excel Data Miner
 */
class ExcelDataMiner extends DataMiner {

    @Override
    protected void openFile(String path) {
        System.out.println("📗 Opening Excel file: " + path);
    }

    @Override
    protected void extractData() {
        System.out.println("📗 Reading Excel sheets");
    }

    @Override
    protected void parseData() {
        System.out.println("📗 Parsing cells and formulas");
    }

    @Override
    protected void closeFile() {
        System.out.println("📗 Closing Excel file");
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class DataMiningDemo {

    public static void main(String[] args) {
        System.out.println("=== Template Method Pattern Demo - Data Mining ===\n");

        // Example 1: Mining PDF data
        System.out.println("--- Example 1: Mining PDF Data ---\n");
        DataMiner pdfMiner = new PDFDataMiner();
        pdfMiner.mine("reports/annual_report.pdf");

        // Example 2: Mining CSV data
        System.out.println("\n--- Example 2: Mining CSV Data ---\n");
        DataMiner csvMiner = new CSVDataMiner();
        csvMiner.mine("data/sales_data.csv");

        // Example 3: Mining database data
        System.out.println("\n--- Example 3: Mining Database Data ---\n");
        DataMiner dbMiner = new DatabaseDataMiner();
        dbMiner.mine("jdbc:mysql://localhost:3306/analytics");

        // Example 4: Mining Excel data
        System.out.println("\n--- Example 4: Mining Excel Data ---\n");
        DataMiner excelMiner = new ExcelDataMiner();
        excelMiner.mine("spreadsheets/financial_data.xlsx");

        // Example 5: Batch processing
        System.out.println("\n--- Example 5: Batch Data Mining ---\n");

        DataMiner[] miners = {
                new PDFDataMiner(),
                new CSVDataMiner(),
                new DatabaseDataMiner(),
                new ExcelDataMiner()
        };

        String[] sources = {
                "reports/q1_report.pdf",
                "data/customer_data.csv",
                "jdbc:mysql://localhost:3306/sales",
                "spreadsheets/budget.xlsx"
        };

        String[] types = { "PDF", "CSV", "Database", "Excel" };

        for (int i = 0; i < miners.length; i++) {
            System.out.println("🔄 Processing " + types[i] + " source " + (i + 1) + "/" + miners.length);
            miners[i].mine(sources[i]);
            System.out.println();
        }

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Template Method pattern defines a common data mining");
        System.out.println("   algorithm (open → extract → parse → analyze → report → close)");
        System.out.println("   while allowing each data source to implement specific steps.");
        System.out.println("   The hook method (analyzeData) can be customized or use default!");
    }
}
