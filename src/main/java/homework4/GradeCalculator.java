package homework4;

/**
 * @author iajaniashvili
 */

public class GradeCalculator {
    public static void main(String[] args) {

        int score = 4;

        if (score == 12) {
            System.out.println("A");
        } else if (score >= 9) {
            System.out.println("B");
        } else if (score >= 6) {
            System.out.println("C");
        } else if (score >= 3) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }
    }
}
