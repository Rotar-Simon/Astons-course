package org.example;

public class Animal {
    String name;
    int maxRangeRun;
    int maxRangeSwim;
    char sex;
    private static int animalCount = 0;

    public Animal(String name, int maxRangeRun, int maxRangeSwim, char sex) {
        this.name = name;
        this.maxRangeRun = maxRangeRun;
        this.maxRangeSwim = maxRangeSwim;
        this.sex = sex;
        animalCount++;
    }

    public static int getAnimalCount() {
        return animalCount;
    }


    public void runInfo(int range) {
        if (range < 0) {
            System.out.println("Ошибка");
            return;
        } else if (range > this.maxRangeRun) {
            System.out.println("К сожалению, " + this.name + " так не может :(");
            return;
        } else if (this.sex == 'Ж' || this.sex == 'ж') {
            System.out.println(this.name + " пробежала " + range + "м");
        } else if (this.sex == 'М' || this.sex == 'м') {
            System.out.println(this.name + " пробежал " + range + "м");
        }
    }

    public void swimInfo(int range) {
        if (range < 0) {
            System.out.println("Ошибка");
            return;
        } else if (range > this.maxRangeSwim) {
            System.out.println("К сожалению, " + this.name + " столько не проплывет");
            return;
        } else if (this.sex == 'Ж' || this.sex == 'ж') {
            System.out.println(this.name + " проплыла " + range + "м");
        } else if (this.sex == 'М' || this.sex == 'м') {
            System.out.println(this.name + " проплыл " + range + "м");
        }
    }
}

