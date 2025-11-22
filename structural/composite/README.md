# Composite Pattern

## 📚 Overview

The **Composite Pattern** is a structural design pattern that lets you compose objects into tree structures to represent part-whole hierarchies. It allows clients to treat individual objects and compositions of objects uniformly.

## 🎯 Intent

- Compose objects into tree structures to represent part-whole hierarchies
- Let clients treat individual objects and compositions uniformly
- Make it easier to add new kinds of components
- Provide a structure for building a hierarchy of objects

## 🏗️ Structure

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │ uses
       ▼
┌─────────────┐
│  Component  │◄─────────────┐
│ (interface) │              │
└──────┬──────┘              │
       △                     │
       │                     │
   ┌───┴────┐                │
   │        │                │
┌──┴──┐  ┌──┴────┐           │
│Leaf │  │Composite│─────────┘
└─────┘  │(contains)│
         └─────────┘
```

## 🔑 Key Components

1. **Component** - Interface for objects in composition, declares common operations
2. **Leaf** - Represents leaf objects (no children), defines behavior for primitive objects
3. **Composite** - Stores child components, implements child-related operations
4. **Client** - Manipulates objects through Component interface

## ✅ When to Use

Use the Composite pattern when:

- You want to represent part-whole hierarchies of objects
- You want clients to ignore differences between compositions and individual objects
- You have a tree structure (file system, organization chart, UI components)
- You need to apply operations uniformly across a hierarchy
- You want to add new component types easily

## ❌ When Not to Use

Avoid the Composite pattern when:

- Your structure is not hierarchical
- You need different operations for different types
- The overhead of treating everything uniformly is too high
- You need to distinguish between leaf and composite nodes

## 💡 Real-World Analogies

1. **File System** - Folders contain files and other folders
2. **Organization Chart** - Departments contain employees and sub-departments
3. **GUI Components** - Panels contain buttons, labels, and other panels
4. **Military Hierarchy** - Units contain soldiers and smaller units
5. **Menu System** - Menus contain menu items and sub-menus

## 🎨 Implementation Example

```java
// Component
interface FileSystemComponent {
    void display(String indent);
    int getSize();
}

// Leaf
class File implements FileSystemComponent {
    private String name;
    private int size;
    
    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }
    
    public void display(String indent) {
        System.out.println(indent + "📄 " + name + " (" + size + " KB)");
    }
    
    public int getSize() {
        return size;
    }
}

// Composite
class Folder implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();
    
    public Folder(String name) {
        this.name = name;
    }
    
    public void add(FileSystemComponent component) {
        children.add(component);
    }
    
    public void display(String indent) {
        System.out.println(indent + "📁 " + name);
        for (FileSystemComponent child : children) {
            child.display(indent + "  ");
        }
    }
    
    public int getSize() {
        int total = 0;
        for (FileSystemComponent child : children) {
            total += child.getSize();
        }
        return total;
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        root.add(new File("file1.txt", 10));
        
        Folder docs = new Folder("documents");
        docs.add(new File("doc1.pdf", 100));
        root.add(docs);
        
        root.display("");
        System.out.println("Total size: " + root.getSize() + " KB");
    }
}
```

## ✨ Advantages

1. **Uniform Treatment** - Treat individual and composite objects the same way
2. **Easy to Add Components** - New component types integrate easily
3. **Simplified Client Code** - Clients don't need to distinguish between types
4. **Flexibility** - Easy to add new kinds of components
5. **Natural Hierarchy** - Represents tree structures naturally

## ⚠️ Disadvantages

1. **Overly General** - Can make design too general
2. **Type Safety** - Hard to restrict component types
3. **Complexity** - Can be overkill for simple hierarchies
4. **Performance** - Recursive operations can be slow for deep trees

## 🔄 Related Patterns

- **Decorator** - Often used together; Decorator adds responsibilities, Composite adds structure
- **Iterator** - Can traverse composite structures
- **Visitor** - Can apply operations across composite structure
- **Chain of Responsibility** - Often used with Composite for parent-child chains
- **Flyweight** - Can share components to reduce memory

## 📊 Comparison: Composite vs Decorator

| Aspect | Composite | Decorator |
|--------|-----------|-----------|
| **Intent** | Part-whole hierarchy | Add responsibilities |
| **Structure** | Tree structure | Linear wrapping |
| **Focus** | Composition | Enhancement |
| **Children** | Multiple children | One wrapped object |

## 🎯 Best Practices

1. **Clear Interface** - Component interface should be clear and minimal
2. **Child Management** - Decide where to put add/remove methods (Component or Composite)
3. **Parent References** - Consider maintaining parent references for traversal
4. **Caching** - Cache results of expensive operations (like getSize())
5. **Null Checks** - Handle null children gracefully
6. **Immutability** - Consider making composites immutable when possible

## 🚀 Common Use Cases

1. **File Systems** - Files and directories
2. **GUI Frameworks** - Containers and components (Swing, JavaFX)
3. **Organization Charts** - Employees and departments
4. **Graphics Systems** - Shapes and groups of shapes
5. **Menu Systems** - Menus and menu items
6. **Document Structure** - Paragraphs, sections, chapters
7. **Expression Trees** - Mathematical or logical expressions

## 📖 Examples in This Package

1. **FileSystemDemo.java** - File system with files and folders
2. **OrganizationDemo.java** - Company organization chart
3. **GraphicsDemo.java** - Graphics editor with shapes and groups
4. **MenuSystemDemo.java** - Restaurant menu with categories and items

## 🔍 Key Takeaways

- Composite pattern treats individual objects and compositions uniformly
- Perfect for representing tree structures and hierarchies
- Simplifies client code by eliminating type checks
- Makes it easy to add new component types
- Essential for building flexible, extensible hierarchies

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java Swing components use Composite pattern extensively

---

**Remember**: The Composite pattern is like a family tree - individuals and groups are treated the same way, and you can nest groups within groups! 🌳
