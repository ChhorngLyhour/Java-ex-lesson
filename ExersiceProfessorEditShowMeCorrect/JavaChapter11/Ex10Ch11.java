/*
========================================================================================================================
 Define a class called Employee that contains:
   - Data fields: id, name, gender and salary. - 
   - Methods: 
        o add() asks the user to enter id, name, gender and salary of an employee and save the 
          employee data into Employee.txt file. 
        o delete() that removes the employee data from Employee.txt file. Hint: read the content of 
          the store it into a variable. Remove the employee and store the content back into the file. 
        o search() that accepts an id, searches for the employee in the file. and displays the result, 
          employee information or employee not found. 
        o display() that displays all the employees in the Employee.txt file. in a tabular format, for 
          For the test program, store the data of three employees in the Employee.txt file. Then, display a menu 
          that will allow the user to select any of the following features: 
              a. Add a new employee 
              b. Delete employee by id 
              c. Search employee by id 
              d. Display all employee 
              e. Exit the program
========================================================================================================================
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Scanner;
//========================================================================================================
class Employee{
    //field id name salary gender
        int id;
        String name;
        double salary;
        String gender;
    // Constructor to initialize an employee
    // constructor — a special method that is called when you create a new object of the Employee class.
        Employee(int id, String name, double salary, String gender) {
            this.id = id;
            this.name= name;//this.name = the instance variable of the object; name = the parameter passed into the constructor
            this.salary = salary;
            this.gender = gender;
        }
    }
//========================================================================================================

public class Ex10Ch11 {
//========================================================================================================
      // Save all employee data to a file (Employee.txt)
    public static void SaveToFile(HashMap<Integer,Employee> employees){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("Employee.txt"))){
           for(Employee emp : employees.values()){
             // Write each employee's details on a new line
            writer.write(emp.id +","+emp.name+","+emp.salary+","+emp.gender);
            writer.newLine();// go to next line (same \n)
           }
        }catch(Exception e){
            System.out.println("Error writing to file bro.");
        }
    }
//========================================================================================================

    // Load employee data from the file into HashMap
   public static HashMap<Integer,Employee> LoadFormFile(){
     // Create a new HashMap to store employee data
       HashMap<Integer,Employee> employees = new HashMap<>();
        // Create a File object pointing to "Employee.txt"
       File file = new File("Employee.txt");
       if(file.exists()){
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            // Read each line from the file
            while((line = reader.readLine()) != null){
                // Split the line by comma, assuming format: id,name,salary,gender
                String[] parts = line.split(",");
                 // Check if line has exactly 4 parts: id, name, salary, gender
                if(parts.length == 4){
                     // Parse fields from line
                    int id = Integer.parseInt(parts[0]);// convert string to integer
                    String name = parts[1];
                    double salary = Double.parseDouble(parts[2]);
                    String gender = parts[3];
                    // Create an Employee object and put it in the HashMap and add
                    employees.put(id, new Employee(id,name, salary, gender));
                }
            }
        }
        catch(Exception e){
            // Print an error message if something goes wrong while reading the file
            System.out.println("Error reading form file bro.");
        }
       }
         // Return the loaded employee data
       return employees;
    }
//========================================================================================================

    // Display all employees
public static   void displayEmployee(HashMap<Integer,Employee> employees){
        if(employees.isEmpty()){
            System.out.println("No employees found.");
        }else{
            System.out.println("---------------------------------------------------------");
            System.out.printf("%-10s %-20s %-10s %-10s%n", "ID", "Name", "Salary", "Gender");
            System.out.println("---------------------------------------------------------");
            for(Employee emp: employees.values()){
                 // Format and print employee info
                System.out.printf("%-10d %-20s %-10.2f %-10s%n", emp.id, emp.name, emp.salary, emp.gender);
            }
            System.out.println("---------------------------------------------------------");
        }
    }
//========================================================================================================

     // Add a new employee
public static  void addEmployee(HashMap<Integer,Employee> employees){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if(employees.containsKey(id)){
            System.out.println("Employee ID already exists.");
        }else{
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter gender Bro or sister: ");
            String gender = scanner.nextLine();
             // Add to HashMap and save to file
            employees.put(id,new Employee(id, name, salary, gender));
            SaveToFile(employees);
            System.out.println("Employee added successfully.");
        }
    }
//========================================================================================================

    // Delete an employee by ID
 public static  void deleteEmployee(HashMap<Integer,Employee> employee){
          Scanner scanner = new Scanner(System.in);
          System.out.print("Enter ID to delete: ");
          int id = scanner.nextInt();
          // Remove from map and update file if exists
          if(employee.remove(id) != null){
            SaveToFile(employee);
             System.out.println("Employee deleted.");
          }else{
             System.out.println("Employee not found.");
          }
    }
//========================================================================================================

      // Update an existing employee's info
public  static  void updateEmployee(HashMap<Integer,Employee> employees){
           Scanner scanner = new Scanner(System.in);
           System.out.print("Enter ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            if(!employees.containsKey(id)){
                System.out.println("Employee not found.");
            }else{
                System.out.print("Enter New Name Bro: ");
                String name = scanner.nextLine();
                System.out.print("Enter New Salary: ");
                double salary = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Enter Gender Bro or sister: ");
                String gender = scanner.nextLine();
                 // Update and save
                employees.put(id,new Employee(id, name, salary, gender));
                SaveToFile(employees);
                System.out.println("Employee updated don't worry.");
            } 
    }
//========================================================================================================

     // Search for an employee by ID
 public static  void searchEmployee(HashMap<Integer,Employee> employees){
        Scanner scanner = new Scanner(System.in);
         System.out.print("Enter ID to search: ");
           int id = scanner.nextInt();
           if(!employees.containsKey(id)){
             System.out.println("Employee not found.");
           }else{
            Employee emp = employees.get(id);
            // Show the employee details
             System.out.println("----------- Employee Info -----------");
            System.out.println("ID: " + emp.id);
            System.out.println("Name: " + emp.name);
            System.out.println("Salary: " + emp.salary);
            System.out.println("Department: " + emp.gender);
            System.out.println("-------------------------------------");
           }
    }
//========================================================================================================
    //Main   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//========================================================================================================
         // Load employees from file at start
        HashMap<Integer,Employee> employees = LoadFormFile();
//========================================================================================================

        while(true){
            System.out.println("\n........EMPLOYEE MANAGEMENT SYSTEM........");
            System.out.println("1. Display all employees");
            System.out.println("2. Add a new employee");
            System.out.println("3. Delete employee by ID");
            System.out.println("4. Update employee by ID");
            System.out.println("5. Search employee by ID");
            System.out.println("6. Exit the program");
            System.out.println("........................................");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); //clear buffer
//========================================================================================================

            switch (choice) {
                case 1:
                displayEmployee(employees);
                break;
                case 2:
                addEmployee(employees);
                break;
                case 3:
                deleteEmployee(employees);
                break;
                case 4:
                updateEmployee(employees);
                break;
                case 5:
                searchEmployee(employees);
                break;
                case 6:
                 System.out.println("Exiting program. Goodbye!");
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
//========================================================================================================
    }   
}

