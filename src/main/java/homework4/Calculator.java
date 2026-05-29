package homework4;

/**
 * @author iajaniashvili
 */

public class Calculator {
    public static void main(String[] args) {

        double a = 10;
        double b = 3;
        char op = '*';

        switch (op) {

            case '+':
                System.out.println(a + b);
                break;

            case '-':
                System.out.println(a - b);
                break;

            case '*':
                System.out.println(a * b);
                break;

            case '/':
                if (b != 0) {
                    System.out.println(a / b);
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Unknown operator");
        }
    }

}
