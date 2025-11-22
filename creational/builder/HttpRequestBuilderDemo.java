package creational.builder;

/**
 * Builder Pattern - HTTP Request Builder Example
 * 
 * Demonstrates building complex HTTP requests with fluent API
 */

import java.util.HashMap;
import java.util.Map;

// ============================================================================
// PRODUCT
// ============================================================================

class HttpRequest {
    private String method;
    private String url;
    private Map<String, String> headers;
    private Map<String, String> queryParams;
    private String body;
    private int timeout;
    private boolean followRedirects;
    private String authToken;

    private HttpRequest(HttpRequestBuilder builder) {
        this.method = builder.method;
        this.url = builder.url;
        this.headers = builder.headers;
        this.queryParams = builder.queryParams;
        this.body = builder.body;
        this.timeout = builder.timeout;
        this.followRedirects = builder.followRedirects;
        this.authToken = builder.authToken;
    }

    public void execute() {
        System.out.println("🌐 Executing HTTP Request:");
        System.out.println("   Method: " + method);
        System.out.println("   URL: " + url + buildQueryString());

        if (!headers.isEmpty()) {
            System.out.println("   Headers:");
            headers.forEach((key, value) -> System.out.println("     " + key + ": " + value));
        }

        if (authToken != null) {
            System.out.println("   Authorization: Bearer " + authToken);
        }

        if (body != null) {
            System.out.println("   Body: " + body);
        }

        System.out.println("   Timeout: " + timeout + "ms");
        System.out.println("   Follow Redirects: " + followRedirects);
        System.out.println("   ✓ Request sent successfully!");
    }

    private String buildQueryString() {
        if (queryParams.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder("?");
        queryParams.forEach((key, value) -> sb.append(key).append("=").append(value).append("&"));

        // Remove trailing &
        return sb.substring(0, sb.length() - 1);
    }

    // ============================================================================
    // BUILDER
    // ============================================================================

    public static class HttpRequestBuilder {
        // Required
        private final String method;
        private final String url;

        // Optional
        private Map<String, String> headers = new HashMap<>();
        private Map<String, String> queryParams = new HashMap<>();
        private String body;
        private int timeout = 30000; // Default 30 seconds
        private boolean followRedirects = true;
        private String authToken;

        public HttpRequestBuilder(String method, String url) {
            this.method = method;
            this.url = url;
        }

        public HttpRequestBuilder addHeader(String key, String value) {
            this.headers.put(key, value);
            return this;
        }

        public HttpRequestBuilder addQueryParam(String key, String value) {
            this.queryParams.put(key, value);
            return this;
        }

        public HttpRequestBuilder setBody(String body) {
            this.body = body;
            return this;
        }

        public HttpRequestBuilder setTimeout(int timeout) {
            this.timeout = timeout;
            return this;
        }

        public HttpRequestBuilder setFollowRedirects(boolean followRedirects) {
            this.followRedirects = followRedirects;
            return this;
        }

        public HttpRequestBuilder setAuthToken(String token) {
            this.authToken = token;
            return this;
        }

        public HttpRequest build() {
            return new HttpRequest(this);
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class HttpRequestBuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Builder Pattern Demo - HTTP Request Builder ===\n");

        // Example 1: Simple GET request
        System.out.println("--- Example 1: Simple GET Request ---");
        HttpRequest getRequest = new HttpRequest.HttpRequestBuilder(
                "GET",
                "https://api.example.com/users").build();
        getRequest.execute();

        // Example 2: GET with query parameters
        System.out.println("\n--- Example 2: GET with Query Parameters ---");
        HttpRequest searchRequest = new HttpRequest.HttpRequestBuilder(
                "GET",
                "https://api.example.com/search")
                .addQueryParam("q", "design patterns")
                .addQueryParam("limit", "10")
                .addQueryParam("offset", "0")
                .build();
        searchRequest.execute();

        // Example 3: POST with JSON body
        System.out.println("\n--- Example 3: POST with JSON Body ---");
        HttpRequest postRequest = new HttpRequest.HttpRequestBuilder(
                "POST",
                "https://api.example.com/users")
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .setBody("{\"name\":\"John Doe\",\"email\":\"john@example.com\"}")
                .build();
        postRequest.execute();

        // Example 4: Authenticated request
        System.out.println("\n--- Example 4: Authenticated Request ---");
        HttpRequest authRequest = new HttpRequest.HttpRequestBuilder(
                "GET",
                "https://api.example.com/profile")
                .setAuthToken("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
                .addHeader("Accept", "application/json")
                .build();
        authRequest.execute();

        // Example 5: PUT request with custom timeout
        System.out.println("\n--- Example 5: PUT with Custom Timeout ---");
        HttpRequest putRequest = new HttpRequest.HttpRequestBuilder(
                "PUT",
                "https://api.example.com/users/123")
                .addHeader("Content-Type", "application/json")
                .setBody("{\"name\":\"Jane Doe\",\"email\":\"jane@example.com\"}")
                .setTimeout(60000) // 60 seconds
                .setFollowRedirects(false)
                .build();
        putRequest.execute();

        // Example 6: DELETE request
        System.out.println("\n--- Example 6: DELETE Request ---");
        HttpRequest deleteRequest = new HttpRequest.HttpRequestBuilder(
                "DELETE",
                "https://api.example.com/users/123")
                .setAuthToken("abc123token")
                .addHeader("Accept", "application/json")
                .build();
        deleteRequest.execute();

        // Example 7: Complex API call
        System.out.println("\n--- Example 7: Complex API Call ---");
        HttpRequest complexRequest = new HttpRequest.HttpRequestBuilder(
                "POST",
                "https://api.example.com/analytics/events")
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .addHeader("X-API-Version", "v2")
                .addHeader("X-Request-ID", "req-12345")
                .addQueryParam("timestamp", "1234567890")
                .addQueryParam("source", "web")
                .setAuthToken("bearer-token-xyz")
                .setBody("{\"event\":\"page_view\",\"data\":{\"page\":\"/home\"}}")
                .setTimeout(45000)
                .setFollowRedirects(true)
                .build();
        complexRequest.execute();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Builder pattern with fluent API (method chaining)");
        System.out.println("   makes code highly readable and self-documenting.");
        System.out.println("   Perfect for objects with many optional parameters!");
    }
}
