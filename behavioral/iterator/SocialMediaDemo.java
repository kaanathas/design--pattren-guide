package behavioral.iterator;

/**
 * Iterator Pattern - Social Media Feed Example
 * 
 * Demonstrates different iterators for social media posts:
 * - Chronological (newest first)
 * - Popular (most likes first)
 * - Filtered (by hashtag)
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================================
// DATA MODEL
// ============================================================================

/**
 * Social Media Post
 */
class Post {
    private String author;
    private String content;
    private int likes;
    private List<String> hashtags;
    private long timestamp;

    public Post(String author, String content, int likes, String... hashtags) {
        this.author = author;
        this.content = content;
        this.likes = likes;
        this.hashtags = new ArrayList<>();
        for (String tag : hashtags) {
            this.hashtags.add(tag);
        }
        this.timestamp = System.currentTimeMillis();
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public int getLikes() {
        return likes;
    }

    public List<String> getHashtags() {
        return hashtags;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "@" + author + ": " + content + " [" + likes + " ❤️] " + hashtags;
    }
}

// ============================================================================
// ITERATOR INTERFACE
// ============================================================================

/**
 * Post Iterator interface
 */
interface PostIterator {
    boolean hasNext();

    Post next();
}

// ============================================================================
// CONCRETE ITERATORS
// ============================================================================

/**
 * Chronological Iterator (newest first)
 */
class ChronologicalIterator implements PostIterator {
    private List<Post> posts;
    private int position;

    public ChronologicalIterator(List<Post> posts) {
        this.posts = new ArrayList<>(posts);
        // Sort by timestamp descending (newest first)
        this.posts.sort((a, b) -> Long.compare(b.getTimestamp(), a.getTimestamp()));
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < posts.size();
    }

    @Override
    public Post next() {
        return posts.get(position++);
    }
}

/**
 * Popular Iterator (most likes first)
 */
class PopularIterator implements PostIterator {
    private List<Post> posts;
    private int position;

    public PopularIterator(List<Post> posts) {
        this.posts = new ArrayList<>(posts);
        // Sort by likes descending
        this.posts.sort((a, b) -> Integer.compare(b.getLikes(), a.getLikes()));
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < posts.size();
    }

    @Override
    public Post next() {
        return posts.get(position++);
    }
}

/**
 * Filtered Iterator (by hashtag)
 */
class FilteredIterator implements PostIterator {
    private List<Post> filteredPosts;
    private int position;

    public FilteredIterator(List<Post> posts, String hashtag) {
        this.filteredPosts = new ArrayList<>();
        for (Post post : posts) {
            if (post.getHashtags().contains(hashtag)) {
                filteredPosts.add(post);
            }
        }
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < filteredPosts.size();
    }

    @Override
    public Post next() {
        return filteredPosts.get(position++);
    }
}

// ============================================================================
// AGGREGATE
// ============================================================================

/**
 * Social Media Feed
 */
class SocialMediaFeed {
    private List<Post> posts;

    public SocialMediaFeed() {
        this.posts = new ArrayList<>();
    }

    public void addPost(Post post) {
        posts.add(post);
        System.out.println("📱 Posted: " + post.getContent().substring(0,
                Math.min(30, post.getContent().length())) + "...");
    }

    public PostIterator createChronologicalIterator() {
        return new ChronologicalIterator(posts);
    }

    public PostIterator createPopularIterator() {
        return new PopularIterator(posts);
    }

    public PostIterator createFilteredIterator(String hashtag) {
        return new FilteredIterator(posts, hashtag);
    }

    public int getPostCount() {
        return posts.size();
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class SocialMediaDemo {

    public static void main(String[] args) {
        System.out.println("=== Iterator Pattern Demo - Social Media Feed ===\n");

        // Create feed and add posts
        SocialMediaFeed feed = new SocialMediaFeed();

        System.out.println("--- Creating Posts ---\n");

        // Simulate posts with different timestamps
        feed.addPost(new Post("alice", "Just finished my morning coffee! ☕", 45,
                "#coffee", "#morning"));

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        feed.addPost(new Post("bob", "Check out this amazing sunset! 🌅", 120,
                "#sunset", "#photography"));

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        feed.addPost(new Post("charlie", "New blog post about Java design patterns!", 78,
                "#java", "#programming"));

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        feed.addPost(new Post("diana", "Loving this new coffee shop! ☕", 92,
                "#coffee", "#foodie"));

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        feed.addPost(new Post("eve", "Beautiful day for photography! 📸", 156,
                "#photography", "#nature"));

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }
        feed.addPost(new Post("frank", "Learning design patterns is fun! 💻", 63,
                "#programming", "#learning"));

        System.out.println("\n📊 Total posts: " + feed.getPostCount());

        // Example 1: Chronological feed
        System.out.println("\n--- Example 1: Chronological Feed (Newest First) ---\n");
        PostIterator chronological = feed.createChronologicalIterator();
        int count = 1;
        while (chronological.hasNext()) {
            System.out.println(count + ". " + chronological.next());
            count++;
        }

        // Example 2: Popular feed
        System.out.println("\n--- Example 2: Popular Feed (Most Likes First) ---\n");
        PostIterator popular = feed.createPopularIterator();
        count = 1;
        while (popular.hasNext()) {
            System.out.println(count + ". " + popular.next());
            count++;
        }

        // Example 3: Filtered by hashtag
        System.out.println("\n--- Example 3: Filtered by #coffee ---\n");
        PostIterator coffeeFilter = feed.createFilteredIterator("#coffee");
        count = 1;
        while (coffeeFilter.hasNext()) {
            System.out.println(count + ". " + coffeeFilter.next());
            count++;
        }

        System.out.println("\n--- Example 4: Filtered by #programming ---\n");
        PostIterator programmingFilter = feed.createFilteredIterator("#programming");
        count = 1;
        while (programmingFilter.hasNext()) {
            System.out.println(count + ". " + programmingFilter.next());
            count++;
        }

        // Example 5: Top 3 popular posts
        System.out.println("\n--- Example 5: Top 3 Popular Posts ---\n");
        PostIterator topPosts = feed.createPopularIterator();
        count = 1;
        while (topPosts.hasNext() && count <= 3) {
            System.out.println("🏆 #" + count + ": " + topPosts.next());
            count++;
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Iterator pattern allows us to traverse the same");
        System.out.println("   social media feed in different ways (chronological,");
        System.out.println("   popular, filtered) without exposing the internal");
        System.out.println("   list structure. Each iterator provides a different");
        System.out.println("   view of the same data!");
    }
}
