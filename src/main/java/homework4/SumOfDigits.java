package homework4;

/**
 * @author iajaniashvili
 */

public class SumOfDigits {
    public static void main(String[] args) {

        int number = 1999;
        int sum = 0;

        while (number > 0) {

            sum += number % 10;
            number /= 10;
        }
        System.out.print("sum " + sum);
    }
}
