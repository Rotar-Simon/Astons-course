package org.example;

public class Dog extends Animal {
    private static int dogCount = 0;

    public Dog(String name, int maxRangeRun, int maxRangeSwim, char sex) {
        super(name, maxRangeRun, maxRangeSwim, sex);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }
}
