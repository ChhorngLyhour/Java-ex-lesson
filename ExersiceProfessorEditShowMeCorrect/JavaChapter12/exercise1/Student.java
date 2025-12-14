import java.util.ArrayList;
import java.util.List;

public class Student {
  private String id;
  private String name;
  // List is an interface and defines what list can do such as add, remove get...
  private List<String> courses;
  private List<Double> scores;

  // constructor
  public Student() {
    this.courses = new ArrayList<>(); // array list is a concrete class and an implementation of list
    this.scores = new ArrayList<>();
  }

  // setter for Id
  public void setId(String id) {
    this.id = id;
  }

  // getter for Id
  public String getId() {
    return this.id;
  }

  // setter for name
  public void setName(String name) {
    this.name = name;
  }

  // getter for name
  public String getName() {
    return this.name;
  }

  // getter for scores
  public List<Double> getScores() {
    return this.scores;
  }

  // getter for courses
  public List<String> getCourses() {
    return this.courses;
  }

  // setter for course and score (would be dangerous if saperate setter as it should be a key-pair)
  public void addCourse(String course, double score) {
    courses.add(course);
    scores.add(score);
  }

  public void dropCourse(String course) {
    int index = courses.indexOf(course);

    // incase where there is no matching course
    if (index == -1) {
      System.err.println("Course does not exist");
    } else {
      courses.remove(index);
      scores.remove(index);
    }
  }

  public void displayTotalScore() {
    double total = 0;

    for (double score : scores) {
      total += score;
    }

    System.out.printf("Total Score: %.2f\n", total);
  }
 
}