package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEvenNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 46, 12, 89, 1, 67);

//        In this approach, we use toList() which returns an immutable list of items
//        and we can use this approach if the list we're returning from the stream
//        function is supposed to be final and no modifications are supposed to take
//        place. The toList() method was introduced in Java 16 and this approach is
//        faster since it has no Collectors overhead.

        List<Integer> evenNumbers = numbers.stream()
                .distinct()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("Even Numbers : " + evenNumbers);

//        In this approach, collect(Collectors.toList()) returns a mutable list
//        in which we may want to add or remove some elements later on, also since
//        we're using Collector this method may have a minor Collectors overhead
//        making it a bit slower than the aforementioned approach. The
//        Collectors.toList() function was brought in Java 8 along with Stream API.
//        List<Integer> evenNumbers = numbers.stream()
//                .filter(n -> n % 2 == 0)
//                .collect(Collectors.toList());
//        System.out.println("Even Numbers : " + evenNumbers);
    }
}
