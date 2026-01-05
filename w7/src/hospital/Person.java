package hospital;

/**
 * Person class with basic personal information.
 */

public class Person {
    private String personID;
    private String name;
    private int age;
    private String gender;
    private String address;
    private String contactDetails;
    

    public Person(String personID, String name, int age, String gender, String address, String contactDetails) {
    	
        this.personID = personID;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.contactDetails = contactDetails;
        
    }

    public String viewPersonalDetails() {
        return "PersonID: " + personID + ", Name: " + name + ", Age: " + age + ", Gender: " + gender + ", Address: " + address + ", Contact: " + contactDetails;
    }

    
    public String getName() {
        return name;
        
    }
    
}
