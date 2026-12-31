package animals;

public class Cat extends Animal {
	//Object constructor is created from the Superclass constructor
    public Cat(String id, String name, int age, String status) {
        super(id, name, age, status, "Cat");
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}
