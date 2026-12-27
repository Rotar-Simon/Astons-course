package org.example;

public class Cat extends Animal {
    private static int catCount = 0;
    private final int bite;
    private boolean fool;

    public Cat(String name, int maxRangeRun, int maxRangeSwim, char sex, int bite) {
        super(name, maxRangeRun, maxRangeSwim, sex);
        this.bite = bite;
        this.fool = false;
        catCount++;
    }

    public void eat(Bowl bowl) {
        if (this.fool) {
            return;
        }
        if (bowl.foodLeft(this.bite)) {
            this.fool = true;
        }
    }

    public boolean isFool() {
        return fool;
    }

    public static int getCatCount() {
        return catCount;
    }

    public String getName() {
        return this.name;
    }

    public char getSex() {
        return this.sex;
    }

    @Override
    public void swimInfo(int range) {
        System.out.println("К сожалению, " + this.name + " не умеет плавать");
    }
}
