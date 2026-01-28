package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class HighestNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 45, 12, 89, 1, 67);

//        This approach is faster since max() and min() functions in Streams API
//        will use O(n) time to compute the highest or lowest number in a List,
//        and so it is recommended to use these for terminal operations like these

        Integer highest = numbers.stream()
                .distinct()
                .max(Comparator.naturalOrder())
                .orElse(null);
        System.out.println("Highest Number : " + highest);

//        Alternate way - in this case sorted(Comparator.reverseOrder())
//        sorts the entire List in reverse order and the findFirst() method
//        gets the first number -- which is the highest number due to reverse sort,
//        but it takes O(n log n) time just to grab one element, which is time hungry

//        Integer highest = numbers.stream()
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .findFirst()
//                .orElse(null);
//        System.out.println("Highest number : " + highest);
    }
}