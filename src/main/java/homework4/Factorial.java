package homework4;

/**
 * @author iajaniashvili
 */

public class Factorial {
    public static void main(String[] args) {

        int n = 7;
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println("Factorial = " + factorial);
    }
}
