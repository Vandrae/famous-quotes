package com.pluralsight;

import java.util.Scanner;

public class quotes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // 10 quotes  in an array
        String[] quotes = {"The only way to do great work is to love what you do.","Be yourself; everyone else is already taken.",
        "In the middle of difficulty lies opportunity.", "Everything you’ve ever wanted is sitting on the other side of fear.", "Stay hungry, stay foolish.",
        "The best revenge is massive success.", "Life is what happens when you’re busy making other plans.", "Do or do not. There is no try.",
        "Simplicity is the ultimate sophistication.", "Happiness is not something ready-made. It comes from your own actions.",
        };

        System.out.println("Pick a number between 1 - 10: ");

        //if else statements to output quotes
        try {
            //put user input in try brackets for catch
            int quoteNum = input.nextInt();
            if (quoteNum == 1){
                System.out.println(quotes[0]);
            } else if (quoteNum == 2) {
                System.out.println(quotes[1]);
            }else if (quoteNum == 3) {
                System.out.println(quotes[2]);
            }else if (quoteNum == 4) {
                System.out.println(quotes[3]);
            }else if (quoteNum == 5) {
                System.out.println(quotes[4]);
            }else if (quoteNum == 6) {
                System.out.println(quotes[5]);
            }else if (quoteNum == 7) {
                System.out.println(quotes[6]);
            }else if (quoteNum == 8) {
                System.out.println(quotes[7]);
            }else if (quoteNum == 9) {
                System.out.println(quotes[8]);
            }else if (quoteNum == 10) {
                System.out.println(quotes[9]);
            }
        }catch (Exception e){
            System.out.println("enter a number between 1 - 10");
            e.printStackTrace();
        }

    }
}
