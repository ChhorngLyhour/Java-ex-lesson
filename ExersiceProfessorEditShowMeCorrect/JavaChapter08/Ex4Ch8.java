/*
=================================================================================================================
  A table below shows the seven-day work hours of seven employees. The normal working hours is 30 
hours per week. Rate per hour is 5$, while rate per hour for OT (overtime) is 10$. 
 
 Su M T W Th F Sa 
Employee 1 0 5 8 3 2 7 3 
Employee 2 5 2 3 2 4 2 2 
Employee 3 7 6 2 3 8 7 6 
Employee 4 4 7 8 5 7 2 8 
Employee 5 2 4 3 6 4 6 7 
Employee 6 3 3 7 8 2 6 8 
Employee 7 6 5 8 6 7 5 4 

Write a program that store the above working hour in a 2D HashMap. Calculates the total working 
hours and the weekly salary for each employee. 
 */
//================================================================================================================
import java.util.HashMap;

class Ex4Ch8 {
    public static void main(String[] args) {
        // Creating a nested HashMap to store employees and their daily working hours
        HashMap<String, HashMap<String, Integer>> employees = new HashMap<>() {{
            // For each employee, store the hours worked on each day of the week
//===========================================================================================================
            put("Employee1", new HashMap<>() {{
                put("Sunday", 0); 
                put("Monday", 5);
                put("Tuesday", 8);
                put("Wednesday", 3);
                put("Thursday", 2);
                put("Friday", 7);
                put("Saturday", 3);
            }});
//===========================================================================================================
            put("Employee2", new HashMap<>() {{
                put("Sunday", 5);
                put("Monday", 2);
                put("Tuesday", 3);
                put("Wednesday", 2);
                put("Thursday", 4);
                put("Friday", 2);
                put("Saturday", 2);
            }});
//===========================================================================================================
            put("Employee3", new HashMap<>() {{
                put("Sunday", 7);
                put("Monday", 6);
                put("Tuesday", 2);
                put("Wednesday", 3);
                put("Thursday", 8);
                put("Friday", 7);
                put("Saturday", 6);
            }});
//===========================================================================================================
            put("Employee4", new HashMap<>() {{
                put("Sunday", 4);
                put("Monday", 7);
                put("Tuesday", 8);
                put("Wednesday", 5);
                put("Thursday", 7);
                put("Friday", 2);
                put("Saturday", 8);
            }});
//===========================================================================================================
            put("Employee5 ", new HashMap<>() {{
                put("Sunday", 7);
                put("Monday", 6);
                put("Tuesday", 2);
                put("Wednesday", 3);
                put("Thursday", 8);
                put("Friday", 7);
                put("Saturday", 6);
            }});
//===========================================================================================================
            put("Employee6", new HashMap<>() {{
                put("Sunday", 3);
                put("Monday", 3);
                put("Tuesday", 7);
                put("Wednesday", 8);
                put("Thursday", 2);
                put("Friday", 6);
                put("Saturday", 8);
            }});
//===========================================================================================================
            put("Employee7", new HashMap<>() {{
                put("Sunday", 6);
                put("Monday", 5);
                put("Tuesday", 8);
                put("Wednesday", 6);
                put("Thursday", 7);
                put("Friday", 5);
                put("Saturday", 4);
            }});
//===========================================================================================================
        }};
//===========================================================================================================
          // Print table header
        System.out.println("=================================================================");
        System.out.printf("%-15s %-12s %-10s\n","Name","TotalHours","Salary");
        System.out.println("=================================================================");
//===========================================================================================================        
        // Loop through each employee
        for(String name : employees.keySet()){
            HashMap<String,Integer> dailyHours = employees.get(name);
//===========================================================================================================
             // calculate all Hours of the week do to work
            int totalHours = 0;
            for(int hours : dailyHours.values()){
                totalHours += hours;
            }
//===========================================================================================================
            //calculate salary of the employee in week
            int salary ;
            if (totalHours <= 30){
                salary = totalHours * 5;
            }else{
                salary = 30 * 5 + (totalHours - 30) * 10;  // $5/hour for first 30 hours, $10/hour for overtime
            }
//===========================================================================================================
             //Print result
             System.out.printf("%-15s %-12d %-10d\n", name, totalHours, salary);
        }
           System.out.println("=================================================================");
    }
}