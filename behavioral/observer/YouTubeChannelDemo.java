package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - YouTube Channel Example
 * 
 * Demonstrates subscriber notification system
 */

// ============================================================================
// SUBJECT
// ============================================================================

/**
 * YouTube Channel - Subject that subscribers observe
 */
class YouTubeChannel {
    private String channelName;
    private List<Subscriber> subscribers = new ArrayList<>();
    private String latestVideo;
    private int videoCount = 0;

    public YouTubeChannel(String channelName) {
        this.channelName = channelName;
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println("🔔 " + subscriber.getName() + " subscribed to " + channelName);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println("🔕 " + subscriber.getName() + " unsubscribed from " + channelName);
    }

    public void uploadVideo(String videoTitle) {
        videoCount++;
        this.latestVideo = videoTitle;

        System.out.println("\n📹 " + channelName + " uploaded new video:");
        System.out.println("   Title: \"" + videoTitle + "\"");
        System.out.println("   Video #" + videoCount);

        notifySubscribers();
    }

    public void goLive(String streamTitle) {
        System.out.println("\n🔴 " + channelName + " is now LIVE:");
        System.out.println("   Stream: \"" + streamTitle + "\"");

        notifySubscribersLive(streamTitle);
    }

    private void notifySubscribers() {
        System.out.println("\n📢 Notifying " + subscribers.size() + " subscribers...");
        for (Subscriber subscriber : subscribers) {
            subscriber.notifyNewVideo(channelName, latestVideo);
        }
    }

    private void notifySubscribersLive(String streamTitle) {
        System.out.println("\n📢 Notifying " + subscribers.size() + " subscribers about live stream...");
        for (Subscriber subscriber : subscribers) {
            subscriber.notifyLiveStream(channelName, streamTitle);
        }
    }

    public String getChannelName() {
        return channelName;
    }
}

// ============================================================================
// OBSERVER
// ============================================================================

/**
 * Observer Interface - Subscriber
 */
interface Subscriber {
    void notifyNewVideo(String channelName, String videoTitle);

    void notifyLiveStream(String channelName, String streamTitle);

    String getName();
}

/**
 * Concrete Observer 1 - Regular Viewer
 */
class RegularViewer implements Subscriber {
    private String name;

    public RegularViewer(String name) {
        this.name = name;
    }

    @Override
    public void notifyNewVideo(String channelName, String videoTitle) {
        System.out.println("\n👤 " + name + " received notification:");
        System.out.println("   New video from " + channelName);
        System.out.println("   \"" + videoTitle + "\"");
        System.out.println("   📱 Added to Watch Later");
    }

    @Override
    public void notifyLiveStream(String channelName, String streamTitle) {
        System.out.println("\n👤 " + name + " received live notification:");
        System.out.println("   " + channelName + " is live!");
        System.out.println("   \"" + streamTitle + "\"");
        System.out.println("   🎬 Will watch if available");
    }

    @Override
    public String getName() {
        return name;
    }
}

/**
 * Concrete Observer 2 - Premium Subscriber
 */
class PremiumSubscriber implements Subscriber {
    private String name;

    public PremiumSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void notifyNewVideo(String channelName, String videoTitle) {
        System.out.println("\n⭐ Premium " + name + " received notification:");
        System.out.println("   New video from " + channelName);
        System.out.println("   \"" + videoTitle + "\"");
        System.out.println("   🎯 Watching NOW (ad-free)");
        System.out.println("   💬 Ready to comment first!");
    }

    @Override
    public void notifyLiveStream(String channelName, String streamTitle) {
        System.out.println("\n⭐ Premium " + name + " received live notification:");
        System.out.println("   " + channelName + " is live!");
        System.out.println("   \"" + streamTitle + "\"");
        System.out.println("   🔴 Joining stream immediately!");
        System.out.println("   💎 Premium chat enabled");
    }

    @Override
    public String getName() {
        return name + " (Premium)";
    }
}

/**
 * Concrete Observer 3 - Channel Member
 */
class ChannelMember implements Subscriber {
    private String name;
    private String badgeLevel;

