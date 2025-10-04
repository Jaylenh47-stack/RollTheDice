package com.pluralsight;



public class Dice {
    int roll;


    public Dice() {
        roll= 0;

    }

    public int rollDice(){
        roll = (int)(Math.random() * 6) + 1;
        return roll;

  }





}








