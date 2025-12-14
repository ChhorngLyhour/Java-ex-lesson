/*
======================================================================================================
   Define two classes called Subject and Student. Each student can take multiple subjects. - 
The Subject class contains: 
    • Fields: name, and score. 
    • A constructor that creates a student with the specified name and score. 
    • A method named displaySubjectDetail() that displays name and score of the subject. - 
The Student class contains: 
    • Fields: id, name, and subjects which is an ArrayList of subjects. 
    • A constructor that creates a student with the specified id, name and subjects. 
    • A method named displaySubjects() that displays all subjects the student takes. 
          Write a test program that creates two students, student1 and student2. The student1 takes two 
            subjects, and the student2 takes three subjects. Display the students and their subjects Here is a 
            sample run: 
    001, John Smith: - Java, 85 - OOAD, 70 
    002, Lucy Brown: - Java, 90 - OOAD, 82 - Web, 75 
=======================================================================================================
 */

import java.util.ArrayList;

class Subject {
    // fieldm: name&score
    String name;
    int score;
//============================================================================================
   // constructor with parameters: creates a student with the specified name and score
    Subject (String name, int score) { // refers to the current object
        this.name = name;
        this.score = score;
    }
//============================================================================================
    //method :displays name and score of the subject.
    void displaySubjectDetail(){
      System.out.println("-"+name+","+score);
    }
} 
//============================================================================================
class Student {
    // Fields: student ID, name, and a list of subjects
    String id;
    String name;
    ArrayList<Subject> Subjects; 
//============================================================================================
    // Constructor: initializes the student with ID, name, and subjects
     Student(String id, String name, ArrayList<Subject> subjects) {
        this.id = id;
        this.name = name;
        this.Subjects = subjects; // Assigns the given subjects list to the student
    }
//============================================================================================
    void displaySubjects() {
        System.out.println(id + ", " + name + ": ");
        // Loops through each subject in the list and displays its details
        for (Subject subject : Subjects) {
            subject.displaySubjectDetail();
        }
    }
}
//============================================================================================

// Main class to test the Subject and Student classes
public class Ex3Ch9{
  public static void main(String[] args) {
      //create subject student 1
      ArrayList<Subject> subjectforstudent1 = new ArrayList<>();   
      subjectforstudent1.add(new Subject("JAVA", 85));
      subjectforstudent1.add(new Subject("OOAD", 70));
      subjectforstudent1.add(new Subject("Web", 74));
//============================================================================================
      //create subject student 2
      ArrayList<Subject> subjectforstudent2 = new ArrayList<>();
      subjectforstudent2.add(new Subject("Java", 90));
      subjectforstudent2.add(new Subject("OOAD", 82));
      subjectforstudent2.add(new Subject("Web", 75));
//============================================================================================
      //create students
      Student student1 = new Student("001","Jonh Smith", subjectforstudent1);
      Student student2 = new Student("002", "Lucy Brown", subjectforstudent2);
//============================================================================================
      //display student details
      student1.displaySubjects();
      student2.displaySubjects();
//============================================================================================
  }
}