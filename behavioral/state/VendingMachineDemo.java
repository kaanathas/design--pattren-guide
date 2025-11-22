package behavioral.state;

/**
 * State Pattern - Vending Machine Example
 * 
 * The State pattern allows an object to alter its behavior when its
 * internal state changes. The object will appear to change its class.
 * 
 * This example shows a vending machine with different states:
 * - No Coin
 * - Has Coin
 * - Dispensing
 * - Sold Out
 */

// ============================================================================
// STATE INTERFACE
// ============================================================================

/**
 * State interface
 */
interface VendingMachineState {
    void insertCoin(VendingMachine machine);

    void ejectCoin(VendingMachine machine);

    void selectProduct(VendingMachine machine);

    void dispense(VendingMachine machine);
}

// ============================================================================
// CONCRETE STATES
// ============================================================================

/**
 * No Coin State
 */
class NoCoinState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("💰 Coin inserted");
        machine.setState(machine.getHasCoinState());
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("❌ No coin to eject");
    }

    @Override
    public void selectProduct(VendingMachine machine) {
        System.out.println("❌ Insert coin first");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("❌ Insert coin and select product first");
    }
}

/**
 * Has Coin State
 */
class HasCoinState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("❌ Coin already inserted");
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("💰 Coin ejected");
        machine.setState(machine.getNoCoinState());
    }

    @Override
    public void selectProduct(VendingMachine machine) {
        System.out.println("🎯 Product selected");
        machine.setState(machine.getDispensingState());
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("❌ Select product first");
    }
}

/**
 * Dispensing State
 */
class DispensingState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("❌ Please wait, dispensing product");
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("❌ Cannot eject coin, dispensing product");
    }

    @Override
    public void selectProduct(VendingMachine machine) {
        System.out.println("❌ Already dispensing");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("📦 Dispensing product...");
        machine.releaseProduct();

        if (machine.getProductCount() > 0) {
            machine.setState(machine.getNoCoinState());
        } else {
            System.out.println("🚫 Machine is now sold out");
            machine.setState(machine.getSoldOutState());
        }
    }
}

/**
 * Sold Out State
 */
class SoldOutState implements VendingMachineState {

    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("❌ Machine is sold out");
    }

    @Override
    public void ejectCoin(VendingMachine machine) {
        System.out.println("❌ No coin inserted");
    }

    @Override
    public void selectProduct(VendingMachine machine) {
        System.out.println("❌ Machine is sold out");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("❌ Machine is sold out");
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Vending Machine - Context
 */
class VendingMachine {
    private VendingMachineState noCoinState;
    private VendingMachineState hasCoinState;
    private VendingMachineState dispensingState;
    private VendingMachineState soldOutState;

    private VendingMachineState currentState;
    private int productCount;

    public VendingMachine(int productCount) {
        this.noCoinState = new NoCoinState();
        this.hasCoinState = new HasCoinState();
        this.dispensingState = new DispensingState();
        this.soldOutState = new SoldOutState();

        this.productCount = productCount;

        if (productCount > 0) {
            currentState = noCoinState;
        } else {
            currentState = soldOutState;
        }
    }

    public void insertCoin() {
        currentState.insertCoin(this);
    }

    public void ejectCoin() {
        currentState.ejectCoin(this);
    }

    public void selectProduct() {
        currentState.selectProduct(this);
        currentState.dispense(this);
    }

    public void setState(VendingMachineState state) {
        this.currentState = state;
    }

    public void releaseProduct() {
        if (productCount > 0) {
            productCount--;
            System.out.println("✅ Product dispensed! Remaining: " + productCount);
        }
    }

    public void refill(int count) {
        productCount += count;
        System.out.println("🔄 Refilled with " + count + " products. Total: " + productCount);
        if (productCount > 0 && currentState == soldOutState) {
            currentState = noCoinState;
        }
    }

    public int getProductCount() {
        return productCount;
    }

    // Getters for states
    public VendingMachineState getNoCoinState() {
        return noCoinState;
    }

    public VendingMachineState getHasCoinState() {
        return hasCoinState;
    }

    public VendingMachineState getDispensingState() {
        return dispensingState;
    }

    public VendingMachineState getSoldOutState() {
        return soldOutState;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class VendingMachineDemo {

    public static void main(String[] args) {
        System.out.println("=== State Pattern Demo - Vending Machine ===\n");

        // Create vending machine with 3 products
        VendingMachine machine = new VendingMachine(3);

        // Example 1: Normal purchase
        System.out.println("--- Example 1: Normal Purchase ---\n");
        machine.insertCoin();
        machine.selectProduct();

        // Example 2: Try to insert coin twice
        System.out.println("\n--- Example 2: Insert Coin Twice ---\n");
        machine.insertCoin();
        machine.insertCoin();
        machine.selectProduct();

        // Example 3: Eject coin
        System.out.println("\n--- Example 3: Eject Coin ---\n");
        machine.insertCoin();
        machine.ejectCoin();

        // Example 4: Try to select without coin
        System.out.println("\n--- Example 4: Select Without Coin ---\n");
        machine.selectProduct();

        // Example 5: Buy remaining product
        System.out.println("\n--- Example 5: Buy Last Product ---\n");
        machine.insertCoin();
        machine.selectProduct();

        // Example 6: Try to buy when sold out
        System.out.println("\n--- Example 6: Sold Out State ---\n");
        machine.insertCoin();
        machine.selectProduct();

        // Example 7: Refill machine
        System.out.println("\n--- Example 7: Refill Machine ---\n");
        machine.refill(5);
        machine.insertCoin();
        machine.selectProduct();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The State pattern allows the vending machine to change");
        System.out.println("   its behavior based on its current state (NoCoin, HasCoin,");
        System.out.println("   Dispensing, SoldOut). Each state handles operations");
        System.out.println("   differently, eliminating complex conditional logic!");
    }
}
