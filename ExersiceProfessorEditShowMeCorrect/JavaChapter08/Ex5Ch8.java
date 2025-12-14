/*
=====================================================================================================
   Write a program to id, name, salary and department of three employees in a nested HashMap. Also 
include a menu that will allow user to select any of the following features: 
a. Display all employees 
b. Add a new employee 
c. Delete employee by id 
d. Update employee by id 
e. Search employee by id 
f. Exit the program 
When display the employee(s), the data should be arranged in a tabular format.
======================================================================================================
 */

import java.util.HashMap;
import java.util.Scanner;

public class Ex5Ch8 {
    public static void main(String[] args){
         // Create a HashMap to store all employees, using ID as the key
        HashMap<Integer,HashMap<String,String>> Employees = new HashMap<>();
//==============================================================================================================
        // Initialize 3 employees using String values only and add 3 default employees using nested HashMaps
        HashMap<String,String> EmployeesOne = new HashMap<>(){{
            put("Name","Chan Dara");
            put("Salary","1500");
            put("Department","ITE");
        }};
//==============================================================================================================
        HashMap<String,String> EmployeesTwo = new HashMap<>();
        EmployeesTwo.put("Name","Sok Sophea");
        EmployeesTwo.put("Salary","900");
        EmployeesTwo.put("Department","BoiE");
//==============================================================================================================
        HashMap<String,String> EmployeesThree = new HashMap<>();
        EmployeesThree.put("Name","HourE");
        EmployeesThree.put("Salary","1000");
        EmployeesThree.put("Department","TEE");
//==============================================================================================================
         // Put all three into main HashMap with their IDs
        Employees.put(1,EmployeesOne);
        Employees.put(2,EmployeesTwo);
        Employees.put(3,EmployeesThree);
//==============================================================================================================
        Scanner scanner = new Scanner(System.in); // create scanner user output
//==============================================================================================================
        while (true) {
            // Display Menu
            System.out.println("........EMPLOYEE MANAGEMENT SYSTEM........");
            System.out.println("1. Display all employees");
            System.out.println("2. Add a new employees");
            System.out.println("3. Delete employees by ID");
            System.out.println("4. Update employees by ID");
            System.out.println("5. Search employees by ID");
            System.out.println("6. Hey Bro Exit the Program");
            System.out.println("........................................");
            System.out.print("Hey Bro Please choise it you want : ");
            int choise = scanner.nextInt();// Read user choice
            // Clean up newline after nextInt()
            scanner.nextLine(); // consume the leftover newline, to reads the new line after nextInt()
//==============================================================================================================
            switch(choise){
                case 1: {
                    // Display all employees in table format
                    if(Employees.isEmpty()){
                        System.out.println("Hey can't found employees bro.");
                    } else {
                        System.out.println("......................................................");
                        System.out.printf("%-10s %-20s %-10s %-10s%n", "ID", "Name", "Salary", "Department");
                        System.out.println("......................................................");
                        for(Integer id: Employees.keySet()){
                            HashMap<String,String> emp = Employees.get(id);
                            System.out.printf("%-10s %-20s %-10s %-10s%n", id, emp.get("Name"), emp.get("Salary"), emp.get("Department"));
                        }
                        System.out.println("......................................................");
                    }
                    break;
                }
//==============================================================================================================             
                case 2: {
                    // Add new employee
                    System.out.print("Hey Enter by ID to Add New Employee : ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    if(Employees.containsKey(id)){
                        System.out.println("Employee ID already existe.");
                    } else {
                        System.out.print("Hey Please Enter Name : ");
                        String name = scanner.nextLine();
                        System.out.print("Hey Please Enter Salary : ");
                        String salary = scanner.nextLine();
                        System.out.print("Hey you Enter Department : ");
                        String department = scanner.nextLine();

                        HashMap<String,String> NewEmployee = new HashMap<>();
                        NewEmployee.put("Name", name);
                        NewEmployee.put("Salary", salary);
                        NewEmployee.put("Department", department);

                        Employees.put(id, NewEmployee);
                        System.out.println("Welcome Bro Employee added successfully.");
                    }
                    break; //	Stops the switch
                }
//==============================================================================================================               
                case 3: {
                    // Delete employee by ID
                    System.out.print("Hey Please Enter ID to Delete : ");
                    int id = scanner.nextInt();
                    if(Employees.remove(id) != null){
                        System.out.println("Employee deleted.");
                    } else {
                        System.out.println("Employee ID not found.");
                    }
                    break;
                }
//==============================================================================================================
                case 4: {
                    // Update employee info
                    System.out.print("Hey Please Enter ID to Update : ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    if(!Employees.containsKey(id)){
                        System.out.println("Employee ID not found");
                    } else {
                         // Get employee data
                        System.out.print("Hey Please Enter New Name : ");
                        String name = scanner.nextLine();
                        System.out.print("Hey Please Enter New Salary : ");
                        String salary = scanner.nextLine();
                        System.out.print("Hey Please Enter New Department : ");
                        String department = scanner.nextLine();
 
                          // Store employee in nested HashMap
                        HashMap<String,String> updateEmployee = new HashMap<>();
                        updateEmployee.put("Name", name);
                        updateEmployee.put("Salary", salary);
                        updateEmployee.put("Department", department);

                        Employees.put(id, updateEmployee);
                        System.out.println("Employee has Update");
                    }
                    break;
                }
//==============================================================================================================
                case 5: {
                    // Search for employee by ID
                    System.out.print("Hey pleae Enter ID to search : ");
                    int id = scanner.nextInt();
                    if (!Employees.containsKey(id)) {
                        System.out.println("Employee not found.");
                    } else {
                        HashMap<String,String> Emp = Employees.get(id);
                        System.out.printf("ID: %d%nName: %s%nSalary: %s%nDepartment: %s%n", id, Emp.get("Name"), Emp.get("Salary"), Emp.get("Department"));
                    }
                    break;
                }
//==============================================================================================================
                case 6: {
                    //Exite pro
                    System.out.println("Exiting program. Goodbye!");
                    return; // Exit the main method = program ends
                }
//==============================================================================================================
                default: {
                    System.out.println("Invalid choice! Bro Try again Bro");
                    break;
                }
            }
        }
    }
}
