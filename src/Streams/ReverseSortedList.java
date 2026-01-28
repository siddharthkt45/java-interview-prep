package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReverseSortedList {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 45, 12, 89, 1, 67);
        List<Integer> reverseSortedList = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Sorted List : " + reverseSortedList);
    }
}