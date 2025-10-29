package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter input: ");
        String input = sc.nextLine();

        if (input.startsWith("//")) {
            String secondLine = sc.nextLine();
            input = input + "\n" + secondLine;
        }

        try {
            int result = calculator.add(input);
            System.out.println("Sum = " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}