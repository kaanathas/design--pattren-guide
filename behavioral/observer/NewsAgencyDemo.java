package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - News Agency Example
 * 
 * Demonstrates news distribution to different media outlets
 */

// ============================================================================
// SUBJECT
// ============================================================================

/**
 * News Agency - Subject that publishes news
 */
class NewsAgency {
    private String agencyName;
    private List<NewsChannel> channels = new ArrayList<>();

    public NewsAgency(String agencyName) {
        this.agencyName = agencyName;
    }

    public void addChannel(NewsChannel channel) {
        channels.add(channel);
        System.out.println("📡 " + channel.getChannelName() + " subscribed to " + agencyName);
    }

    public void removeChannel(NewsChannel channel) {
        channels.remove(channel);
        System.out.println("📡 " + channel.getChannelName() + " unsubscribed from " + agencyName);
    }

    public void publishNews(String category, String headline, String content) {
        System.out.println("\n📰 " + agencyName + " Breaking News:");
        System.out.println("   Category: " + category);
        System.out.println("   Headline: " + headline);
        System.out.println("   Content: " + content);

        broadcastNews(category, headline, content);
    }

    private void broadcastNews(String category, String headline, String content) {
        System.out.println("\n📢 Broadcasting to " + channels.size() + " channels...");
        for (NewsChannel channel : channels) {
            channel.receiveNews(category, headline, content);
        }
    }
}

// ============================================================================
// OBSERVER
// ============================================================================

/**
 * Observer Interface - News Channel
 */
interface NewsChannel {
    void receiveNews(String category, String headline, String content);

    String getChannelName();
}

/**
 * Concrete Observer 1 - TV News Channel
 */
class TVNewsChannel implements NewsChannel {
    private String channelName;

    public TVNewsChannel(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void receiveNews(String category, String headline, String content) {
        System.out.println("\n📺 " + channelName + " (TV):");
        System.out.println("   🎬 Preparing breaking news segment");
        System.out.println("   Category: " + category);
        System.out.println("   Headline: " + headline);
        System.out.println("   Status: Broadcasting in 5 minutes");
        System.out.println("   Format: Video report with graphics");
    }

    @Override
    public String getChannelName() {
        return channelName;
    }
}

/**
 * Concrete Observer 2 - Online News Portal
 */
class OnlineNewsPortal implements NewsChannel {
    private String portalName;

    public OnlineNewsPortal(String portalName) {
        this.portalName = portalName;
    }

    @Override
    public void receiveNews(String category, String headline, String content) {
        System.out.println("\n💻 " + portalName + " (Online):");
        System.out.println("   ⚡ Publishing article immediately");
        System.out.println("   URL: " + portalName.toLowerCase().replace(" ", "") +
                ".com/" + category.toLowerCase());
        System.out.println("   Headline: " + headline);
        System.out.println("   Status: ✓ Published online");
        System.out.println("   Engagement: Comments enabled, sharing active");
    }

    @Override
    public String getChannelName() {
        return portalName;
    }
}

/**
 * Concrete Observer 3 - Mobile App
 */
class MobileNewsApp implements NewsChannel {
    private String appName;

    public MobileNewsApp(String appName) {
        this.appName = appName;
    }

    @Override
    public void receiveNews(String category, String headline, String content) {
        System.out.println("\n📱 " + appName + " (Mobile App):");
        System.out.println("   🔔 Sending push notification");
        System.out.println("   Title: " + headline);
        System.out.println("   Category: " + category);
        System.out.println("   Status: ✓ Notification sent to 1M+ users");
        System.out.println("   Action: Tap to read full article");
    }

    @Override
    public String getChannelName() {
        return appName;
    }
}

/**
 * Concrete Observer 4 - Social Media Bot
 */
class SocialMediaBot implements NewsChannel {
    private String platform;

    public SocialMediaBot(String platform) {
        this.platform = platform;
    }

