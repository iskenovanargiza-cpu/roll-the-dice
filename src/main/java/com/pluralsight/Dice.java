package com.pluralsight;

public class Dice {
    public void roll() {
        int randomNumber = (int) (Math.random() * 6) + 1;
        System.out.println(randomNumber);
    }
}
