package homework9;
/**
 * @author ia janiashvili
 */

import java.util.HashMap;

public class PhoneBook {
    public static String findPhone(HashMap<String, String> phoneBook, String name) {

        if (phoneBook.containsKey(name)) {

            return phoneBook.get(name);

        }

        return "არ მოიძებნა";

    }

    public static void main(String[] args) {

        HashMap<String, String> phoneBook = new HashMap<>();

        phoneBook.put("Nino", "555111111");

        phoneBook.put("Anna", "555222222");

        phoneBook.put("Eka", "555333333");

        phoneBook.put("Gio", "555444444");

        System.out.println(findPhone(phoneBook, "Anna"));

        System.out.println(findPhone(phoneBook, "Luka"));

        for (String key : phoneBook.keySet()) {

            System.out.println(key + " -> " + phoneBook.get(key));

        }

    }
}
