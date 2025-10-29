package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        input = input.replace("\\n", "\n");

        String delimiter = ",|\n";

        if (input.startsWith("//")) {
            Matcher m = Pattern.compile("//(.+)\n(.*)", Pattern.DOTALL).matcher(input);
            if (m.matches()) {
                delimiter = Pattern.quote(m.group(1));
                input = m.group(2);
            } else {
                throw new IllegalArgumentException("Invalid input format after //");
            }
        }

        String[] tokens = input.split(delimiter);
        List<Integer> negativeNumbers = new ArrayList<>();
        int sum = 0;

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            int num = Integer.parseInt(token.trim());
            if (num < 0) {
                negativeNumbers.add(num);
            } else {
                sum += num;
            }
        }

        if (!negativeNumbers.isEmpty()) {
            throw new IllegalArgumentException("negative input not allowed " + negativeNumbers.toString().replaceAll("[\\[\\]]", ""));
        }

        return sum;
    }
}