    public ChannelMember(String name, String badgeLevel) {
        this.name = name;
        this.badgeLevel = badgeLevel;
    }

    @Override
    public void notifyNewVideo(String channelName, String videoTitle) {
        System.out.println("\n🏅 Member " + name + " [" + badgeLevel + "] received notification:");
        System.out.println("   New video from " + channelName);
        System.out.println("   \"" + videoTitle + "\"");
        System.out.println("   ⚡ Early access available!");
        System.out.println("   💬 Member-only comments unlocked");
    }

    @Override
    public void notifyLiveStream(String channelName, String streamTitle) {
        System.out.println("\n🏅 Member " + name + " [" + badgeLevel + "] received live notification:");
        System.out.println("   " + channelName + " is live!");
        System.out.println("   \"" + streamTitle + "\"");
        System.out.println("   🎁 Member perks active");
        System.out.println("   👑 Priority chat access");
    }

    @Override
    public String getName() {
        return name + " (Member)";
    }
}

/**
 * Concrete Observer 4 - Notification Bot
 */
class NotificationBot implements Subscriber {
    private String platform;

    public NotificationBot(String platform) {
        this.platform = platform;
    }

    @Override
    public void notifyNewVideo(String channelName, String videoTitle) {
        System.out.println("\n🤖 " + platform + " Bot:");
        System.out.println("   📤 Cross-posting to " + platform);
        System.out.println("   Message: New video from " + channelName);
        System.out.println("   Link: youtube.com/watch?v=...");
        System.out.println("   ✓ Posted successfully");
    }

    @Override
    public void notifyLiveStream(String channelName, String streamTitle) {
        System.out.println("\n🤖 " + platform + " Bot:");
        System.out.println("   🔴 URGENT: Live stream alert!");
        System.out.println("   📤 Broadcasting to " + platform);
        System.out.println("   Message: " + channelName + " is LIVE NOW!");
        System.out.println("   ✓ Alert sent to all followers");
    }

    @Override
    public String getName() {
        return platform + " Bot";
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing YouTube notification system
 */
public class YouTubeChannelDemo {

    public static void main(String[] args) {
        System.out.println("=== Observer Pattern Demo - YouTube Channel ===\n");

        // Create channel
        YouTubeChannel techChannel = new YouTubeChannel("TechMaster Pro");

        // Create subscribers
        RegularViewer viewer1 = new RegularViewer("John");
        PremiumSubscriber premium1 = new PremiumSubscriber("Sarah");
        ChannelMember member1 = new ChannelMember("Mike", "Gold");
        NotificationBot twitterBot = new NotificationBot("Twitter");
        NotificationBot discordBot = new NotificationBot("Discord");

        // Example 1: Subscribe users
        System.out.println("--- Example 1: Users Subscribe ---\n");
        techChannel.subscribe(viewer1);
        techChannel.subscribe(premium1);
        techChannel.subscribe(member1);
        techChannel.subscribe(twitterBot);
        techChannel.subscribe(discordBot);

        // Example 2: Upload new video
        System.out.println("\n--- Example 2: New Video Upload ---");
        techChannel.uploadVideo("10 Amazing Coding Tips for Beginners");

        // Example 3: Go live
        System.out.println("\n--- Example 3: Live Stream ---");
        techChannel.goLive("Building a Real-time Chat App - Live Coding");

        // Example 4: Another video
        System.out.println("\n--- Example 4: Another Video ---");
        techChannel.uploadVideo("Design Patterns Explained in 15 Minutes");

        // Example 5: User unsubscribes
        System.out.println("\n--- Example 5: User Unsubscribes ---\n");
        techChannel.unsubscribe(viewer1);

        techChannel.uploadVideo("Advanced Java Tutorial - Part 1");

        // Example 6: Multiple channels
        System.out.println("\n--- Example 6: Multiple Channels ---\n");
        YouTubeChannel gamingChannel = new YouTubeChannel("Epic Gaming");
        gamingChannel.subscribe(premium1);
        gamingChannel.subscribe(member1);

        gamingChannel.uploadVideo("Top 10 Games of 2024");

        System.out.println("\n✅ Demo completed!");
    }
}
