package fivevaluestats;

import java.util.Scanner;

public class FiveValueStats {

    // Enum for fixed interest rate (20%)
    enum InterestRate {
        RATE(0.20);

        private final double value;

        InterestRate(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }
    }

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int count = 0;
        double value;
        double total = 0;
        double maximum = Double.NEGATIVE_INFINITY;
        double minimum = Double.POSITIVE_INFINITY;

        while (count < 5) {
            System.out.print("Enter floating-point value #" + (count + 1) + ": ");
            value = scnr.nextDouble();

            total += value;

            if (value > maximum) {
                maximum = value;
            }

            if (value < minimum) {
                minimum = value;
            }

            count++;
        }

        double average = total / 5;
        double interest = total * InterestRate.RATE.getValue();

        System.out.println("\nResults:");
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);
        System.out.println("Interest at 20%: " + interest);

        scnr.close();
    }
}