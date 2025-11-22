package structural.composite;

/**
 * Composite Pattern - Organization Chart Example
 * 
 * Demonstrates company hierarchy with employees and departments
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Common interface for employees and departments
 */
interface OrganizationComponent {
    String getName();

    String getRole();

    double getSalary();

    void display(String indent);

    int getEmployeeCount();
}

// ============================================================================
// LEAF
// ============================================================================

/**
 * Leaf - Represents an individual employee
 */
class Employee implements OrganizationComponent {
    private String name;
    private String role;
    private double salary;

    public Employee(String name, String role, double salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "👤 " + name + " - " + role +
                " ($" + String.format("%.0f", salary) + "/year)");
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }
}

// ============================================================================
// COMPOSITE
// ============================================================================

/**
 * Composite - Represents a department (can contain employees and
 * sub-departments)
 */
class Department implements OrganizationComponent {
    private String name;
    private String head;
    private List<OrganizationComponent> members;

    public Department(String name, String head) {
        this.name = name;
        this.head = head;
        this.members = new ArrayList<>();
    }

    public void add(OrganizationComponent component) {
        members.add(component);
    }

    public void remove(OrganizationComponent component) {
        members.remove(component);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getRole() {
        return "Department Head";
    }

    @Override
    public double getSalary() {
        double totalSalary = 0;
        for (OrganizationComponent member : members) {
            totalSalary += member.getSalary();
        }
        return totalSalary;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "🏢 " + name + " (Head: " + head + ")");
        for (OrganizationComponent member : members) {
            member.display(indent + "  ");
        }
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent member : members) {
            count += member.getEmployeeCount();
        }
        return count;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class OrganizationDemo {

    public static void main(String[] args) {
        System.out.println("=== Composite Pattern Demo - Organization Chart ===\n");

        // Create company structure
        Department company = new Department("TechCorp Inc.", "Alice Johnson (CEO)");

        // Engineering Department
        Department engineering = new Department("Engineering", "Bob Smith");

        Department backend = new Department("Backend Team", "Carol White");
        backend.add(new Employee("David Brown", "Senior Developer", 95000));
        backend.add(new Employee("Eve Davis", "Developer", 75000));
        backend.add(new Employee("Frank Miller", "Junior Developer", 55000));

        Department frontend = new Department("Frontend Team", "Grace Lee");
        frontend.add(new Employee("Henry Wilson", "Senior Developer", 90000));
        frontend.add(new Employee("Ivy Martinez", "Developer", 70000));

        engineering.add(backend);
        engineering.add(frontend);
        engineering.add(new Employee("Jack Taylor", "DevOps Engineer", 85000));

        // Sales Department
        Department sales = new Department("Sales", "Karen Anderson");
        sales.add(new Employee("Leo Thomas", "Sales Manager", 80000));
        sales.add(new Employee("Mia Jackson", "Sales Rep", 60000));
        sales.add(new Employee("Noah Harris", "Sales Rep", 58000));
        sales.add(new Employee("Olivia Clark", "Sales Rep", 62000));

        // HR Department
        Department hr = new Department("Human Resources", "Paul Lewis");
        hr.add(new Employee("Quinn Walker", "HR Manager", 75000));
        hr.add(new Employee("Rachel Hall", "Recruiter", 55000));

        // Add all departments to company
        company.add(engineering);
        company.add(sales);
        company.add(hr);

        // Example 1: Display organization chart
        System.out.println("--- Example 1: Organization Structure ---\n");
        company.display("");

        // Example 2: Calculate total salaries
        System.out.println("\n--- Example 2: Salary Analysis ---\n");
        System.out.println("💰 Salary Breakdown:");
        System.out.println("   Engineering: $" +
                String.format("%.0f", engineering.getSalary()));
        System.out.println("   Sales: $" +
                String.format("%.0f", sales.getSalary()));
        System.out.println("   HR: $" +
                String.format("%.0f", hr.getSalary()));
        System.out.println("   ----------------------------------");
        System.out.println("   Total Payroll: $" +
                String.format("%.0f", company.getSalary()));

        // Example 3: Count employees
        System.out.println("\n--- Example 3: Employee Count ---\n");
        System.out.println("👥 Headcount:");
        System.out.println("   Engineering: " + engineering.getEmployeeCount() + " employees");
        System.out.println("   Sales: " + sales.getEmployeeCount() + " employees");
        System.out.println("   HR: " + hr.getEmployeeCount() + " employees");
        System.out.println("   ----------------------------------");
        System.out.println("   Total Employees: " + company.getEmployeeCount());

        // Example 4: Add new department
        System.out.println("\n--- Example 4: Add New Department ---\n");
        System.out.println("➕ Adding Marketing Department...\n");

        Department marketing = new Department("Marketing", "Sarah Green");
        marketing.add(new Employee("Tom Baker", "Marketing Manager", 78000));
        marketing.add(new Employee("Uma Patel", "Content Writer", 52000));
        marketing.add(new Employee("Victor Chen", "Social Media Manager", 58000));

        company.add(marketing);

        System.out.println("📊 Updated Statistics:");
        System.out.println("   Total Employees: " + company.getEmployeeCount());
        System.out.println("   Total Payroll: $" +
                String.format("%.0f", company.getSalary()));

        // Example 5: Display specific department
        System.out.println("\n--- Example 5: Department Details ---\n");
        System.out.println("🔍 Engineering Department Details:\n");
        engineering.display("");

        System.out.println("\n   Backend Team Size: " + backend.getEmployeeCount());
        System.out.println("   Frontend Team Size: " + frontend.getEmployeeCount());
        System.out.println("   Backend Budget: $" +
                String.format("%.0f", backend.getSalary()));
        System.out.println("   Frontend Budget: $" +
                String.format("%.0f", frontend.getSalary()));

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Composite pattern allows us to treat individual");
        System.out.println("   Employees and Departments uniformly. We can calculate");
        System.out.println("   salaries and count employees recursively through the");
        System.out.println("   entire organization hierarchy!");
    }
}
