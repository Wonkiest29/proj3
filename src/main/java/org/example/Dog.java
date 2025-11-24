package org.example;

public class Dog extends Mammal implements AnimalBehavior {
    private String breed;

    public Dog() {
        super();
        this.breed = "Mixed";
    }

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(String name, int age, String breed) {
        super(name, age, "Brown");
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println(name + " the dog is eating dog food and meat.");
    }

    @Override
    public String getVoice() {
        return "Woof! Woof!";
    }

    public void fetch() {
        System.out.println(name + " is fetching the ball!");
    }

    @Override
    public void sleep() {
        System.out.println(name + " the dog is sleeping in its cozy bed.");
    }

    @Override
    public void move() {
        System.out.println("Dog runs");
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", furColor='" + furColor + '\'' +
                ", breed='" + breed + '\'' +
                '}';
    }
}

