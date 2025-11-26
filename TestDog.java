class Dog {
    private String name;
    private String breed;

    Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    // Setter methods
    void setName(String name) { this.name = name; }
    void setBreed(String breed) { this.breed = breed; }

    void display() {
        System.out.println("Dog Name: " + name + ", Breed: " + breed);
    }
}

public class TestDog {
    public static void main(String[] args) {
        Dog d1 = new Dog("Max", "Labrador");
        Dog d2 = new Dog("Bella", "Beagle");

        d1.setName("Rocky");
        d1.setBreed("Bulldog");

        d1.display();
        d2.display();
    }
}
