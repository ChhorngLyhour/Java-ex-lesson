/*
========================================================================================================
   Define two classes called Score and Student.  - 
 The Score class contains: 
     o Fields: mathScore, phyScore and chemScore 
     o A constructor that creates a score object with the specified score for each subject. 
     o A method named getTotal() that returns the total score of the three subjects. - 
 The Student class contains: 
     o Fields: id, name, and score. 
     o A constructor that creates a student with the specified id, name and score. 
     o A method named getStudent() that will ask the user to enter id, name and score of a 
         student and return the student object. 
    For the test program, create and initialize three student objects and store them in an ArrayList or 
    HashMap. Then, display a menu that will allow the user to select any of the following features: 
         a. Add a new student 
         b. Delete student by id 
         c. Search student by id 
         d. Display all students 
         e. Exit the program 
Note:
For searching, display the student if found, otherwise, displays "Search Not Found". 
When display student(s), the student data should be arranged in a tabular format.
==============================================================================================================
 */

import java.util.HashMap;
import java.util.Scanner;

//====================================================================================================
// Score class to store scores of a student in Math, Physics, and Chemistry
class Score {
    //field to store scores
    int mathScore;
    int phyScore;
    int chemScore;
//====================================================================================================
    //countrutor&parameters
    Score(int mathScore, int phyScore, int chemScore) {// refers to the current object
        this.mathScore = mathScore;
        this.phyScore = phyScore;
        this.chemScore = chemScore;
    }
//====================================================================================================
    //mothod to get the total of all scores
    int getTotal() {
        return mathScore + phyScore + chemScore;
    }
//====================================================================================================
    // getter method for math score
     int getMathScore() {
        return mathScore;
    }
//====================================================================================================
    // getter method for phycise score
     int getPhyScore() {
        return phyScore;
    }
//====================================================================================================
    // getter method for chemistry score
     int getChemScore() {
        return chemScore;
    }
}
//=====================================================================================================

class Student {
    int id;
    Score score;
    String name;
//====================================================================================================   
    Student(int id, Score score, String name) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
//====================================================================================================   
    // Static method to create a new student
    // static method to input student data and return a new Student object
    static Student getStudent() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hey, Enter Ur student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // clear buffer
        System.out.print("Hey, Enter Ur student name: ");
        String name = scanner.nextLine();
        System.out.print("Hey, Enter Ur math score: ");
        int mathScore = scanner.nextInt();
        System.out.print("Hey, Enter Ur Physics score: ");
        int phyScore = scanner.nextInt();
        System.out.print("Hey, Enter Ur chemistry score: ");
        int chemScore = scanner.nextInt();
        Score score = new Score(mathScore, phyScore, chemScore); // create Score object
        return new Student(id, score, name); // return new student object
    }
//====================================================================================================
     // getter method for ID
    int getId() {
        return id;
    }
//====================================================================================================
    // getter method for name
    String getName() {  // Changed return type to String
        return name;
    }
//====================================================================================================
    // getter method for Score object
    Score getScore() {
        return score;
    }
}
//====================================================================================================
// Main class containing the entry point of the program
public class Ex5Ch9 {
    public static void main(String[] args) {
//====================================================================================================
        // HashMap to store student data with ID as key
        HashMap<Integer,Student> students = new HashMap<>();
//====================================================================================================
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=======Menu======");
            System.out.println("1. Add a new student.");
            System.out.println("2. Delete student by id.");
            System.out.println("3. Search student by id.");
            System.out.println("4. Display all students.");
            System.out.println("5. Exit the programe.");
            System.out.println("Hey , please enter your choice if you want: ");
            int choice = scanner.nextInt();
//====================================================================================================
            switch (choice) {
//====================================================================================================
                case 1 :
                Student newStudent = Student.getStudent();
                students.put(newStudent.getId(), newStudent);  
                    break;
//====================================================================================================
                case 2 :
                System.out.print("Enter student ID to delete: ");
                int deleteId = scanner.nextInt();
                scanner.nextLine();// clear buffer
                students.remove(deleteId);
                break;
//====================================================================================================
                case 3 : 
                System.out.print("Enter student ID to search: ");
                int searchId = scanner.nextInt();
                scanner.nextLine();
                Student foundStudent = students.get(searchId);
                if(foundStudent != null){
                    System.out.println("------------------------------------------------------------------------");
                    System.out.println("ID\tName\tMath\tPhysics\tChemistry\tTotal");
                    System.out.println(foundStudent.getId() +"\t"+ foundStudent.getName()+"\t"+foundStudent.getScore().getMathScore()+"\t"+foundStudent.getScore().getPhyScore()+"\t"+foundStudent.getScore().getChemScore()+"\t\t");
                    System.out.println("------------------------------------------------------------------------");
                }else{
                     System.out.println("Search Not Found");
                }
                break;
//====================================================================================================
                case 4:
                System.out.println("------------------------------------------------------------------------");
                System.out.println("ID\tName\tMath\tPhysics\tChemistry\tTotal");
                for(Student student : students.values()){
                    System.out.println(student.getId() +"\t"+ student.getName()+"\t"+student.getScore().getMathScore()+"\t"+student.getScore().getPhyScore()+"\t"+student.getScore().getChemScore()+"\t\t"+student.getScore().getTotal());
                System.out.println("------------------------------------------------------------------------");
                }
                break;
//====================================================================================================                
                case 5:
                System.out.println("Exiting program. Goodbye!");
                    return; // Exit the main method = program ends
            }
//====================================================================================================
        }
    }
}