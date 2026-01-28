package Streams;

import java.util.Arrays;
import java.util.List;

public class SortedList {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 45, 12, 89, 1, 67);
        List<Integer> sortedList = numbers.stream()
                .distinct()
                .sorted()
                .toList();
        System.out.println("Sorted List : " + sortedList);
    }
}