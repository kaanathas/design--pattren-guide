package structural.decorator;

/**
 * Decorator Pattern - Text Formatting Example
 * 
 * Demonstrates how decorators can add formatting to text dynamically
 */

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Text interface
 */
interface Text {
    String getContent();
}

// ============================================================================
// CONCRETE COMPONENT
// ============================================================================

/**
 * Concrete Component - Plain Text
 */
class PlainText implements Text {
    private String content;

    public PlainText(String content) {
        this.content = content;
    }

    @Override
    public String getContent() {
        return content;
    }
}

// ============================================================================
// DECORATOR BASE CLASS
// ============================================================================

/**
 * Abstract Decorator - Base class for text decorators
 */
abstract class TextDecorator implements Text {
    protected Text text;

    public TextDecorator(Text text) {
        this.text = text;
    }

    @Override
    public abstract String getContent();
}

// ============================================================================
// CONCRETE DECORATORS
// ============================================================================

/**
 * Concrete Decorator 1 - Bold
 */
class BoldDecorator extends TextDecorator {
    public BoldDecorator(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return "<b>" + text.getContent() + "</b>";
    }
}

/**
 * Concrete Decorator 2 - Italic
 */
class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return "<i>" + text.getContent() + "</i>";
    }
}

/**
 * Concrete Decorator 3 - Underline
 */
class UnderlineDecorator extends TextDecorator {
    public UnderlineDecorator(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return "<u>" + text.getContent() + "</u>";
    }
}

/**
 * Concrete Decorator 4 - Color
 */
class ColorDecorator extends TextDecorator {
    private String color;

    public ColorDecorator(Text text, String color) {
        super(text);
        this.color = color;
    }

    @Override
    public String getContent() {
        return "<color=" + color + ">" + text.getContent() + "</color>";
    }
}

/**
 * Concrete Decorator 5 - Uppercase
 */
class UppercaseDecorator extends TextDecorator {
    public UppercaseDecorator(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return text.getContent().toUpperCase();
    }
}

/**
 * Concrete Decorator 6 - Border
 */
class BorderDecorator extends TextDecorator {
    public BorderDecorator(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        String content = text.getContent();
        int length = content.length() + 4;
        String border = "+" + "-".repeat(length - 2) + "+";

        return border + "\n| " + content + " |\n" + border;
    }
}

/**
 * Concrete Decorator 7 - Quote
 */
class QuoteDecorator extends TextDecorator {
    public QuoteDecorator(Text text) {
        super(text);
    }

    @Override
    public String getContent() {
        return "\"" + text.getContent() + "\"";
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing text formatting with decorators
 */
public class TextFormattingDemo {

    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Demo - Text Formatting ===\n");

        String originalText = "Hello, World!";

        // Example 1: Plain text
        System.out.println("--- Example 1: Plain Text ---");
        Text text1 = new PlainText(originalText);
        System.out.println("Output: " + text1.getContent());

        // Example 2: Bold text
        System.out.println("\n--- Example 2: Bold Text ---");
        Text text2 = new PlainText(originalText);
        text2 = new BoldDecorator(text2);
        System.out.println("Output: " + text2.getContent());

        // Example 3: Bold and Italic
        System.out.println("\n--- Example 3: Bold + Italic ---");
        Text text3 = new PlainText(originalText);
        text3 = new BoldDecorator(text3);
        text3 = new ItalicDecorator(text3);
        System.out.println("Output: " + text3.getContent());

        // Example 4: Bold, Italic, and Underline
        System.out.println("\n--- Example 4: Bold + Italic + Underline ---");
        Text text4 = new PlainText(originalText);
        text4 = new BoldDecorator(text4);
        text4 = new ItalicDecorator(text4);
        text4 = new UnderlineDecorator(text4);
        System.out.println("Output: " + text4.getContent());

        // Example 5: Colored text
        System.out.println("\n--- Example 5: Colored Text ---");
        Text text5 = new PlainText(originalText);
        text5 = new ColorDecorator(text5, "red");
        text5 = new BoldDecorator(text5);
        System.out.println("Output: " + text5.getContent());

        // Example 6: Uppercase with border
        System.out.println("\n--- Example 6: Uppercase with Border ---");
        Text text6 = new PlainText(originalText);
        text6 = new UppercaseDecorator(text6);
        text6 = new BorderDecorator(text6);
        System.out.println("Output:\n" + text6.getContent());

        // Example 7: Quoted text
        System.out.println("\n--- Example 7: Quoted Bold Italic ---");
        Text text7 = new PlainText("Design Patterns are awesome");
        text7 = new BoldDecorator(text7);
        text7 = new ItalicDecorator(text7);
        text7 = new QuoteDecorator(text7);
        System.out.println("Output: " + text7.getContent());

        // Example 8: Complex formatting
        System.out.println("\n--- Example 8: Complex Formatting ---");
        Text text8 = new PlainText("Important Message");
        text8 = new UppercaseDecorator(text8);
        text8 = new BoldDecorator(text8);
        text8 = new ColorDecorator(text8, "red");
        text8 = new BorderDecorator(text8);
        System.out.println("Output:\n" + text8.getContent());

        // Example 9: Step-by-step decoration
        System.out.println("\n--- Example 9: Step-by-Step Decoration ---");
        Text text9 = new PlainText("Java");
        System.out.println("Step 1 (Plain):     " + text9.getContent());

        text9 = new BoldDecorator(text9);
        System.out.println("Step 2 (Bold):      " + text9.getContent());

        text9 = new ItalicDecorator(text9);
        System.out.println("Step 3 (Italic):    " + text9.getContent());

        text9 = new ColorDecorator(text9, "blue");
        System.out.println("Step 4 (Color):     " + text9.getContent());

        text9 = new QuoteDecorator(text9);
        System.out.println("Step 5 (Quote):     " + text9.getContent());

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Each decorator wraps the previous one, creating a chain");
        System.out.println("   of transformations. The order matters - decorators are");
        System.out.println("   applied from innermost to outermost.");
    }
}
