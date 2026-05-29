package homework4;

/**
 * @author iajaniashvili
 */

public class PatternPrinter {
    public static void main(String[] args) {

        String name = "ია";

        for (int i = 1; i <= name.length(); i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
