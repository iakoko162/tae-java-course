package homework10;

package homework10;

import java.util.List;
import java.util.stream.Collectors;

public class MethodRef {

    public static void main(String[] args) {

        List<String> names = List.of("Anna", "Beka", "Cita");

        names.forEach(System.out::println);

        List<String> upperCaseNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upperCaseNames);

        List<String> numbers = List.of("1", "2", "3");

        List<Integer> integers = numbers.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        System.out.println(integers);
    }
}
