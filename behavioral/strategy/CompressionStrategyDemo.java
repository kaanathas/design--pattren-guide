package behavioral.strategy;

/**
 * Strategy Pattern - File Compression Example
 * 
 * Demonstrates different compression algorithms that can be selected at runtime
 */

// ============================================================================
// STRATEGY INTERFACE
// ============================================================================

/**
 * Strategy Interface for compression algorithms
 */
interface CompressionStrategy {
    byte[] compress(String data);

    String decompress(byte[] compressedData);

    String getCompressionType();

    int getCompressionRatio();
}

// ============================================================================
// CONCRETE STRATEGIES
// ============================================================================

/**
 * ZIP Compression Strategy
 */
class ZipCompressionStrategy implements CompressionStrategy {

    @Override
    public byte[] compress(String data) {
        System.out.println("📦 Compressing using ZIP algorithm...");
        // Simulated compression
        String compressed = "ZIP[" + data + "]";
        return compressed.getBytes();
    }

    @Override
    public String decompress(byte[] compressedData) {
        System.out.println("📂 Decompressing ZIP data...");
        String data = new String(compressedData);
        return data.substring(4, data.length() - 1); // Remove ZIP[ and ]
    }

    @Override
    public String getCompressionType() {
        return "ZIP";
    }

    @Override
    public int getCompressionRatio() {
        return 60; // 60% compression
    }
}

/**
 * RAR Compression Strategy
 */
class RarCompressionStrategy implements CompressionStrategy {

    @Override
    public byte[] compress(String data) {
        System.out.println("📦 Compressing using RAR algorithm...");
        String compressed = "RAR[" + data + "]";
        return compressed.getBytes();
    }

    @Override
    public String decompress(byte[] compressedData) {
        System.out.println("📂 Decompressing RAR data...");
        String data = new String(compressedData);
        return data.substring(4, data.length() - 1);
    }

    @Override
    public String getCompressionType() {
        return "RAR";
    }

    @Override
    public int getCompressionRatio() {
        return 70; // 70% compression (better than ZIP)
    }
}

/**
 * 7Z Compression Strategy
 */
class SevenZipCompressionStrategy implements CompressionStrategy {

    @Override
    public byte[] compress(String data) {
        System.out.println("📦 Compressing using 7-Zip algorithm...");
        String compressed = "7Z[" + data + "]";
        return compressed.getBytes();
    }

    @Override
    public String decompress(byte[] compressedData) {
        System.out.println("📂 Decompressing 7-Zip data...");
        String data = new String(compressedData);
        return data.substring(3, data.length() - 1);
    }

    @Override
    public String getCompressionType() {
        return "7-Zip";
    }

    @Override
    public int getCompressionRatio() {
        return 80; // 80% compression (best)
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Context - File Compressor that uses a compression strategy
 */
class FileCompressor {
    private CompressionStrategy strategy;

    public void setCompressionStrategy(CompressionStrategy strategy) {
        this.strategy = strategy;
        System.out.println("\n✓ Compression strategy set to: " + strategy.getCompressionType());
    }

    public void compressFile(String fileName, String content) {
        if (strategy == null) {
            System.out.println("❌ No compression strategy set!");
            return;
        }

        System.out.println("\n📄 File: " + fileName);
        System.out.println("   Original size: " + content.length() + " bytes");
        System.out.println("   Content: " + content);

        byte[] compressed = strategy.compress(content);

        System.out.println("   Compressed size: " + compressed.length + " bytes");
        System.out.println("   Compression ratio: " + strategy.getCompressionRatio() + "%");
        System.out.println("   ✓ File compressed successfully!");

        // Test decompression
        String decompressed = strategy.decompress(compressed);
        System.out.println("   Decompressed: " + decompressed);
        System.out.println("   Integrity check: " + (content.equals(decompressed) ? "✓ PASSED" : "✗ FAILED"));
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing different compression strategies
 */
public class CompressionStrategyDemo {

    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern Demo - File Compression ===\n");

        FileCompressor compressor = new FileCompressor();
        String fileContent = "Hello World! This is a test file for compression.";

        // Example 1: ZIP Compression
        System.out.println("--- Example 1: ZIP Compression ---");
        compressor.setCompressionStrategy(new ZipCompressionStrategy());
        compressor.compressFile("document.txt", fileContent);

        // Example 2: RAR Compression
        System.out.println("\n--- Example 2: RAR Compression ---");
        compressor.setCompressionStrategy(new RarCompressionStrategy());
        compressor.compressFile("image.jpg", "Binary image data here...");

        // Example 3: 7-Zip Compression
        System.out.println("\n--- Example 3: 7-Zip Compression ---");
        compressor.setCompressionStrategy(new SevenZipCompressionStrategy());
        compressor.compressFile("video.mp4", "Large video file data...");

        // Example 4: Choosing best compression
        System.out.println("\n--- Example 4: Choosing Best Compression ---");
        System.out.println("Comparing compression ratios:");

        CompressionStrategy[] strategies = {
                new ZipCompressionStrategy(),
                new RarCompressionStrategy(),
                new SevenZipCompressionStrategy()
        };

        CompressionStrategy bestStrategy = null;
        int bestRatio = 0;

        for (CompressionStrategy strategy : strategies) {
            System.out.println("   " + strategy.getCompressionType() + ": " +
                    strategy.getCompressionRatio() + "%");
            if (strategy.getCompressionRatio() > bestRatio) {
                bestRatio = strategy.getCompressionRatio();
                bestStrategy = strategy;
            }
        }

        System.out.println("\n🏆 Best compression: " + bestStrategy.getCompressionType() +
                " (" + bestRatio + "%)");
        compressor.setCompressionStrategy(bestStrategy);
        compressor.compressFile("archive.dat", "Important data to compress efficiently");

        System.out.println("\n✅ Demo completed!");
    }
}
