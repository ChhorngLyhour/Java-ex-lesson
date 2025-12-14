package Exercise03;

public class App {
    public static void main(String[] args) {
        // Create instances of Customer and Enployee
        Customer customer01 = new Customer("Alice", 30, 'F', 101, "123 Main St", "555-1234");
        Employee employee01 = new Employee("Bob", 28, 'M', 201, "Software Engineer", 75000.00);
        
        // Print information
        System.out.println("================== Customer ==================");
        System.out.println(customer01.getInfo());
        System.out.println("================== Employee ==================");
        System.out.println(employee01.getInfo());
        // using setters to update information
        customer01.setAddress("456 Elm St");
        customer01.setPhoneNo("555-5678");
        employee01.setJobTitle("Senior Software Engineer");
        employee01.setSalary(80000.00);
        // Print updated information
        System.out.println("\n=== Updated Customer Information ===");
        System.out.println(customer01.getInfo());
        System.out.println("\n=== Updated Employee Information ===");
        System.out.println(employee01.getInfo());
    }
}
