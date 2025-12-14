// Write the program and draw the class diagram (you can use a tool called drawio) for each of the
// exercises below. And follow the following rules:
// - All fields must be declared as private, and have their setter and getter methods.
// - Each class must be in a separated file.
// 1. Create a Student class that contains id, name, courses taken, and scores. It should also have
// addCourse(), dropCourse() and displayTotalScore() methods.. Write a test program that
// creates a student and call all methods.

public class Main {
    public static void main(String[] args) {
        // create new student object
        Student student = new Student();
        student.setId("P001");
        student.setName("Osama Bin Ladin");

        // add courses
        student.addCourse("DSA", 90);
        student.addCourse("JAVA", 85.5);
        student.addCourse("DB", 92.5);

        // print infos
        System.out.printf("Student info:\nID: %s, Name: %s\n", student.getId(), student.getName());
        System.out.println("Courses: " + student.getCourses());
        System.out.println("Scores: " + student.getScores());

        student.displayTotalScore();
        student.dropCourse("DB");

        System.out.println("Courses after dropping DB: " + student.getCourses());
        student.displayTotalScore();
    }
}
