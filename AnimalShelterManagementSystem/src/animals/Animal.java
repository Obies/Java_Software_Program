package animals;
public abstract class Animal {
	//General variables used in the software program
    private String id;
    private String name;
    private int age;
    private String status; // 2 Options - Available and Adopted
    private String type;   //Type of animal that will be added

    //Constructor used to set the parameters for the Animal Object
    public Animal(String id, String name, int age, String status, String type) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.status = status;
        this.type = type;
    }

    //Getter retrieves the data value stored in the General variables
    public String getId() { 
    	return id; 
    };
    
    public String getName() { 
    	return name; 
    };
    
    public int getAge() { 
    	return age; 
    };
    
    public String getStatus() { 
    	return status; 
   };
    
    public String getType() { 
    	return type; 
   };

   
   //Setter - allows the private General variable to be set/updated via the Setter
   //method
    public void setStatus(String status) {
    	this.status = status; 
    };

    // Polymorphic method to be overridden by subclasses
    public abstract String makeSound();

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + 
               ", Status: " + status + ", Type: " + type + ", Sound: " + makeSound();
    }
}