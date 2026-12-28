package edu.psu.se411.lab02;

import java.util.List;

public class Stats {

    // Part 3: write max here.

    // Part 4: this method compiles, but it is less useful than it looks.
    public static double sum(List<Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
