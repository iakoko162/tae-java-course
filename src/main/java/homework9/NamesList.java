package homework9;
/**
 * @author ia janiashvili
 */

import java.util.ArrayList;


public class NamesList {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Nino");
        names.add("Anna");
        names.add("Eka");
        names.add("Gio");
        names.add("Luka");

        System.out.println("Size: " + names.size());
        System.out.println("First: " + names.get(0));
        System.out.println("Last: " + names.get(names.size() - 1));

        names.remove(2);

        System.out.println("Contains Anna? " + names.contains("Anna"));

        for (String name : names) {
            System.out.println(name);
        }
    }
}