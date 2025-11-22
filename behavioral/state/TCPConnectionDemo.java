package behavioral.state;

/**
 * State Pattern - TCP Connection Example
 * 
 * Demonstrates state pattern for network connection management
 * with states: Closed, Listen, Established
 */

// ============================================================================
// STATE INTERFACE
// ============================================================================

/**
 * Connection State interface
 */
interface ConnectionState {
    void open(TCPConnection connection);

    void close(TCPConnection connection);

    void acknowledge(TCPConnection connection);

    void send(TCPConnection connection, String data);

    void receive(TCPConnection connection);
}

// ============================================================================
// CONCRETE STATES
// ============================================================================

/**
 * Closed State
 */
class ClosedState implements ConnectionState {

    @Override
    public void open(TCPConnection connection) {
        System.out.println("🔌 Opening connection...");
        connection.setState(new ListenState());
    }

    @Override
    public void close(TCPConnection connection) {
        System.out.println("❌ Connection already closed");
    }

    @Override
    public void acknowledge(TCPConnection connection) {
        System.out.println("❌ Cannot acknowledge - connection is closed");
    }

    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("❌ Cannot send data - connection is closed");
    }

    @Override
    public void receive(TCPConnection connection) {
        System.out.println("❌ Cannot receive data - connection is closed");
    }
}

/**
 * Listen State
 */
class ListenState implements ConnectionState {

    @Override
    public void open(TCPConnection connection) {
        System.out.println("❌ Connection is already opening");
    }

    @Override
    public void close(TCPConnection connection) {
        System.out.println("🔌 Closing connection...");
        connection.setState(new ClosedState());
    }

    @Override
    public void acknowledge(TCPConnection connection) {
        System.out.println("✅ Connection acknowledged - establishing...");
        connection.setState(new EstablishedState());
    }

    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("❌ Cannot send data - connection not established");
    }

    @Override
    public void receive(TCPConnection connection) {
        System.out.println("❌ Cannot receive data - connection not established");
    }
}

/**
 * Established State
 */
class EstablishedState implements ConnectionState {

    @Override
    public void open(TCPConnection connection) {
        System.out.println("❌ Connection already established");
    }

    @Override
    public void close(TCPConnection connection) {
        System.out.println("🔌 Closing established connection...");
        connection.closeConnection();
        connection.setState(new ClosedState());
    }

    @Override
    public void acknowledge(TCPConnection connection) {
        System.out.println("❌ Connection already established");
    }

    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("📤 Sending data: " + data);
        connection.transmitData(data);
    }

    @Override
    public void receive(TCPConnection connection) {
        System.out.println("📥 Receiving data...");
        connection.receiveData();
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * TCP Connection - Context
 */
class TCPConnection {
    private ConnectionState state;
    private String remoteAddress;
    private int port;

    public TCPConnection(String remoteAddress, int port) {
        this.remoteAddress = remoteAddress;
        this.port = port;
        this.state = new ClosedState();
        System.out.println("🌐 TCP Connection created to " + remoteAddress + ":" + port);
    }

    public void open() {
        state.open(this);
    }

    public void close() {
        state.close(this);
    }

    public void acknowledge() {
        state.acknowledge(this);
    }

    public void send(String data) {
        state.send(this, data);
    }

    public void receive() {
        state.receive(this);
    }

    public void setState(ConnectionState state) {
        this.state = state;
        System.out.println("   State: " + state.getClass().getSimpleName());
    }

    public void transmitData(String data) {
        System.out.println("   ✅ Data transmitted successfully");
    }

    public void receiveData() {
        System.out.println("   ✅ Data received successfully");
    }

    public void closeConnection() {
        System.out.println("   ✅ Connection closed");
    }

    public void printStatus() {
        System.out.println("\n📊 Connection Status:");
        System.out.println("   Remote: " + remoteAddress + ":" + port);
        System.out.println("   State: " + state.getClass().getSimpleName());
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class TCPConnectionDemo {

    public static void main(String[] args) {
        System.out.println("=== State Pattern Demo - TCP Connection ===\n");

        // Example 1: Normal connection lifecycle
        System.out.println("--- Example 1: Normal Connection Lifecycle ---\n");

        TCPConnection conn1 = new TCPConnection("192.168.1.100", 8080);
        conn1.open();
        conn1.acknowledge();
        conn1.send("Hello, Server!");
        conn1.receive();
        conn1.close();
        conn1.printStatus();

        // Example 2: Try to send before establishing
        System.out.println("\n--- Example 2: Send Before Establishing ---\n");

        TCPConnection conn2 = new TCPConnection("192.168.1.101", 9000);
        conn2.send("Premature data"); // Not allowed
        conn2.open();
        conn2.send("Still not established"); // Not allowed
        conn2.acknowledge();
        conn2.send("Now it works!"); // Allowed

        // Example 3: Invalid operations
        System.out.println("\n--- Example 3: Invalid Operations ---\n");

        TCPConnection conn3 = new TCPConnection("192.168.1.102", 3000);
        conn3.close(); // Already closed
        conn3.open();
        conn3.open(); // Already opening
        conn3.acknowledge();
        conn3.acknowledge(); // Already established
        conn3.open(); // Already established

        // Example 4: Multiple data transfers
        System.out.println("\n--- Example 4: Multiple Data Transfers ---\n");

        TCPConnection conn4 = new TCPConnection("192.168.1.103", 5000);
        conn4.open();
        conn4.acknowledge();

        System.out.println("\n📡 Transferring data...");
        conn4.send("Packet 1");
        conn4.send("Packet 2");
        conn4.receive();
        conn4.send("Packet 3");
        conn4.receive();

        conn4.close();
        conn4.printStatus();

        // Example 5: Connection refused scenario
        System.out.println("\n--- Example 5: Connection Refused ---\n");

        TCPConnection conn5 = new TCPConnection("192.168.1.104", 7000);
        conn5.open();
        // Simulate connection refused (close before acknowledge)
        conn5.close();
        conn5.send("This won't work"); // Connection closed
        conn5.printStatus();

        // Example 6: Complete session
        System.out.println("\n--- Example 6: Complete Session ---\n");

        TCPConnection conn6 = new TCPConnection("api.example.com", 443);

        System.out.println("\n🔌 Step 1: Open connection");
        conn6.open();
        conn6.printStatus();

        System.out.println("\n🔌 Step 2: Establish connection");
        conn6.acknowledge();
        conn6.printStatus();

        System.out.println("\n🔌 Step 3: Exchange data");
        conn6.send("GET /api/data HTTP/1.1");
        conn6.receive();
        conn6.printStatus();

        System.out.println("\n🔌 Step 4: Close connection");
        conn6.close();
        conn6.printStatus();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The State pattern manages TCP connection states");
        System.out.println("   (Closed, Listen, Established). Each state defines");
        System.out.println("   valid operations, ensuring proper connection");
        System.out.println("   lifecycle and preventing invalid operations!");
    }
}
