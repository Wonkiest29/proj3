package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TASK 1: Animal Array - Testing different constructors ===\n");

        // Create an array of Animal references and instantiate objects using different constructors
        Animal[] animals = new Animal[6];

        animals[0] = new Dog(); // Default constructor
        animals[1] = new Dog("Max", 5, 25.5, "Golden", "Golden Retriever"); // All parameters
        animals[2] = new Pigeon("Tweety", 2, "White Dove"); // Some parameters
        animals[3] = new Pigeon("Sky", 3, 0.4, "Gray", "Rock Pigeon"); // All parameters
        animals[4] = new Blowfish(); // Default constructor
        animals[5] = new Blowfish("Puffer", 1, 15); // Some parameters

        // Call selected methods on individual indexes
        System.out.println("--- Calling methods on Animal array ---");
        for (int i = 0; i < animals.length; i++) {
            System.out.println("\nAnimal " + (i + 1) + ":");
            System.out.println(animals[i].toString());
            System.out.println("Voice: " + animals[i].getVoice());
            animals[i].eat();

            // Call specific methods
            if (animals[i] instanceof Dog) {
                ((Dog) animals[i]).fetch();
            } else if (animals[i] instanceof Pigeon) {
                ((Pigeon) animals[i]).deliverMessage();
            } else if (animals[i] instanceof Blowfish) {
                ((Blowfish) animals[i]).inflate();
            }
        }

        System.out.println("\n\n=== TASK 2: AnimalBehavior Interface - sleep() method ===\n");

        // Create an array of AnimalBehavior references
        AnimalBehavior[] behaviorAnimals = new AnimalBehavior[3];
        behaviorAnimals[0] = new Dog("Buddy", 4, "Labrador");
        behaviorAnimals[1] = new Pigeon("Coco", 1, "Homing Pigeon");
        behaviorAnimals[2] = new Blowfish("Spike", 2, 20);

        // Call sleep() method on individual indexes
        System.out.println("--- Calling sleep() method ---");
        for (int i = 0; i < behaviorAnimals.length; i++) {
            behaviorAnimals[i].sleep();
        }

        System.out.println("\n\n=== TASK 3: AnimalMove Interface - move() method ===\n");

        // Call move() method on each element of the Animal array using foreach loop
        System.out.println("--- Calling move() method on Animal array ---");
        for (Animal animal : animals) {
            animal.move();
        }

        System.out.println("\n\n=== TASK 4: AnimalName Interface - name() static method ===\n");

        // Call static name() method with getName() as parameter for each animal
        System.out.println("--- Calling static name() method ---");
        for (Animal animal : animals) {
            AnimalName.name(animal.getName());
        }

        System.out.println("\n\n=== Additional demonstrations ===\n");

        System.out.println("--- Testing getters and setters ---");
        Dog testDog = new Dog("Rex", 3, 30.0, "Black", "German Shepherd");
        System.out.println("Original dog: " + testDog);
        testDog.setAge(4);
        testDog.setWeight(32.5);
        System.out.println("Updated dog: " + testDog);
        System.out.println("Dog's breed: " + testDog.getBreed());
        System.out.println("Dog's fur color: " + testDog.getFurColor());
    }
}
