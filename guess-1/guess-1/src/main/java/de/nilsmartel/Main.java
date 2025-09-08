package de.nilsmartel;

import de.nilsmartel.client.GuessANumberClient;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        var client = new GuessANumberClient();

        // we need to make at most 32 decisions
        int lowerBound = 0;
        int upperBound = Integer.MAX_VALUE;
        for (int i = 0; i <= 32; i++) {
            var num = (lowerBound+upperBound)/2;
            System.out.println("Guessing number: " + num);
            var answer = client.guess(num);
            switch (answer) {
                case TooLow -> lowerBound = num + 1;
                case TooHigh -> upperBound = num - 1;
                case Hacked -> {
                    System.out.println("Hacked number is: " + num);
                    return;
                }
            }
        }
    }
}