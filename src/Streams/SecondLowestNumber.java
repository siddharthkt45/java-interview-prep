package Streams;

import java.util.Arrays;
import java.util.List;

public class SecondLowestNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 45, 12, 89, 1, 67);
        Integer secondLowest = numbers.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println("Second lowest number : " + secondLowest);
    }
}