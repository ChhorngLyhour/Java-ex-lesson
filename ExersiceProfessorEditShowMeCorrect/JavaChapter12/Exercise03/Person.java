package Exercise03;

public abstract class Person {
    // fields
    private String name;
    private int age;
    private char gender;
    
    // Constructor 
    public Person(String name, int age, char gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    // Getter and Setter methods
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public void setGender(char gender) {
        this.gender = gender;
    }
    public char getGender() {
        return gender;
    }
    // Abstract method to be implemented by subclasses
    public abstract String getInfo();
}
