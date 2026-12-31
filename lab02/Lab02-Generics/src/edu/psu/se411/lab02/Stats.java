package edu.psu.se411.lab02;

import java.util.List;
import java.util.NoSuchElementException;

public class Stats {

    public static <T extends Comparable<T>> T max(List<T> items) {
        if (items.isEmpty()) {
            throw new NoSuchElementException("max of an empty list");
        }
        T largest = items.get(0);
        for (T item : items) {
            if (item.compareTo(largest) > 0) {
                largest = item;
            }
        }
        return largest;
    }

    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    public static <T> void copy(List<? extends T> source, List<? super T> target) {
        target.addAll(source);
    }
}
