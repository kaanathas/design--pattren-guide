package structural.composite;

/**
 * Composite Pattern - File System Example
 * 
 * The Composite pattern lets you compose objects into tree structures
 * to represent part-whole hierarchies. It allows clients to treat
 * individual objects and compositions uniformly.
 * 
 * In this example:
 * - Component: FileSystemComponent (interface)
 * - Leaf: File
 * - Composite: Folder
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Common interface for files and folders
 */
interface FileSystemComponent {
    String getName();

    int getSize();

    void display(String indent);

    void search(String name);
}

// ============================================================================
// LEAF
// ============================================================================

/**
 * Leaf - Represents a file (no children)
 */
class File implements FileSystemComponent {
    private String name;
    private int size; // in KB
    private String type;

    public File(String name, int size, String type) {
        this.name = name;
        this.size = size;
        this.type = type;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void display(String indent) {
        String icon = getIcon();
        System.out.println(indent + icon + " " + name + " (" + size + " KB)");
    }

    @Override
    public void search(String searchName) {
        if (name.toLowerCase().contains(searchName.toLowerCase())) {
            System.out.println("   Found: 📄 " + name);
        }
    }

    private String getIcon() {
        switch (type.toLowerCase()) {
            case "txt":
                return "📝";
            case "pdf":
                return "📕";
            case "jpg":
            case "png":
                return "🖼️";
            case "mp3":
                return "🎵";
            case "mp4":
                return "🎬";
            case "zip":
                return "📦";
            default:
                return "📄";
        }
    }
}

// ============================================================================
// COMPOSITE
// ============================================================================

/**
 * Composite - Represents a folder (can contain files and other folders)
 */
class Folder implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children;

    public Folder(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void add(FileSystemComponent component) {
        children.add(component);
    }

    public void remove(FileSystemComponent component) {
        children.remove(component);
    }

    public List<FileSystemComponent> getChildren() {
        return children;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "📁 " + name + "/");
        for (FileSystemComponent child : children) {
            child.display(indent + "  ");
        }
    }

    @Override
    public void search(String searchName) {
        if (name.toLowerCase().contains(searchName.toLowerCase())) {
            System.out.println("   Found: 📁 " + name + "/");
        }
        for (FileSystemComponent child : children) {
            child.search(searchName);
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class FileSystemDemo {

    public static void main(String[] args) {
        System.out.println("=== Composite Pattern Demo - File System ===\n");

        // Create root folder
        Folder root = new Folder("root");

        // Create documents folder
        Folder documents = new Folder("documents");
        documents.add(new File("resume.pdf", 150, "pdf"));
        documents.add(new File("cover_letter.txt", 5, "txt"));
        documents.add(new File("portfolio.pdf", 500, "pdf"));

        // Create photos folder
        Folder photos = new Folder("photos");
        photos.add(new File("vacation1.jpg", 2000, "jpg"));
        photos.add(new File("vacation2.jpg", 1800, "jpg"));
        photos.add(new File("family.png", 1500, "png"));

        // Create vacation subfolder
        Folder vacation = new Folder("vacation_2024");
        vacation.add(new File("beach.jpg", 2500, "jpg"));
        vacation.add(new File("sunset.jpg", 2200, "jpg"));
        photos.add(vacation);

        // Create music folder
        Folder music = new Folder("music");
        music.add(new File("song1.mp3", 3500, "mp3"));
        music.add(new File("song2.mp3", 4000, "mp3"));

        // Create videos folder
        Folder videos = new Folder("videos");
        videos.add(new File("tutorial.mp4", 50000, "mp4"));
        videos.add(new File("presentation.mp4", 35000, "mp4"));

        // Add everything to root
        root.add(documents);
        root.add(photos);
        root.add(music);
        root.add(videos);
        root.add(new File("readme.txt", 2, "txt"));
        root.add(new File("backup.zip", 10000, "zip"));

        // Example 1: Display entire file system
        System.out.println("--- Example 1: File System Structure ---\n");
        root.display("");

        // Example 2: Calculate total size
        System.out.println("\n--- Example 2: Calculate Sizes ---\n");
        System.out.println("📊 Size Analysis:");
        System.out.println("   Documents: " + documents.getSize() + " KB");
        System.out.println("   Photos: " + photos.getSize() + " KB");
        System.out.println("   Music: " + music.getSize() + " KB");
        System.out.println("   Videos: " + videos.getSize() + " KB");
        System.out.println("   Total: " + root.getSize() + " KB");
        System.out.println("   Total: " + String.format("%.2f", root.getSize() / 1024.0) + " MB");

        // Example 3: Search for files
        System.out.println("\n--- Example 3: Search Files ---\n");
        System.out.println("🔍 Searching for 'vacation':");
        root.search("vacation");

        System.out.println("\n🔍 Searching for 'pdf':");
        root.search("pdf");

        // Example 4: Add new files dynamically
        System.out.println("\n--- Example 4: Add New Files ---\n");
        System.out.println("➕ Adding new files to documents...");
        documents.add(new File("report.pdf", 300, "pdf"));
        documents.add(new File("notes.txt", 10, "txt"));

        System.out.println("\n📁 Updated documents folder:");
        documents.display("");
        System.out.println("\n   New size: " + documents.getSize() + " KB");

        // Example 5: Nested structure
        System.out.println("\n--- Example 5: Deep Nesting ---\n");
        Folder projects = new Folder("projects");
        Folder project1 = new Folder("project_alpha");
        Folder src = new Folder("src");
        src.add(new File("Main.java", 15, "txt"));
        src.add(new File("Utils.java", 10, "txt"));
        project1.add(src);
        project1.add(new File("README.md", 5, "txt"));
        projects.add(project1);

        root.add(projects);

        System.out.println("📁 Projects structure:");
        projects.display("");

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Composite pattern allows us to treat Files and Folders");
        System.out.println("   uniformly through the FileSystemComponent interface.");
        System.out.println("   We can calculate sizes, display, and search recursively");
        System.out.println("   without knowing if we're dealing with a file or folder!");
    }
}
