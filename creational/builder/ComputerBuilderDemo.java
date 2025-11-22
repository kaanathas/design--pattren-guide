package creational.builder;

/**
 * Builder Pattern - Computer Builder Example
 * 
 * The Builder pattern separates the construction of a complex object from its
 * representation, allowing the same construction process to create different
 * representations.
 * 
 * Key Components:
 * 1. Product - the complex object being built
 * 2. Builder - abstract interface for creating parts of Product
 * 3. ConcreteBuilder - implements Builder and constructs/assembles parts
 * 4. Director (optional) - constructs object using Builder interface
 */

// ============================================================================
// PRODUCT
// ============================================================================

/**
 * Product - Computer
 */
class Computer {
    // Required parameters
    private String cpu;
    private String ram;
    private String storage;

    // Optional parameters
    private String gpu;
    private String motherboard;
    private String powerSupply;
    private String coolingSystem;
    private boolean hasWifi;
    private boolean hasBluetooth;
    private String caseType;

    private Computer(ComputerBuilder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.motherboard = builder.motherboard;
        this.powerSupply = builder.powerSupply;
        this.coolingSystem = builder.coolingSystem;
        this.hasWifi = builder.hasWifi;
        this.hasBluetooth = builder.hasBluetooth;
        this.caseType = builder.caseType;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("🖥️  Computer Specifications:\n");
        sb.append("   CPU: ").append(cpu).append("\n");
        sb.append("   RAM: ").append(ram).append("\n");
        sb.append("   Storage: ").append(storage).append("\n");

        if (gpu != null)
            sb.append("   GPU: ").append(gpu).append("\n");
        if (motherboard != null)
            sb.append("   Motherboard: ").append(motherboard).append("\n");
        if (powerSupply != null)
            sb.append("   Power Supply: ").append(powerSupply).append("\n");
        if (coolingSystem != null)
            sb.append("   Cooling: ").append(coolingSystem).append("\n");
        if (caseType != null)
            sb.append("   Case: ").append(caseType).append("\n");

        if (hasWifi)
            sb.append("   ✓ WiFi enabled\n");
        if (hasBluetooth)
            sb.append("   ✓ Bluetooth enabled\n");

        return sb.toString();
    }

    // ============================================================================
    // BUILDER
    // ============================================================================

    /**
     * Static nested Builder class
     */
    public static class ComputerBuilder {
        // Required parameters
        private final String cpu;
        private final String ram;
        private final String storage;

        // Optional parameters - initialized to default values
        private String gpu;
        private String motherboard;
        private String powerSupply;
        private String coolingSystem;
        private boolean hasWifi = false;
        private boolean hasBluetooth = false;
        private String caseType;

        /**
         * Constructor with required parameters
         */
        public ComputerBuilder(String cpu, String ram, String storage) {
            this.cpu = cpu;
            this.ram = ram;
            this.storage = storage;
        }

        public ComputerBuilder setGPU(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public ComputerBuilder setMotherboard(String motherboard) {
            this.motherboard = motherboard;
            return this;
        }

        public ComputerBuilder setPowerSupply(String powerSupply) {
            this.powerSupply = powerSupply;
            return this;
        }

        public ComputerBuilder setCoolingSystem(String coolingSystem) {
            this.coolingSystem = coolingSystem;
            return this;
        }

        public ComputerBuilder setWifi(boolean hasWifi) {
            this.hasWifi = hasWifi;
            return this;
        }

        public ComputerBuilder setBluetooth(boolean hasBluetooth) {
            this.hasBluetooth = hasBluetooth;
            return this;
        }

        public ComputerBuilder setCaseType(String caseType) {
            this.caseType = caseType;
            return this;
        }

        /**
         * Build method to create Computer instance
         */
        public Computer build() {
            return new Computer(this);
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing Builder Pattern in action
 */
public class ComputerBuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Builder Pattern Demo - Computer Builder ===\n");

        // Example 1: Basic computer with required parameters only
        System.out.println("--- Example 1: Basic Office Computer ---");
        Computer basicComputer = new Computer.ComputerBuilder(
                "Intel i3-12100",
                "8GB DDR4",
                "256GB SSD").build();
        System.out.println(basicComputer);

        // Example 2: Gaming computer with optional parameters
        System.out.println("--- Example 2: Gaming Computer ---");
        Computer gamingComputer = new Computer.ComputerBuilder(
                "Intel i9-13900K",
                "32GB DDR5",
                "2TB NVMe SSD")
                .setGPU("NVIDIA RTX 4090")
                .setMotherboard("ASUS ROG Maximus Z790")
                .setPowerSupply("1000W 80+ Platinum")
                .setCoolingSystem("Liquid Cooling 360mm")
                .setWifi(true)
                .setBluetooth(true)
                .setCaseType("Full Tower RGB")
                .build();
        System.out.println(gamingComputer);

        // Example 3: Workstation computer
        System.out.println("--- Example 3: Professional Workstation ---");
        Computer workstation = new Computer.ComputerBuilder(
                "AMD Ryzen 9 7950X",
                "64GB DDR5",
                "4TB NVMe SSD")
                .setGPU("NVIDIA RTX A6000")
                .setMotherboard("ASUS Pro WS X670E-ACE")
                .setPowerSupply("1200W 80+ Titanium")
                .setCoolingSystem("Custom Water Cooling")
                .setWifi(true)
                .setCaseType("Workstation Tower")
                .build();
        System.out.println(workstation);

        // Example 4: Budget build
        System.out.println("--- Example 4: Budget Gaming Build ---");
        Computer budgetBuild = new Computer.ComputerBuilder(
                "AMD Ryzen 5 5600",
                "16GB DDR4",
                "512GB SSD")
                .setGPU("NVIDIA RTX 3060")
                .setPowerSupply("650W 80+ Bronze")
                .setWifi(true)
                .build();
        System.out.println(budgetBuild);

        // Example 5: Step-by-step building
        System.out.println("--- Example 5: Step-by-Step Build Process ---");
        System.out.println("Building a custom computer...\n");

        Computer.ComputerBuilder builder = new Computer.ComputerBuilder(
                "Intel i7-13700K",
                "32GB DDR5",
                "1TB NVMe SSD");
        System.out.println("✓ Base components selected");

        builder.setGPU("NVIDIA RTX 4070 Ti");
        System.out.println("✓ GPU added");

        builder.setMotherboard("MSI MPG Z790 Edge");
        System.out.println("✓ Motherboard selected");

        builder.setPowerSupply("850W 80+ Gold");
        System.out.println("✓ Power supply configured");

        builder.setCoolingSystem("Tower Air Cooler");
        System.out.println("✓ Cooling system installed");

        builder.setWifi(true).setBluetooth(true);
        System.out.println("✓ Wireless connectivity enabled");

        builder.setCaseType("Mid Tower");
        System.out.println("✓ Case selected");

        Computer customBuild = builder.build();
        System.out.println("\n✅ Build complete!\n");
        System.out.println(customBuild);

        System.out.println("💡 Key Takeaway:");
        System.out.println("   The Builder pattern allows you to construct complex objects");
        System.out.println("   step by step. You only specify the parameters you need,");
        System.out.println("   making the code more readable and maintainable.");
    }
}
