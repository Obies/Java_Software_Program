package animals;

public class Dog extends Animal {
	//Object constructor is created from the Superclass constructor
    public Dog(String id, String name, int age, String status) {
        super(id, name, age, status, "Dog");
    }

    @Override
    public String makeSound() {
        return "Woof! Woof!";
    }
}
