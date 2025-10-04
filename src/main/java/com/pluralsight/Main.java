package com.pluralsight;

public class Main {
    public static void main(String[] args){

        Dice dice = new Dice();
       int roll1 = 0;
       int roll2 = 0;

       int counter2 = 0;
       int counter4 = 0;
       int counter6 = 0;
       int counter7 = 0;

       // roll 100 times and track if sum is 2,4,6,7
       for(int roll = 0 ; roll <= 100; roll++){
          roll1 = dice.rollDice();
          roll2 = dice.rollDice();
           int sum = roll1 + roll2;
          System.out.printf("Roll: %d  -  %d   Sum:   %d \n",roll1, roll2, sum );

          if (sum == 2){counter2++; }
          else if (sum == 4) {counter4++; }
          else if (sum ==6){counter6++; }
          else if (sum ==7) {counter7++; }
          }

       //display counters
       System.out.printf("Counter2: %d  Counter4: %d  Counter6: %d  Counter 7: %d", counter2,  counter4, counter6, counter7);




    }
}

