package homework8;

/**
 * @author iajaniashvili
 */

public class FinallyDemo {
    public static int readNumber(String s) {

        try {

            return Integer.parseInt(s);

        } catch (NumberFormatException e) {

            System.out.println("შეცდომა");

            return -1;

        } finally {

            System.out.println("ასრულდა readNumber");

        }

    }

    public static void main(String[] args) {

        System.out.println(readNumber("100"));

        System.out.println(readNumber("xyz"));

    }
}
