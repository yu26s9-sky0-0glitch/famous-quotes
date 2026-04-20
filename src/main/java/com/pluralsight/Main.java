package com.pluralsight;
import java.util.*;

public class Main {
    static void main(){
        String[] quotes = new String[10];
        quotes[0]="I am the only thing in life I am can control";
        quotes[1] = "The only way to do great work is to love what you do.";
        quotes[2] = "Your heart is the best compass you will ever have.";
        quotes[3] = "Progress is not a straight line, but it is always worth the walk.";
        quotes[4] = "In a world where you can be anything, be kind.";
        quotes[5] = "Success is not final, failure is not fatal: it is the courage to continue that counts.";
        quotes[6] = "The magic you are looking for is in the work you are avoiding.";
        quotes[7] = "A grateful heart is a magnet for miracles.";
        quotes[8] = "Don't let what you cannot do interfere with what you can do.";
        quotes[9] = "Everything you need is already within you.";
        Scanner myScanner = new Scanner(System.in);
        try {
            System.out.println("Choose a number between 1-10");
            int index = myScanner.nextInt();

            System.out.println(quotes[index - 1]);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

}
