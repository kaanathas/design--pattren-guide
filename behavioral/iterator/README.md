# Iterator Pattern

## 📚 Overview

The **Iterator Pattern** is a behavioral design pattern that provides a way to access elements of a collection sequentially without exposing its underlying representation. It's one of the most commonly used patterns and is built into most programming languages.

## 🎯 Intent

- Provide a way to access elements of a collection sequentially
- Hide the internal structure of the collection
- Support multiple simultaneous traversals of the same collection
- Provide a uniform interface for traversing different collection structures
- Follow the Single Responsibility Principle by separating traversal from collection

## 🏗️ Structure

```
┌─────────────────┐
│    Client       │
└────────┬────────┘
         │ uses
         ▼
┌─────────────────┐         ┌──────────────────┐
│   Aggregate     │◄────────│    Iterator      │
│  (interface)    │         │   (interface)    │
│                 │         │                  │
│+ createIterator()│         │+ hasNext()       │
└────────┬────────┘         │+ next()          │
         △                  │+ remove()        │
         │                  └────────┬─────────┘
         │                           △
┌────────┴─────────┐        ┌────────┴─────────┐
│Concrete          │        │Concrete          │
│Aggregate         │───────►│Iterator          │
│                  │creates │                  │
│+ createIterator()│        │+ hasNext()       │
│- items[]         │        │+ next()          │
└──────────────────┘        │- currentIndex    │
                            └──────────────────┘
```

## 🔑 Key Components

1. **Iterator** - Interface defining traversal operations (hasNext, next, remove)
2. **Concrete Iterator** - Implements Iterator interface, keeps track of current position
3. **Aggregate** - Interface for creating Iterator
4. **Concrete Aggregate** - Implements Aggregate, returns Concrete Iterator instance

## ✅ When to Use

Use the Iterator pattern when:

- You want to access collection elements without exposing internal structure
- You need to support multiple simultaneous traversals
- You want a uniform interface for traversing different collections
- You want to decouple collection traversal from the collection itself
- You need different ways to traverse the same collection

## ❌ When Not to Use

Avoid the Iterator pattern when:

- Collection is simple and direct access is sufficient
- You only need one way to traverse
- Performance overhead is unacceptable
- The collection structure is unlikely to change

## 💡 Real-World Analogies

1. **TV Remote** - Navigate channels sequentially without knowing internal structure
2. **Book Pages** - Turn pages one by one without seeing binding
3. **Playlist** - Move through songs without knowing storage format
4. **Museum Tour** - Visit exhibits in order without knowing building layout
5. **Menu Navigation** - Browse items without knowing data structure

## 🎨 Implementation Example

```java
// Iterator interface
interface Iterator<T> {
    boolean hasNext();
    T next();
}

// Aggregate interface
interface Collection<T> {
    Iterator<T> createIterator();
}

// Concrete Iterator
class ArrayIterator<T> implements Iterator<T> {
    private T[] items;
    private int position = 0;
    
    public ArrayIterator(T[] items) {
        this.items = items;
    }
    
    public boolean hasNext() {
        return position < items.length;
    }
    
    public T next() {
        return items[position++];
    }
}

// Concrete Aggregate
class ArrayCollection<T> implements Collection<T> {
    private T[] items;
    
    public ArrayCollection(T[] items) {
        this.items = items;
    }
    
    public Iterator<T> createIterator() {
        return new ArrayIterator<>(items);
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        String[] names = {"Alice", "Bob", "Charlie"};
        Collection<String> collection = new ArrayCollection<>(names);
        Iterator<String> iterator = collection.createIterator();
        
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
```

## ✨ Advantages

1. **Single Responsibility** - Separates traversal logic from collection
2. **Open/Closed Principle** - Can add new iterators without changing collection
3. **Multiple Traversals** - Can have multiple iterators on same collection
4. **Uniform Interface** - Same interface for different collection types
5. **Encapsulation** - Hides internal collection structure

## ⚠️ Disadvantages

1. **Overhead** - May be overkill for simple collections
2. **Complexity** - Adds extra classes and interfaces
3. **Performance** - Slightly slower than direct access
4. **State Management** - Iterator must track position

## 🔄 Related Patterns

- **Composite** - Often used with Iterator to traverse tree structures
- **Factory Method** - Can be used to create iterators
- **Memento** - Can store iterator state
- **Visitor** - Can traverse collection using Iterator

## 📊 Comparison: Iterator vs For-Each

| Aspect | Iterator | For-Each |
|--------|----------|----------|
| **Control** | Full control | Limited control |
| **Remove** | Can remove during iteration | Cannot remove |
| **Direction** | Can be bidirectional | Forward only |
| **Custom** | Can customize traversal | Standard traversal |
| **Simplicity** | More verbose | More concise |

## 🎯 Best Practices

1. **Fail-Fast** - Throw exception if collection modified during iteration
2. **Remove Support** - Implement remove() carefully or throw UnsupportedOperationException
3. **Null Safety** - Handle null elements appropriately
4. **Thread Safety** - Consider concurrent modifications
5. **Multiple Iterators** - Ensure independent iterator instances
6. **Reset** - Consider providing reset() method for reusability

## 🚀 Common Use Cases

1. **Collections Framework** - Java's Iterator interface
2. **Database Results** - Iterate through query results
3. **File Systems** - Traverse directory structures
4. **Trees/Graphs** - Different traversal strategies (DFS, BFS)
5. **Menu Systems** - Navigate menu items
6. **Playlists** - Iterate through songs
7. **Social Media Feeds** - Scroll through posts

## 📖 Examples in This Package

1. **BookCollectionDemo.java** - Library book collection with custom iterator
2. **SocialMediaDemo.java** - Social media feed with different iterators
3. **MenuIteratorDemo.java** - Restaurant menu with composite iterator
4. **PlaylistDemo.java** - Music playlist with shuffle and repeat iterators

## 🔍 Key Takeaways

- Iterator provides sequential access without exposing structure
- Separates traversal logic from collection
- Supports multiple simultaneous traversals
- Built into most modern programming languages
- Essential for collection abstraction
- Enables uniform traversal interface

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java Collections Framework documentation

---

**Remember**: The Iterator pattern is like a bookmark - it helps you navigate through content without needing to know how it's organized! 📖
