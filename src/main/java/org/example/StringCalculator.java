package org.example;

public class StringCalculator {
    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }
        String delimiter = ",";

        String[] tokens = numbers.split(delimiter);
        int sum = 0;

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            int num = Integer.parseInt(token.trim());
            sum += num;
        }

        return sum;
    }
}
