package Exercise03;

public class Customer extends Person {
    // fields
    private int id;
    private String address;
    private String phoneNo;
    
    // Constructor
    public Customer(String name, int age, char gender, int id, String address, String phoneNo) {
        super(name, age, gender);
        this.id = id;
        this.address = address;
        this.phoneNo = phoneNo;
    }
    // Getter and Setter methods
    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getAddress() {
        return address;
    }
    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    } 
    public String getPhoneNo() {
        return phoneNo;
    }
    // Implementation of abstract method from Person class
    @Override
    public String getInfo() {
        return  "Name: " + getName() + "\n" +
                "Age: " + getAge() + "\n" +
                "Gender: " + getGender() + "\n" +
                "ID: " + id + "\n" +
                "Address: " + address + "\n" +
                "Phone Number: " + phoneNo;
            }
    
}
