package structural.decorator;

/**
 * Decorator Pattern - Data Stream Example
 * 
 * Demonstrates adding compression and encryption to data streams
 */

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Data Source interface
 */
interface DataSource {
    void writeData(String data);

    String readData();
}

// ============================================================================
// CONCRETE COMPONENT
// ============================================================================

/**
 * Concrete Component - File Data Source
 */
class FileDataSource implements DataSource {
    private String filename;
    private String data;

    public FileDataSource(String filename) {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        System.out.println("📁 Writing to file: " + filename);
        System.out.println("   Data: " + data);
        this.data = data;
    }

    @Override
    public String readData() {
        System.out.println("📁 Reading from file: " + filename);
        return data;
    }
}

// ============================================================================
// DECORATOR BASE CLASS
// ============================================================================

/**
 * Abstract Decorator - Base class for data decorators
 */
abstract class DataSourceDecorator implements DataSource {
    protected DataSource wrappee;

    public DataSourceDecorator(DataSource source) {
        this.wrappee = source;
    }

    @Override
    public void writeData(String data) {
        wrappee.writeData(data);
    }

    @Override
    public String readData() {
        return wrappee.readData();
    }
}

// ============================================================================
// CONCRETE DECORATORS
// ============================================================================

/**
 * Concrete Decorator 1 - Encryption
 */
class EncryptionDecorator extends DataSourceDecorator {
    public EncryptionDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        System.out.println("🔒 Encrypting data...");
        String encrypted = encrypt(data);
        System.out.println("   Encrypted: " + encrypted);
        super.writeData(encrypted);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("🔓 Decrypting data...");
        String decrypted = decrypt(data);
        System.out.println("   Decrypted: " + decrypted);
        return decrypted;
    }

    private String encrypt(String data) {
        // Simple encryption simulation (reverse string)
        return new StringBuilder(data).reverse().toString();
    }

    private String decrypt(String data) {
        // Simple decryption simulation (reverse string)
        return new StringBuilder(data).reverse().toString();
    }
}

/**
 * Concrete Decorator 2 - Compression
 */
class CompressionDecorator extends DataSourceDecorator {
    public CompressionDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        System.out.println("📦 Compressing data...");
        String compressed = compress(data);
        System.out.println("   Original size: " + data.length() + " bytes");
        System.out.println("   Compressed size: " + compressed.length() + " bytes");
        System.out.println("   Compression ratio: " +
                String.format("%.1f%%", (1 - (double) compressed.length() / data.length()) * 100));
        super.writeData(compressed);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("📂 Decompressing data...");
        String decompressed = decompress(data);
        System.out.println("   Decompressed size: " + decompressed.length() + " bytes");
        return decompressed;
    }

    private String compress(String data) {
        // Simple compression simulation (remove spaces and lowercase)
        return "COMPRESSED[" + data.replace(" ", "").toLowerCase() + "]";
    }

    private String decompress(String data) {
        // Simple decompression simulation
        if (data.startsWith("COMPRESSED[") && data.endsWith("]")) {
            return data.substring(11, data.length() - 1).toUpperCase();
        }
        return data;
    }
}

/**
 * Concrete Decorator 3 - Logging
 */
class LoggingDecorator extends DataSourceDecorator {
    private int writeCount = 0;
    private int readCount = 0;

    public LoggingDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        writeCount++;
        System.out.println("📝 Logging write operation #" + writeCount);
        System.out.println("   Timestamp: " + System.currentTimeMillis());
        System.out.println("   Data length: " + data.length() + " bytes");
        super.writeData(data);
        System.out.println("   ✓ Write operation logged");
    }

    @Override
    public String readData() {
        readCount++;
        System.out.println("📝 Logging read operation #" + readCount);
        System.out.println("   Timestamp: " + System.currentTimeMillis());
        String data = super.readData();
        System.out.println("   Data length: " + data.length() + " bytes");
        System.out.println("   ✓ Read operation logged");
        return data;
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing data stream decorators
 */
public class DataStreamDemo {

    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Demo - Data Streams ===\n");

        String sensitiveData = "Secret Message: Password is 12345";

        // Example 1: Plain file write/read
        System.out.println("--- Example 1: Plain File Operations ---");
        DataSource source1 = new FileDataSource("data.txt");
        source1.writeData(sensitiveData);
        System.out.println("\nReading back:");
        String read1 = source1.readData();
        System.out.println("Result: " + read1);

        // Example 2: Encrypted file
        System.out.println("\n--- Example 2: Encrypted File ---");
        DataSource source2 = new FileDataSource("encrypted.txt");
        source2 = new EncryptionDecorator(source2);
        source2.writeData(sensitiveData);
        System.out.println("\nReading back:");
        String read2 = source2.readData();
        System.out.println("Result: " + read2);

        // Example 3: Compressed file
        System.out.println("\n--- Example 3: Compressed File ---");
        DataSource source3 = new FileDataSource("compressed.dat");
        source3 = new CompressionDecorator(source3);
        source3.writeData(sensitiveData);
        System.out.println("\nReading back:");
        String read3 = source3.readData();
        System.out.println("Result: " + read3);

        // Example 4: Encrypted + Compressed
        System.out.println("\n--- Example 4: Encrypted + Compressed ---");
        DataSource source4 = new FileDataSource("secure.dat");
        source4 = new EncryptionDecorator(source4);
        source4 = new CompressionDecorator(source4);
        source4.writeData(sensitiveData);
        System.out.println("\nReading back:");
        String read4 = source4.readData();
        System.out.println("Result: " + read4);

        // Example 5: Full stack - Logging + Encryption + Compression
        System.out.println("\n--- Example 5: Full Stack (Logging + Encryption + Compression) ---");
        DataSource source5 = new FileDataSource("production.dat");
        source5 = new EncryptionDecorator(source5);
        source5 = new CompressionDecorator(source5);
        source5 = new LoggingDecorator(source5);

        System.out.println("\n🔽 WRITE OPERATION:");
        source5.writeData(sensitiveData);

        System.out.println("\n🔼 READ OPERATION:");
        String read5 = source5.readData();
        System.out.println("\n✓ Final Result: " + read5);

        // Example 6: Different order
        System.out.println("\n--- Example 6: Different Decorator Order ---");
        System.out.println("Order: Compression → Encryption → Logging");
        DataSource source6 = new FileDataSource("alternative.dat");
        source6 = new CompressionDecorator(source6);
        source6 = new EncryptionDecorator(source6);
        source6 = new LoggingDecorator(source6);

        source6.writeData("Different order test");

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Decorators can be stacked in any order, each adding its");
        System.out.println("   own layer of functionality. The order matters - data flows");
        System.out.println("   through decorators from outermost to innermost on write,");
        System.out.println("   and innermost to outermost on read.");
    }
}
