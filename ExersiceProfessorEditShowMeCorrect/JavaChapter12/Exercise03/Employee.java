package Exercise03;

public class Employee extends Person {
    // fields
    private int id;
    private String jobTitle;
    private double salary;
    
    // Constructor
    public Employee(String name, int age, char gender,int id, String jobTitle, double salary) {
        super(name, age, gender);
        this.id = id;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    // Getter and Setter methods
    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
    public String getJobTitle() {
        return jobTitle;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
    // Implementation of abstract method from Person class
    @Override
    public String getInfo() {
        return  "Name: " + getName() + "\n" +
                "Age: " + getAge() + "\n" +
                "Gender: " + getGender() + "\n" +
                "ID: " + id + "\n" +
                "Job Title: " + jobTitle + "\n" +
                "Salary: $" + salary;
    }
}