    @Override
    public void receiveNews(String category, String headline, String content) {
        System.out.println("\n🤖 " + platform + " Bot:");
        System.out.println("   📤 Auto-posting news");

        // Simulate different formats for different platforms
        if (platform.equals("Twitter")) {
            String tweet = "🚨 BREAKING: " + headline + " #" + category + " #News";
            System.out.println("   Tweet: " + tweet);
            System.out.println("   Status: ✓ Tweeted");
        } else if (platform.equals("Facebook")) {
            System.out.println("   Post: " + headline);
            System.out.println("   Image: Auto-generated thumbnail");
            System.out.println("   Status: ✓ Posted to timeline");
        } else if (platform.equals("Instagram")) {
            System.out.println("   Story: Breaking news graphic");
            System.out.println("   Caption: " + headline);
            System.out.println("   Status: ✓ Story published");
        }
    }

    @Override
    public String getChannelName() {
        return platform + " Bot";
    }
}

/**
 * Concrete Observer 5 - Email Newsletter
 */
class EmailNewsletter implements NewsChannel {
    private String newsletterName;
    private int subscriberCount;

    public EmailNewsletter(String newsletterName, int subscriberCount) {
        this.newsletterName = newsletterName;
        this.subscriberCount = subscriberCount;
    }

    @Override
    public void receiveNews(String category, String headline, String content) {
        System.out.println("\n📧 " + newsletterName + " (Email):");
        System.out.println("   ✉️ Preparing newsletter");
        System.out.println("   Subject: [" + category + "] " + headline);
        System.out.println("   Recipients: " + subscriberCount + " subscribers");
        System.out.println("   Status: ✓ Queued for delivery");
        System.out.println("   Delivery: Within 15 minutes");
    }

    @Override
    public String getChannelName() {
        return newsletterName;
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing news distribution system
 */
public class NewsAgencyDemo {

    public static void main(String[] args) {
        System.out.println("=== Observer Pattern Demo - News Agency ===\n");

        // Create news agency
        NewsAgency reuters = new NewsAgency("Reuters News");

        // Create news channels
        TVNewsChannel cnn = new TVNewsChannel("CNN");
        OnlineNewsPortal huffpost = new OnlineNewsPortal("HuffPost");
        MobileNewsApp newsApp = new MobileNewsApp("NewsNow");
        SocialMediaBot twitterBot = new SocialMediaBot("Twitter");
        SocialMediaBot facebookBot = new SocialMediaBot("Facebook");
        EmailNewsletter newsletter = new EmailNewsletter("Daily Digest", 50000);

        // Example 1: Subscribe channels
        System.out.println("--- Example 1: Channels Subscribe ---\n");
        reuters.addChannel(cnn);
        reuters.addChannel(huffpost);
        reuters.addChannel(newsApp);
        reuters.addChannel(twitterBot);
        reuters.addChannel(facebookBot);
        reuters.addChannel(newsletter);

        // Example 2: Publish technology news
        System.out.println("\n--- Example 2: Technology News ---");
        reuters.publishNews(
                "Technology",
                "Major Tech Company Announces Revolutionary AI",
                "A leading technology company has unveiled groundbreaking AI technology...");

        // Example 3: Publish sports news
        System.out.println("\n--- Example 3: Sports News ---");
        reuters.publishNews(
                "Sports",
                "Underdog Team Wins Championship",
                "In a stunning upset, the underdog team clinched the championship title...");

        // Example 4: Publish breaking news
        System.out.println("\n--- Example 4: Breaking Political News ---");
        reuters.publishNews(
                "Politics",
                "Historic Peace Agreement Signed",
                "World leaders gathered today to sign a historic peace agreement...");

        // Example 5: Channel unsubscribes
        System.out.println("\n--- Example 5: Channel Unsubscribes ---\n");
        reuters.removeChannel(facebookBot);

        reuters.publishNews(
                "Business",
                "Stock Market Reaches All-Time High",
                "The stock market surged to record levels today...");

        System.out.println("\n✅ Demo completed!");
    }
}
