package behavioral.iterator;

/**
 * Iterator Pattern - Book Collection Example
 * 
 * The Iterator pattern provides a way to access elements of a collection
 * sequentially without exposing its underlying representation.
 * 
 * This example shows a library book collection with custom iterator.
 */

// ============================================================================
// DATA MODEL
// ============================================================================

/**
 * Book class
 */
class Book {
    private String title;
    private String author;
    private String isbn;
    private int year;

    public Book(String title, String author, String isbn, int year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " (" + year + ")";
    }
}

// ============================================================================
// ITERATOR INTERFACE
// ============================================================================

/**
 * Iterator interface
 */
interface BookIterator {
    boolean hasNext();

    Book next();

    void reset();
}

// ============================================================================
// AGGREGATE INTERFACE
// ============================================================================

/**
 * Collection interface
 */
interface BookCollection {
    void addBook(Book book);

    void removeBook(Book book);

    BookIterator createIterator();

    BookIterator createReverseIterator();
}

// ============================================================================
// CONCRETE ITERATORS
// ============================================================================

/**
 * Forward Iterator
 */
class ForwardBookIterator implements BookIterator {
    private Book[] books;
    private int position;

    public ForwardBookIterator(Book[] books) {
        this.books = books;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < books.length && books[position] != null;
    }

    @Override
    public Book next() {
        return books[position++];
    }

    @Override
    public void reset() {
        position = 0;
    }
}

/**
 * Reverse Iterator
 */
class ReverseBookIterator implements BookIterator {
    private Book[] books;
    private int position;

    public ReverseBookIterator(Book[] books) {
        this.books = books;
        // Find last non-null position
        position = books.length - 1;
        while (position >= 0 && books[position] == null) {
            position--;
        }
    }

    @Override
    public boolean hasNext() {
        return position >= 0 && books[position] != null;
    }

    @Override
    public Book next() {
        return books[position--];
    }

    @Override
    public void reset() {
        position = books.length - 1;
        while (position >= 0 && books[position] == null) {
            position--;
        }
    }
}

// ============================================================================
// CONCRETE AGGREGATE
// ============================================================================

/**
 * Library - Concrete Collection
 */
class Library implements BookCollection {
    private Book[] books;
    private int count;

    public Library(int capacity) {
        books = new Book[capacity];
        count = 0;
    }

    @Override
    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            System.out.println("📚 Added: " + book);
        } else {
            System.out.println("❌ Library is full!");
        }
    }

    @Override
    public void removeBook(Book book) {
        for (int i = 0; i < count; i++) {
            if (books[i].equals(book)) {
                // Shift elements
                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[--count] = null;
                System.out.println("🗑️  Removed: " + book);
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }

    @Override
    public BookIterator createIterator() {
        return new ForwardBookIterator(books);
    }

    @Override
    public BookIterator createReverseIterator() {
        return new ReverseBookIterator(books);
    }

    public int getCount() {
        return count;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class BookCollectionDemo {

    public static void main(String[] args) {
        System.out.println("=== Iterator Pattern Demo - Book Collection ===\n");

        // Create library
        Library library = new Library(10);

        // Add books
        System.out.println("--- Adding Books to Library ---\n");
        library.addBook(new Book("1984", "George Orwell", "978-0451524935", 1949));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "978-0061120084", 1960));
        library.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 1925));
        library.addBook(new Book("Pride and Prejudice", "Jane Austen", "978-0141439518", 1813));
        library.addBook(new Book("The Catcher in the Rye", "J.D. Salinger", "978-0316769488", 1951));

        // Example 1: Forward iteration
        System.out.println("\n--- Example 1: Forward Iteration ---\n");
        System.out.println("📖 Browsing library (forward):");
        BookIterator iterator = library.createIterator();
        int count = 1;
        while (iterator.hasNext()) {
            System.out.println("   " + count + ". " + iterator.next());
            count++;
        }

        // Example 2: Reverse iteration
        System.out.println("\n--- Example 2: Reverse Iteration ---\n");
        System.out.println("📖 Browsing library (reverse):");
        BookIterator reverseIterator = library.createReverseIterator();
        count = 1;
        while (reverseIterator.hasNext()) {
            System.out.println("   " + count + ". " + reverseIterator.next());
            count++;
        }

        // Example 3: Multiple simultaneous iterations
        System.out.println("\n--- Example 3: Multiple Simultaneous Iterations ---\n");
        BookIterator iter1 = library.createIterator();
        BookIterator iter2 = library.createIterator();

        System.out.println("📖 Iterator 1 - First 2 books:");
        for (int i = 0; i < 2 && iter1.hasNext(); i++) {
            System.out.println("   " + iter1.next());
        }

        System.out.println("\n📖 Iterator 2 - First 3 books:");
        for (int i = 0; i < 3 && iter2.hasNext(); i++) {
            System.out.println("   " + iter2.next());
        }

        System.out.println("\n📖 Iterator 1 - Remaining books:");
        while (iter1.hasNext()) {
            System.out.println("   " + iter1.next());
        }

        // Example 4: Reset iterator
        System.out.println("\n--- Example 4: Reset Iterator ---\n");
        BookIterator resetIterator = library.createIterator();

        System.out.println("📖 First pass:");
        count = 0;
        while (resetIterator.hasNext() && count < 2) {
            System.out.println("   " + resetIterator.next());
            count++;
        }

        System.out.println("\n🔄 Resetting iterator...\n");
        resetIterator.reset();

        System.out.println("📖 Second pass (after reset):");
        count = 0;
        while (resetIterator.hasNext() && count < 3) {
            System.out.println("   " + resetIterator.next());
            count++;
        }

        // Example 5: Search using iterator
        System.out.println("\n--- Example 5: Search Using Iterator ---\n");
        String searchAuthor = "Harper Lee";
        System.out.println("🔍 Searching for books by: " + searchAuthor);

        BookIterator searchIterator = library.createIterator();
        boolean found = false;
        while (searchIterator.hasNext()) {
            Book book = searchIterator.next();
            if (book.getAuthor().equals(searchAuthor)) {
                System.out.println("   ✅ Found: " + book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("   ❌ No books found by " + searchAuthor);
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Iterator pattern provides sequential access to books");
        System.out.println("   without exposing the internal array structure. We can have");
        System.out.println("   multiple iterators (forward, reverse) and traverse the same");
        System.out.println("   collection simultaneously without interference!");
    }
}
