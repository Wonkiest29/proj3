package org.example;

public class Pigeon extends Bird implements AnimalBehavior {
    private String species;

    // Default constructor
    public Pigeon() {
        super();
        this.species = "Rock Pigeon";
    }

    // Constructor with all parameters
    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    // Constructor with some parameters
    public Pigeon(String name, int age, String species) {
        super(name, age, "Gray");
        this.species = species;
    }

    // Getters and setters
    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public void eat() {
        System.out.println(name + " the pigeon is eating seeds and grains.");
    }

    @Override
    public String getVoice() {
        return "Coo! Coo!";
    }

    public void deliverMessage() {
        System.out.println(name + " is delivering a message!");
    }

    @Override
    public void sleep() {
        System.out.println(name + " the pigeon is sleeping on a tree branch.");
    }

    @Override
    public void move() {
        System.out.println("Pigeon flies");
    }

    @Override
    public String toString() {
        return "Pigeon{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", featherColor='" + featherColor + '\'' +
                ", species='" + species + '\'' +
                '}';
    }
}

