package structural.proxy;

/**
 * Proxy Pattern - Virtual Proxy Example (Image Loading)
 * 
 * The Proxy pattern provides a surrogate or placeholder for another object
 * to control access to it. In this example, we use a Virtual Proxy to
 * implement lazy loading of large images.
 * 
 * Components:
 * - Subject: Image interface
 * - RealSubject: RealImage (expensive to load)
 * - Proxy: ProxyImage (delays loading until needed)
 */

// ============================================================================
// SUBJECT INTERFACE
// ============================================================================

/**
 * Subject - Common interface for RealImage and ProxyImage
 */
interface Image {
    void display();

    String getInfo();
}

// ============================================================================
// REAL SUBJECT
// ============================================================================

/**
 * RealSubject - The actual image (expensive to create)
 */
class RealImage implements Image {
    private String filename;
    private int width;
    private int height;
    private long loadTime;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("📥 Loading image from disk: " + filename);

        // Simulate expensive loading operation
        try {
            Thread.sleep(1000); // Simulate 1 second load time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Simulate image properties
        this.width = 1920;
        this.height = 1080;
        this.loadTime = System.currentTimeMillis();

        System.out.println("✅ Image loaded: " + filename + " (" + width + "x" + height + ")");
    }

    @Override
    public void display() {
        System.out.println("🖼️  Displaying: " + filename + " (" + width + "x" + height + ")");
    }

    @Override
    public String getInfo() {
        return filename + " [" + width + "x" + height + "] - Loaded at: " + loadTime;
    }
}

// ============================================================================
// PROXY
// ============================================================================

/**
 * Proxy - Delays image loading until display() is called
 */
class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
        System.out.println("📋 ProxyImage created for: " + filename + " (not loaded yet)");
    }

    @Override
    public void display() {
        // Lazy loading: create real image only when needed
        if (realImage == null) {
            System.out.println("🔄 First access - loading real image...");
            realImage = new RealImage(filename);
        }
        realImage.display();
    }

    @Override
    public String getInfo() {
        if (realImage == null) {
            return filename + " [Not loaded yet]";
        }
        return realImage.getInfo();
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class ImageProxyDemo {

    public static void main(String[] args) {
        System.out.println("=== Proxy Pattern Demo - Virtual Proxy (Image Loading) ===\n");

        // Example 1: Basic lazy loading
        System.out.println("--- Example 1: Lazy Loading ---\n");

        System.out.println("Creating proxy images (no loading yet)...");
        Image image1 = new ProxyImage("vacation_photo.jpg");
        Image image2 = new ProxyImage("family_portrait.jpg");
        Image image3 = new ProxyImage("landscape.jpg");

        System.out.println("\n⏱️  All proxies created instantly!\n");

        System.out.println("Now displaying first image:");
        image1.display(); // Loads and displays

        System.out.println("\nDisplaying first image again:");
        image1.display(); // Just displays (already loaded)

        // Example 2: Multiple images
        System.out.println("\n--- Example 2: Multiple Images ---\n");

        System.out.println("Displaying second image:");
        image2.display(); // Loads and displays

        System.out.println("\nDisplaying third image:");
        image3.display(); // Loads and displays

        // Example 3: Image gallery
        System.out.println("\n--- Example 3: Image Gallery ---\n");

        Image[] gallery = {
                new ProxyImage("photo1.jpg"),
                new ProxyImage("photo2.jpg"),
                new ProxyImage("photo3.jpg"),
                new ProxyImage("photo4.jpg"),
                new ProxyImage("photo5.jpg")
        };

        System.out.println("✅ Gallery created with 5 images (all proxies)\n");

        System.out.println("📊 Gallery info (before loading):");
        for (int i = 0; i < gallery.length; i++) {
            System.out.println("   " + (i + 1) + ". " + gallery[i].getInfo());
        }

        System.out.println("\n🎬 Displaying only first 2 images:");
        gallery[0].display();
        System.out.println();
        gallery[1].display();

        System.out.println("\n📊 Gallery info (after partial loading):");
        for (int i = 0; i < gallery.length; i++) {
            System.out.println("   " + (i + 1) + ". " + gallery[i].getInfo());
        }

        // Example 4: Performance comparison
        System.out.println("\n--- Example 4: Performance Comparison ---\n");

        System.out.println("⏱️  Without Proxy (loading all images immediately):");
        long startTime = System.currentTimeMillis();

        Image[] directImages = new Image[3];
        for (int i = 0; i < 3; i++) {
            directImages[i] = new RealImage("direct_image_" + (i + 1) + ".jpg");
        }

        long directTime = System.currentTimeMillis() - startTime;
        System.out.println("   Time taken: " + directTime + "ms\n");

        System.out.println("⏱️  With Proxy (lazy loading):");
        startTime = System.currentTimeMillis();

        Image[] proxyImages = new Image[3];
        for (int i = 0; i < 3; i++) {
            proxyImages[i] = new ProxyImage("proxy_image_" + (i + 1) + ".jpg");
        }

        long proxyTime = System.currentTimeMillis() - startTime;
        System.out.println("   Time taken: " + proxyTime + "ms");

        System.out.println("\n💡 Performance Benefit:");
        System.out.println("   Direct loading: " + directTime + "ms");
        System.out.println("   Proxy creation: " + proxyTime + "ms");
        System.out.println("   Savings: ~" + (directTime - proxyTime) + "ms");

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Virtual Proxy delays expensive image loading until");
        System.out.println("   the image is actually needed. This improves startup time");
        System.out.println("   and saves resources when images aren't displayed!");
    }
}
