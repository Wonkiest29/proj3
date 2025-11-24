package org.example;

public abstract class Fish extends Animal {
    protected String waterType;

    public Fish() {
        super();
        this.waterType = "Freshwater";
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name, int age, String waterType) {
        super(name, age);
        this.waterType = waterType;
    }

    public String getWaterType() {
        return waterType;
    }

    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }

    @Override
    public String toString() {
        return "Fish{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", waterType='" + waterType + '\'' +
                '}';
    }
}

