package homework9;

/**
 * @author iajaniashvili
 */
import java.util.List;

import java.util.ArrayList;
public class ListUtilities {
    public static <T> void printList(List<T> list) {

        for (T item : list) {

            System.out.println(item);

        }

    }

    public static <T> T getFirst(List<T> list) {

        return list.get(0);

    }

    public static void main(String[] args) {

        List<String> strings = new ArrayList<>();

        strings.add("Hello");

        strings.add("World");

        List<Integer> integers = new ArrayList<>();

        integers.add(10);

        integers.add(20);

        printList(strings);

        System.out.println("First: " + getFirst(strings));

        printList(integers);

        System.out.println("First: " + getFirst(integers));

    }
}
