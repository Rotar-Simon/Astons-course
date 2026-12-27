package org.example;

public class Bowl {
    private int food;

    public Bowl(int food) {
        if (food < 0) {
            this.food = 0;
        } else {
            this.food = food;
        }
    }

    public boolean foodLeft(int amount) {
        if (amount <= 0 || amount > this.food) {
            return false;
        }
        this.food -= amount;
        return true;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            this.food += amount;
        }
    }

    public int getFood() {
        return food;
    }
}
