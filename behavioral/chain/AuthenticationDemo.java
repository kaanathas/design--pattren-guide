package behavioral.chain;

/**
 * Chain of Responsibility Pattern - Authentication Example
 * 
 * Demonstrates chain of responsibility for authentication system
 * with multiple authentication strategies.
 */

// ============================================================================
// REQUEST
// ============================================================================

/**
 * Authentication Request
 */
class AuthRequest {
    private String username;
    private String password;
    private String token;
    private String apiKey;

    public AuthRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public AuthRequest setToken(String token) {
        this.token = token;
        return this;
    }

    public AuthRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getToken() {
        return token;
    }

    public String getApiKey() {
        return apiKey;
    }
}

// ============================================================================
// HANDLER
// ============================================================================

/**
 * Abstract Authentication Handler
 */
abstract class AuthHandler {
    protected AuthHandler nextHandler;
    protected String handlerName;

    public AuthHandler(String handlerName) {
        this.handlerName = handlerName;
    }

    public void setNext(AuthHandler handler) {
        this.nextHandler = handler;
    }

    public boolean authenticate(AuthRequest request) {
        System.out.println("\n🔐 " + handlerName + " attempting authentication...");

        if (canHandle(request)) {
            boolean result = doAuthenticate(request);
            if (result) {
                System.out.println("   ✅ Authentication successful via " + handlerName);
                return true;
            } else {
                System.out.println("   ❌ Authentication failed via " + handlerName);
            }
        } else {
            System.out.println("   ⏭️  Cannot handle this request, passing to next handler");
        }

        if (nextHandler != null) {
            return nextHandler.authenticate(request);
        }

        System.out.println("   ❌ No authentication method succeeded");
        return false;
    }

    protected abstract boolean canHandle(AuthRequest request);

    protected abstract boolean doAuthenticate(AuthRequest request);
}

// ============================================================================
// CONCRETE HANDLERS
// ============================================================================

/**
 * Username/Password Authentication
 */
class BasicAuthHandler extends AuthHandler {

    public BasicAuthHandler() {
        super("Basic Authentication");
    }

    @Override
    protected boolean canHandle(AuthRequest request) {
        return request.getUsername() != null && request.getPassword() != null;
    }

    @Override
    protected boolean doAuthenticate(AuthRequest request) {
        System.out.println("   Validating username: " + request.getUsername());
        System.out.println("   Checking password...");

        // Simulate authentication
        boolean valid = request.getUsername().equals("admin") &&
                request.getPassword().equals("admin123");

        if (valid) {
            System.out.println("   User authenticated: " + request.getUsername());
        }

        return valid;
    }
}

/**
 * OAuth Token Authentication
 */
class OAuthHandler extends AuthHandler {

    public OAuthHandler() {
        super("OAuth Authentication");
    }

    @Override
    protected boolean canHandle(AuthRequest request) {
        return request.getToken() != null;
    }

    @Override
    protected boolean doAuthenticate(AuthRequest request) {
        System.out.println("   Validating OAuth token: " +
                request.getToken().substring(0, 10) + "...");

        // Simulate token validation
        boolean valid = request.getToken().startsWith("oauth_");

        if (valid) {
            System.out.println("   Token validated successfully");
        }

        return valid;
    }
}

/**
 * API Key Authentication
 */
class APIKeyHandler extends AuthHandler {

    public APIKeyHandler() {
        super("API Key Authentication");
    }

    @Override
    protected boolean canHandle(AuthRequest request) {
        return request.getApiKey() != null;
    }

    @Override
    protected boolean doAuthenticate(AuthRequest request) {
        System.out.println("   Validating API key: " +
                request.getApiKey().substring(0, 8) + "...");

        // Simulate API key validation
        boolean valid = request.getApiKey().startsWith("sk_");

        if (valid) {
            System.out.println("   API key validated successfully");
        }

        return valid;
    }
}

/**
 * Guest/Anonymous Access
 */
class GuestHandler extends AuthHandler {

    public GuestHandler() {
        super("Guest Access");
    }

    @Override
    protected boolean canHandle(AuthRequest request) {
        return true; // Always can handle as fallback
    }

    @Override
    protected boolean doAuthenticate(AuthRequest request) {
        System.out.println("   Granting limited guest access");
        System.out.println("   Note: Some features may be restricted");
        return true;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class AuthenticationDemo {

    public static void main(String[] args) {
        System.out.println("=== Chain of Responsibility Pattern Demo - Authentication ===\n");

        // Build authentication chain
        AuthHandler basicAuth = new BasicAuthHandler();
        AuthHandler oauthAuth = new OAuthHandler();
        AuthHandler apiKeyAuth = new APIKeyHandler();
        AuthHandler guestAuth = new GuestHandler();

        basicAuth.setNext(oauthAuth);
        oauthAuth.setNext(apiKeyAuth);
        apiKeyAuth.setNext(guestAuth);

        System.out.println("🔗 Authentication Chain:");
        System.out.println("   Basic Auth → OAuth → API Key → Guest Access\n");
        System.out.println("─".repeat(70));

        // Example 1: Basic authentication
        System.out.println("\n--- Example 1: Basic Username/Password ---");
        AuthRequest req1 = new AuthRequest("admin", "admin123");
        basicAuth.authenticate(req1);

        // Example 2: OAuth token
        System.out.println("\n--- Example 2: OAuth Token ---");
        AuthRequest req2 = new AuthRequest(null, null)
                .setToken("oauth_abc123xyz789");
        basicAuth.authenticate(req2);

        // Example 3: API Key
        System.out.println("\n--- Example 3: API Key ---");
        AuthRequest req3 = new AuthRequest(null, null)
                .setApiKey("sk_live_1234567890abcdef");
        basicAuth.authenticate(req3);

        // Example 4: Failed basic auth, fallback to guest
        System.out.println("\n--- Example 4: Failed Auth → Guest Access ---");
        AuthRequest req4 = new AuthRequest("user", "wrongpassword");
        basicAuth.authenticate(req4);

        // Example 5: No credentials, guest access
        System.out.println("\n--- Example 5: No Credentials → Guest Access ---");
        AuthRequest req5 = new AuthRequest(null, null);
        basicAuth.authenticate(req5);

        // Example 6: Multiple auth methods (first wins)
        System.out.println("\n--- Example 6: Multiple Methods (First Wins) ---");
        AuthRequest req6 = new AuthRequest("admin", "admin123")
                .setToken("oauth_valid_token")
                .setApiKey("sk_live_key");
        System.out.println("Request has: username/password, OAuth token, and API key");
        basicAuth.authenticate(req6);

        // Example 7: Invalid OAuth, fallback to API key
        System.out.println("\n--- Example 7: Invalid OAuth → API Key ---");
        AuthRequest req7 = new AuthRequest(null, null)
                .setToken("invalid_token")
                .setApiKey("sk_live_valid_key");
        basicAuth.authenticate(req7);

        System.out.println("\n─".repeat(70));
        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Chain of Responsibility pattern allows multiple");
        System.out.println("   authentication strategies to be tried in sequence");
        System.out.println("   (Basic → OAuth → API Key → Guest). The first successful");
        System.out.println("   authentication method is used, with graceful fallback!");
    }
}
