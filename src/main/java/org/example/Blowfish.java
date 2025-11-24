package org.example;

public class Blowfish extends Fish implements AnimalBehavior {
    private int maxInflationSize;

    // Default constructor
    public Blowfish() {
        super();
        this.maxInflationSize = 10;
    }

    // Constructor with all parameters
    public Blowfish(String name, int age, double weight, String waterType, int maxInflationSize) {
        super(name, age, weight, waterType);
        this.maxInflationSize = maxInflationSize;
    }

    // Constructor with some parameters
    public Blowfish(String name, int age, int maxInflationSize) {
        super(name, age, "Saltwater");
        this.maxInflationSize = maxInflationSize;
    }

    // Getters and setters
    public int getMaxInflationSize() {
        return maxInflationSize;
    }

    public void setMaxInflationSize(int maxInflationSize) {
        this.maxInflationSize = maxInflationSize;
    }

    @Override
    public void eat() {
        System.out.println(name + " the blowfish is eating algae and small crustaceans.");
    }

    @Override
    public String getVoice() {
        return "Blub! Blub!";
    }

    public void inflate() {
        System.out.println(name + " is inflating to " + maxInflationSize + " cm!");
    }

    @Override
    public void sleep() {
        System.out.println(name + " the blowfish is sleeping near the coral reef.");
    }

    @Override
    public void move() {
        System.out.println("Blowfish swims");
    }

    @Override
    public String toString() {
        return "Blowfish{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", waterType='" + waterType + '\'' +
                ", maxInflationSize=" + maxInflationSize +
                '}';
    }
}

