package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - Stock Market Example
 * 
 * Demonstrates real-time stock price updates to multiple investors
 */

// ============================================================================
// SUBJECT
// ============================================================================

/**
 * Stock - Subject that investors observe
 */
class Stock {
    private String symbol;
    private double price;
    private List<Investor> investors = new ArrayList<>();

    public Stock(String symbol, double initialPrice) {
        this.symbol = symbol;
        this.price = initialPrice;
    }

    public void addInvestor(Investor investor) {
        investors.add(investor);
        System.out.println("✓ " + investor.getName() + " is now watching " + symbol);
    }

    public void removeInvestor(Investor investor) {
        investors.remove(investor);
        System.out.println("✗ " + investor.getName() + " stopped watching " + symbol);
    }

    public void setPrice(double newPrice) {
        double oldPrice = this.price;
        this.price = newPrice;
        double change = newPrice - oldPrice;
        double changePercent = (change / oldPrice) * 100;

        System.out.println("\n📈 " + symbol + " Price Update:");
        System.out.println("   Old: $" + String.format("%.2f", oldPrice));
        System.out.println("   New: $" + String.format("%.2f", newPrice));
        System.out.println("   Change: " + (change >= 0 ? "+" : "") +
                String.format("%.2f", change) +
                " (" + (change >= 0 ? "+" : "") +
                String.format("%.2f", changePercent) + "%)");

        notifyInvestors(oldPrice, newPrice);
    }

    private void notifyInvestors(double oldPrice, double newPrice) {
        System.out.println("\n📢 Notifying " + investors.size() + " investors...");
        for (Investor investor : investors) {
            investor.update(symbol, oldPrice, newPrice);
        }
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }
}

// ============================================================================
// OBSERVER
// ============================================================================

/**
 * Observer Interface - Investor
 */
interface Investor {
    void update(String symbol, double oldPrice, double newPrice);

    String getName();
}

/**
 * Concrete Observer 1 - Day Trader
 */
class DayTrader implements Investor {
    private String name;

    public DayTrader(String name) {
        this.name = name;
    }

    @Override
    public void update(String symbol, double oldPrice, double newPrice) {
        double change = newPrice - oldPrice;
        double changePercent = (change / oldPrice) * 100;

        System.out.println("\n💼 Day Trader " + name + ":");

        if (Math.abs(changePercent) > 2.0) {
            if (change > 0) {
                System.out.println("   🚀 OPPORTUNITY! " + symbol + " up " +
                        String.format("%.2f", changePercent) + "%");
                System.out.println("   Action: Consider taking profits");
            } else {
                System.out.println("   📉 ALERT! " + symbol + " down " +
                        String.format("%.2f", Math.abs(changePercent)) + "%");
                System.out.println("   Action: Consider buying the dip");
            }
        } else {
            System.out.println("   ⏸️ Minor change, holding position");
        }
    }

    @Override
    public String getName() {
        return "Day Trader " + name;
    }
}

/**
 * Concrete Observer 2 - Long-term Investor
 */
class LongTermInvestor implements Investor {
    private String name;

    public LongTermInvestor(String name) {
        this.name = name;
    }

    @Override
    public void update(String symbol, double oldPrice, double newPrice) {
        double change = newPrice - oldPrice;
        double changePercent = (change / oldPrice) * 100;

        System.out.println("\n📊 Long-term Investor " + name + ":");

        if (changePercent < -10) {
            System.out.println("   💰 BUYING OPPORTUNITY! " + symbol + " down " +
                    String.format("%.2f", Math.abs(changePercent)) + "%");
            System.out.println("   Action: Accumulating more shares");
        } else if (changePercent > 20) {
            System.out.println("   💎 Great returns! " + symbol + " up " +
                    String.format("%.2f", changePercent) + "%");
            System.out.println("   Action: Holding for long-term growth");
        } else {
            System.out.println("   📈 Monitoring position, staying invested");
        }
    }

    @Override
    public String getName() {
        return "Long-term Investor " + name;
    }
}

/**
 * Concrete Observer 3 - Trading Bot
 */
class TradingBot implements Investor {
    private String name;
    private double buyThreshold = -1.5; // Buy if drops 1.5%
    private double sellThreshold = 2.0; // Sell if rises 2%

    public TradingBot(String name) {
        this.name = name;
    }

    @Override
    public void update(String symbol, double oldPrice, double newPrice) {
        double changePercent = ((newPrice - oldPrice) / oldPrice) * 100;

        System.out.println("\n🤖 Trading Bot " + name + ":");
        System.out.println("   Analyzing " + symbol + "...");

        if (changePercent <= buyThreshold) {
            System.out.println("   ⚡ AUTO-BUY triggered at $" +
                    String.format("%.2f", newPrice));
            System.out.println("   Reason: Price dropped " +
                    String.format("%.2f", Math.abs(changePercent)) + "%");
        } else if (changePercent >= sellThreshold) {
            System.out.println("   ⚡ AUTO-SELL triggered at $" +
                    String.format("%.2f", newPrice));
            System.out.println("   Reason: Price rose " +
                    String.format("%.2f", changePercent) + "%");
        } else {
            System.out.println("   ⏳ No action - thresholds not met");
        }
    }

    @Override
    public String getName() {
        return "Trading Bot " + name;
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing stock market observer pattern
 */
public class StockMarketDemo {

    public static void main(String[] args) {
        System.out.println("=== Observer Pattern Demo - Stock Market ===\n");

        // Create stocks
        Stock apple = new Stock("AAPL", 150.00);
        Stock tesla = new Stock("TSLA", 250.00);

        // Create investors
        DayTrader trader1 = new DayTrader("Alice");
        LongTermInvestor investor1 = new LongTermInvestor("Bob");
        TradingBot bot1 = new TradingBot("Alpha-1");

        // Example 1: Subscribe to Apple stock
        System.out.println("--- Example 1: Investors Watch AAPL ---\n");
        apple.addInvestor(trader1);
        apple.addInvestor(investor1);
        apple.addInvestor(bot1);

        // Example 2: Small price increase
        System.out.println("\n--- Example 2: AAPL Small Gain ---");
        apple.setPrice(151.50);

        // Example 3: Significant price increase
        System.out.println("\n--- Example 3: AAPL Significant Gain ---");
        apple.setPrice(156.00);

        // Example 4: Price drop
        System.out.println("\n--- Example 4: AAPL Price Drop ---");
        apple.setPrice(152.00);

        // Example 5: Multiple stocks
        System.out.println("\n--- Example 5: Watching TSLA ---\n");
        DayTrader trader2 = new DayTrader("Charlie");
        tesla.addInvestor(trader2);
        tesla.addInvestor(bot1); // Bot watches multiple stocks

        tesla.setPrice(265.00);

        // Example 6: Unsubscribe
        System.out.println("\n--- Example 6: Investor Stops Watching ---\n");
        apple.removeInvestor(trader1);
        apple.setPrice(155.00);

        System.out.println("\n✅ Demo completed!");
    }
}
