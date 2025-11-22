package creational.builder;

/**
 * Builder Pattern - House Builder Example
 * 
 * Demonstrates building houses with different configurations
 */

// ============================================================================
// PRODUCT
// ============================================================================

class House {
    // Structure
    private String foundation;
    private String structure;
    private String roof;

    // Rooms
    private int bedrooms;
    private int bathrooms;
    private boolean hasKitchen;
    private boolean hasLivingRoom;
    private boolean hasDiningRoom;

    // Features
    private boolean hasGarage;
    private boolean hasGarden;
    private boolean hasSwimmingPool;
    private boolean hasBasement;
    private String heatingSystem;
    private String securitySystem;

    private House(HouseBuilder builder) {
        this.foundation = builder.foundation;
        this.structure = builder.structure;
        this.roof = builder.roof;
        this.bedrooms = builder.bedrooms;
        this.bathrooms = builder.bathrooms;
        this.hasKitchen = builder.hasKitchen;
        this.hasLivingRoom = builder.hasLivingRoom;
        this.hasDiningRoom = builder.hasDiningRoom;
        this.hasGarage = builder.hasGarage;
        this.hasGarden = builder.hasGarden;
        this.hasSwimmingPool = builder.hasSwimmingPool;
        this.hasBasement = builder.hasBasement;
        this.heatingSystem = builder.heatingSystem;
        this.securitySystem = builder.securitySystem;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("🏠 House Specifications:\n");
        sb.append("   Foundation: ").append(foundation).append("\n");
        sb.append("   Structure: ").append(structure).append("\n");
        sb.append("   Roof: ").append(roof).append("\n");
        sb.append("   Bedrooms: ").append(bedrooms).append("\n");
        sb.append("   Bathrooms: ").append(bathrooms).append("\n");

        if (hasKitchen)
            sb.append("   ✓ Kitchen\n");
        if (hasLivingRoom)
            sb.append("   ✓ Living Room\n");
        if (hasDiningRoom)
            sb.append("   ✓ Dining Room\n");
        if (hasGarage)
            sb.append("   ✓ Garage\n");
        if (hasGarden)
            sb.append("   ✓ Garden\n");
        if (hasSwimmingPool)
            sb.append("   ✓ Swimming Pool\n");
        if (hasBasement)
            sb.append("   ✓ Basement\n");

        if (heatingSystem != null)
            sb.append("   Heating: ").append(heatingSystem).append("\n");
        if (securitySystem != null)
            sb.append("   Security: ").append(securitySystem).append("\n");

        return sb.toString();
    }

    // ============================================================================
    // BUILDER
    // ============================================================================

    public static class HouseBuilder {
        // Required
        private final String foundation;
        private final String structure;
        private final String roof;

        // Optional
        private int bedrooms = 0;
        private int bathrooms = 0;
        private boolean hasKitchen = false;
        private boolean hasLivingRoom = false;
        private boolean hasDiningRoom = false;
        private boolean hasGarage = false;
        private boolean hasGarden = false;
        private boolean hasSwimmingPool = false;
        private boolean hasBasement = false;
        private String heatingSystem;
        private String securitySystem;

        public HouseBuilder(String foundation, String structure, String roof) {
            this.foundation = foundation;
            this.structure = structure;
            this.roof = roof;
        }

        public HouseBuilder setBedrooms(int bedrooms) {
            this.bedrooms = bedrooms;
            return this;
        }

        public HouseBuilder setBathrooms(int bathrooms) {
            this.bathrooms = bathrooms;
            return this;
        }

        public HouseBuilder setKitchen(boolean hasKitchen) {
            this.hasKitchen = hasKitchen;
            return this;
        }

        public HouseBuilder setLivingRoom(boolean hasLivingRoom) {
            this.hasLivingRoom = hasLivingRoom;
            return this;
        }

        public HouseBuilder setDiningRoom(boolean hasDiningRoom) {
            this.hasDiningRoom = hasDiningRoom;
            return this;
        }

        public HouseBuilder setGarage(boolean hasGarage) {
            this.hasGarage = hasGarage;
            return this;
        }

