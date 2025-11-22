package structural.facade;

/**
 * Facade Pattern - Computer Startup Example
 * 
 * Demonstrates simplifying complex computer boot process
 */

// ============================================================================
// SUBSYSTEM CLASSES
// ============================================================================

/**
 * Subsystem 1 - CPU
 */
class CPU {

    public void freeze() {
        System.out.println("🔧 CPU: Freezing processor");
    }

    public void jump(long position) {
        System.out.println("🔧 CPU: Jumping to position: 0x" +
                Long.toHexString(position).toUpperCase());
    }

    public void execute() {
        System.out.println("🔧 CPU: Executing instructions");
    }
}

/**
 * Subsystem 2 - Memory (RAM)
 */
class Memory {

    public void load(long position, byte[] data) {
        System.out.println("💾 Memory: Loading " + data.length +
                " bytes at position: 0x" +
                Long.toHexString(position).toUpperCase());
    }
}

/**
 * Subsystem 3 - Hard Drive
 */
class HardDrive {

    public byte[] read(long lba, int size) {
        System.out.println("💿 Hard Drive: Reading " + size +
                " bytes from sector: " + lba);
        return new byte[size];
    }
}

/**
 * Subsystem 4 - BIOS
 */
class BIOS {

    public void powerOnSelfTest() {
        System.out.println("⚡ BIOS: Running POST (Power-On Self Test)");
        System.out.println("   ✓ Testing RAM");
        System.out.println("   ✓ Testing CPU");
        System.out.println("   ✓ Testing peripherals");
    }

    public void loadBootLoader() {
        System.out.println("⚡ BIOS: Loading boot loader");
    }
}

/**
 * Subsystem 5 - Operating System
 */
class OperatingSystem {

    public void loadKernel() {
        System.out.println("🖥️  OS: Loading kernel");
    }

    public void initializeDrivers() {
        System.out.println("🖥️  OS: Initializing device drivers");
        System.out.println("   ✓ Graphics driver");
        System.out.println("   ✓ Network driver");
        System.out.println("   ✓ Audio driver");
    }

    public void startServices() {
        System.out.println("🖥️  OS: Starting system services");
    }
}

// ============================================================================
// FACADE
// ============================================================================

/**
 * Facade - Simplifies computer startup
 */
class ComputerFacade {
    private static final long BOOT_ADDRESS = 0x00000000L;
    private static final long BOOT_SECTOR = 0L;
    private static final int SECTOR_SIZE = 512;

    private CPU cpu;
    private Memory memory;
    private HardDrive hardDrive;
    private BIOS bios;
    private OperatingSystem os;

    public ComputerFacade() {
        this.cpu = new CPU();
        this.memory = new Memory();
        this.hardDrive = new HardDrive();
        this.bios = new BIOS();
        this.os = new OperatingSystem();
    }

    public void start() {
        System.out.println("\n🚀 Starting computer...\n");

        // Step 1: BIOS initialization
        bios.powerOnSelfTest();
        bios.loadBootLoader();

        // Step 2: CPU initialization
        cpu.freeze();

        // Step 3: Load boot sector into memory
        byte[] bootData = hardDrive.read(BOOT_SECTOR, SECTOR_SIZE);
        memory.load(BOOT_ADDRESS, bootData);

        // Step 4: Execute boot code
        cpu.jump(BOOT_ADDRESS);
        cpu.execute();

        // Step 5: Load operating system
        os.loadKernel();
        os.initializeDrivers();
        os.startServices();

        System.out.println("\n✅ Computer is ready!\n");
    }

    public void shutdown() {
        System.out.println("\n🔌 Shutting down computer...\n");

        os.startServices(); // Stop services
        System.out.println("🖥️  OS: Stopping services");
        System.out.println("🖥️  OS: Saving state");
        System.out.println("💾 Memory: Flushing cache");
        System.out.println("💿 Hard Drive: Parking heads");
        System.out.println("🔧 CPU: Halting");

        System.out.println("\n✅ Computer shut down safely!\n");
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class ComputerStartupDemo {

    public static void main(String[] args) {
        System.out.println("=== Facade Pattern Demo - Computer Startup ===\n");

        ComputerFacade computer = new ComputerFacade();

        // Example 1: Start computer
        System.out.println("--- Example 1: Boot Computer ---");
        computer.start();

        // Simulate usage
        System.out.println("💻 Using computer...\n");

        // Example 2: Shutdown computer
        System.out.println("--- Example 2: Shutdown Computer ---");
        computer.shutdown();

        // Example 3: Restart
        System.out.println("--- Example 3: Restart Computer ---");
        computer.shutdown();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        computer.start();

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Without Facade: Need to manually coordinate BIOS, CPU,");
        System.out.println("   Memory, Hard Drive, and OS - very complex!");
        System.out.println("   With Facade: Just call start() - one simple method!");
        System.out.println("   This is exactly how pressing the power button works!");
    }
}