        public HouseBuilder setGarden(boolean hasGarden) {
            this.hasGarden = hasGarden;
            return this;
        }

        public HouseBuilder setSwimmingPool(boolean hasSwimmingPool) {
            this.hasSwimmingPool = hasSwimmingPool;
            return this;
        }

        public HouseBuilder setBasement(boolean hasBasement) {
            this.hasBasement = hasBasement;
            return this;
        }

        public HouseBuilder setHeatingSystem(String heatingSystem) {
            this.heatingSystem = heatingSystem;
            return this;
        }

        public HouseBuilder setSecuritySystem(String securitySystem) {
            this.securitySystem = securitySystem;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}

// ============================================================================
// DIRECTOR (Optional)
// ============================================================================

class HouseDirector {

    public House constructStudioApartment() {
        return new House.HouseBuilder(
                "Concrete Slab",
                "Steel Frame",
                "Flat Roof")
                .setBedrooms(1)
                .setBathrooms(1)
                .setKitchen(true)
                .setLivingRoom(true)
                .build();
    }

    public House constructFamilyHome() {
        return new House.HouseBuilder(
                "Concrete Foundation",
                "Brick and Wood",
                "Gable Roof")
                .setBedrooms(3)
                .setBathrooms(2)
                .setKitchen(true)
                .setLivingRoom(true)
                .setDiningRoom(true)
                .setGarage(true)
                .setGarden(true)
                .setHeatingSystem("Central Heating")
                .setSecuritySystem("Alarm System")
                .build();
    }

    public House constructLuxuryMansion() {
        return new House.HouseBuilder(
                "Reinforced Concrete",
                "Premium Brick and Stone",
                "Slate Roof")
                .setBedrooms(5)
                .setBathrooms(4)
                .setKitchen(true)
                .setLivingRoom(true)
                .setDiningRoom(true)
                .setGarage(true)
                .setGarden(true)
                .setSwimmingPool(true)
                .setBasement(true)
                .setHeatingSystem("Radiant Floor Heating")
                .setSecuritySystem("Smart Home Security")
                .build();
    }

    public House constructVacationCottage() {
        return new House.HouseBuilder(
                "Pier and Beam",
                "Wood Frame",
                "Metal Roof")
                .setBedrooms(2)
                .setBathrooms(1)
                .setKitchen(true)
                .setLivingRoom(true)
                .setGarden(true)
                .setHeatingSystem("Fireplace")
                .build();
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class HouseBuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Builder Pattern Demo - House Builder ===\n");
        System.out.println("🏗️  Welcome to Dream Homes Construction!\n");

        HouseDirector director = new HouseDirector();

        // Example 1: Studio Apartment
        System.out.println("--- Example 1: Studio Apartment ---");
        House studio = director.constructStudioApartment();
        System.out.println(studio);

        // Example 2: Family Home
        System.out.println("--- Example 2: Family Home ---");
        House familyHome = director.constructFamilyHome();
        System.out.println(familyHome);

        // Example 3: Luxury Mansion
        System.out.println("--- Example 3: Luxury Mansion ---");
        House mansion = director.constructLuxuryMansion();
        System.out.println(mansion);

        // Example 4: Vacation Cottage
        System.out.println("--- Example 4: Vacation Cottage ---");
        House cottage = director.constructVacationCottage();
        System.out.println(cottage);

        // Example 5: Custom Build
        System.out.println("--- Example 5: Custom Modern Home ---");
        House customHome = new House.HouseBuilder(
                "Concrete Foundation",
                "Steel and Glass",
                "Flat Roof with Solar Panels")
                .setBedrooms(4)
                .setBathrooms(3)
                .setKitchen(true)
                .setLivingRoom(true)
                .setDiningRoom(true)
                .setGarage(true)
                .setGarden(true)
                .setSwimmingPool(true)
                .setHeatingSystem("Geothermal Heating")
                .setSecuritySystem("AI-Powered Smart Security")
                .build();
        System.out.println(customHome);

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Director class provides predefined building plans");
        System.out.println("   (like templates), while the Builder allows complete");
        System.out.println("   customization. This gives both convenience and flexibility!");
    }
}
